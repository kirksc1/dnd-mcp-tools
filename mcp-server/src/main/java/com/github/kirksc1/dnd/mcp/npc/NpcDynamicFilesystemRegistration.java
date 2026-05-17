package com.github.kirksc1.dnd.mcp.npc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.kirksc1.dnd.FilesystemPathBuilder;
import com.github.kirksc1.dnd.IdentifierNormalizer;
import com.github.kirksc1.dnd.npc.ScopedResourcesNpcProvider;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ResourceLoader;
import org.springframework.util.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

/**
 * Registers scoped NPC providers for filesystem directories under the configured content root.
 *
 * <p>The expected layout is {@code npc/<scope>/<name>.yml}. Each scope directory
 * becomes a {@link ScopedResourcesNpcProvider} bean.</p>
 */
public class NpcDynamicFilesystemRegistration implements BeanDefinitionRegistryPostProcessor, EnvironmentAware {

    private final IdentifierNormalizer normalizer;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper;
    private Environment environment;

    /**
     * Stores the Spring environment used to read the configured content root.
     *
     * @param environment the active Spring environment
     */
    @Override
    public void setEnvironment(Environment environment) {
        Assert.notNull(environment, "The Environment provided is null");

        this.environment = environment;
    }

    /**
     * Creates a dynamic filesystem registration post-processor.
     *
     * @param normalizer the normalizer used by generated path builders
     * @param resourceLoader the resource loader used by generated NPC providers
     * @param objectMapper the object mapper used by generated NPC providers
     */
    public NpcDynamicFilesystemRegistration(IdentifierNormalizer normalizer, ResourceLoader resourceLoader, ObjectMapper objectMapper) {
        Assert.notNull(normalizer, "The IdentifierNormalizer provided is null");
        Assert.notNull(resourceLoader, "The ResourceLoader provided is null");
        Assert.notNull(objectMapper, "The ObjectMapper provided is null");

        this.normalizer = normalizer;
        this.resourceLoader = resourceLoader;
        this.objectMapper = objectMapper;
    }

    /**
     * Registers scoped NPC provider bean definitions discovered under the content root.
     *
     * @param registry the bean definition registry to update
     */
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) {
        Assert.notNull(registry, "The BeanDefinitionRegistry provided is null");

        String contentRoot = environment.getProperty("dnd.content-root", ".");
        System.out.println("Loading content from:" + contentRoot);

        try (Stream<Path> paths = Files.walk(Paths.get(contentRoot), 1)) {
            paths.filter(Files::isDirectory)
                    .forEach(p -> registerNpcBeanDefinitions(p, registry));
        } catch (IOException e) {
            //TODO log it
            e.printStackTrace();
        }
    }

    /**
     * Registers one scoped NPC provider bean for a scope directory.
     *
     * @param path the scope directory path
     * @param registry the bean definition registry to update
     */
    private void registerBeanDefinition(Path path, BeanDefinitionRegistry registry) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder.genericBeanDefinition(ScopedResourcesNpcProvider.class);

        String scope = String.valueOf(path.getName(path.getNameCount()-1));
        builder.addConstructorArgValue(scope);
        builder.addConstructorArgValue(resourceLoader);
        builder.addConstructorArgValue(new FilesystemPathBuilder(normalizer, path.getParent().toAbsolutePath().toString()));
        builder.addConstructorArgValue(objectMapper);

        registry.registerBeanDefinition(scope + "Bean", builder.getBeanDefinition());
    }

    /**
     * Registers scoped NPC providers for child directories when the supplied path is the NPC root.
     *
     * @param path the candidate NPC root directory
     * @param registry the bean definition registry to update
     */
    private void registerNpcBeanDefinitions(Path path, BeanDefinitionRegistry registry) {
        String pathSegment = String.valueOf(path.getName(path.getNameCount()-1));
        if (pathSegment.equals("npc")) {
            try (Stream<Path> paths = Files.walk(path, 1)) {
                paths.filter(Files::isDirectory)
                        .skip(1)
                        .forEach(p -> registerBeanDefinition(p, registry));
            } catch (IOException e) {
                //TODO log it
            }
        }
    }

}



