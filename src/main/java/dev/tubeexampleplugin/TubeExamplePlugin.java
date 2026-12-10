package dev.tubeexampleplugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.slf4j.Logger;
import space.nows.tube.api.Server;
import space.nows.tube.api.event.player.PlayerJoinEvent;
import space.nows.tube.api.plugin.Plugin;
import space.nows.tube.api.plugin.PluginContext;

public final class TubeExamplePlugin implements Plugin {

    private Logger logger;

    @Override
    public void onEnable(PluginContext context) {
        Server server = context.server();
        logger = context.logger();
        logger.info("Enabling {} on Tube {} (Minecraft {})",
                context.descriptor().name(), server.version(), server.minecraftVersion());

        context.commands().register("tubeexample", (sender, args) -> {
            sender.sendMessage("Hello, " + sender.name() + "!");
            sender.sendMessage("Running " + server.name() + " on Tube " + server.version()
                    + " (Minecraft " + server.minecraftVersion() + ").");
        });

        context.events().subscribe(PlayerJoinEvent.class, event -> {
            String playerName = event.player().name();
            event.setJoinMessage(Component.text("Welcome " + playerName + "!", NamedTextColor.GREEN));
            logger.info("Player {} joined", playerName);
        });
    }

    @Override
    public void onDisable() {
        logger.info("Disabling TubeExamplePlugin");
    }
}
