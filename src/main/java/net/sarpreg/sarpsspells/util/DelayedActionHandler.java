package net.sarpreg.sarpsspells.util;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class DelayedActionHandler {
    public DelayedActionHandler() {
        MinecraftForge.EVENT_BUS.register(this); // Register to event bus
    }

    // Schedule a task to run after 'delayTicks'
    public void scheduleAction(int delayTicks, Runnable action) {
        MinecraftForge.EVENT_BUS.register(new Object() {
            private int ticksWaited = 0;

            @SubscribeEvent
            public void onTick(TickEvent.ServerTickEvent event) {
                if (event.phase != TickEvent.Phase.END) return; // Run once per tick

                ticksWaited++;
                if (ticksWaited >= delayTicks) {
                    action.run(); // Execute the action
                    MinecraftForge.EVENT_BUS.unregister(this); // Clean up
                }
            }
        });
    }
}