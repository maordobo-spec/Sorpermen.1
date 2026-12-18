package com.example.sorpermen;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(SorpermenMod.MODID)
public class SorpermenMod {
    public static final String MODID = "sorpermen";

    public SorpermenMod(IEventBus modEventBus) {
        System.out.println("Sorpermen Mod loaded successfully!");
    }
}
