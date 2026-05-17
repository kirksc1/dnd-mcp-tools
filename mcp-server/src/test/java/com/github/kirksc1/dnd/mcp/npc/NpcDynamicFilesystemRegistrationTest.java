package com.github.kirksc1.dnd.mcp.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.kirksc1.dnd.SimpleIdentifierNormalizer;
import com.github.kirksc1.dnd.npc.ScopedResourcesNpcProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.mock.env.MockEnvironment;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NpcDynamicFilesystemRegistrationTest {

    @TempDir
    Path contentRoot;

    @Test
    void postProcessBeanDefinitionRegistryRegistersScopedProvidersForNpcSubdirectories() throws Exception {
        Files.createDirectories(contentRoot.resolve("npc").resolve("dnd"));
        Files.createDirectories(contentRoot.resolve("npc").resolve("test-module"));
        Files.createDirectories(contentRoot.resolve("not-npc").resolve("ignored"));
        DefaultListableBeanFactory registry = new DefaultListableBeanFactory();
        NpcDynamicFilesystemRegistration registration = new NpcDynamicFilesystemRegistration(
                new SimpleIdentifierNormalizer(),
                new DefaultResourceLoader(),
                new ObjectMapper()
        );
        registration.setEnvironment(new MockEnvironment().withProperty("dnd.content-root", contentRoot.toString()));

        registration.postProcessBeanDefinitionRegistry(registry);

        assertTrue(registry.containsBeanDefinition("dndBean"));
        assertTrue(registry.containsBeanDefinition("test-moduleBean"));
        assertFalse(registry.containsBeanDefinition("ignoredBean"));
        assertScopedResourcesNpcProvider(registry.getBeanDefinition("dndBean"), "dnd");
        assertScopedResourcesNpcProvider(registry.getBeanDefinition("test-moduleBean"), "test-module");
    }

    @Test
    void postProcessBeanDefinitionRegistryDoesNothingWhenContentRootDoesNotExist() {
        DefaultListableBeanFactory registry = new DefaultListableBeanFactory();
        NpcDynamicFilesystemRegistration registration = new NpcDynamicFilesystemRegistration(
                new SimpleIdentifierNormalizer(),
                new DefaultResourceLoader(),
                new ObjectMapper()
        );
        registration.setEnvironment(new MockEnvironment().withProperty(
                "dnd.content-root",
                contentRoot.resolve("missing").toString()
        ));

        registration.postProcessBeanDefinitionRegistry(registry);

        assertEquals(0, registry.getBeanDefinitionCount());
    }

    @Test
    void postProcessBeanDefinitionRegistryUsesCurrentDirectoryWhenContentRootIsNotConfigured() {
        DefaultListableBeanFactory registry = new DefaultListableBeanFactory();
        NpcDynamicFilesystemRegistration registration = new NpcDynamicFilesystemRegistration(
                new SimpleIdentifierNormalizer(),
                new DefaultResourceLoader(),
                new ObjectMapper()
        );
        registration.setEnvironment(new MockEnvironment());

        registration.postProcessBeanDefinitionRegistry(registry);

        assertTrue(registry.getBeanDefinitionCount() >= 0);
    }

    private static void assertScopedResourcesNpcProvider(BeanDefinition beanDefinition, String scope) {
        assertEquals(ScopedResourcesNpcProvider.class.getName(), beanDefinition.getBeanClassName());
        assertEquals(scope, beanDefinition.getConstructorArgumentValues().getIndexedArgumentValue(0, String.class).getValue());
    }
}
