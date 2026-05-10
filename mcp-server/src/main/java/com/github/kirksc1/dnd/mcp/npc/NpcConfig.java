package com.github.kirksc1.dnd.mcp.npc;

import com.github.kirksc1.dnd.npc.NpcProvider;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NpcConfig {

    @Bean
    NpcRegistry getNpcRegistry(Optional<List<NpcProvider>> optionalNpcProviders) {
        return new NpcRegistry(optionalNpcProviders.orElse(new ArrayList<>()));
    }
}
