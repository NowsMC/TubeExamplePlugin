package dev.tubeexampleplugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import space.nows.tube.api.Server;
import space.nows.tube.api.ServerExtension;
import space.nows.tube.api.event.Subscription;
import space.nows.tube.api.event.player.PlayerJoinEvent;

import java.nio.file.Path;

public final class TubeExamplePlugin implements ServerExtension {

    private static final Logger LOGGER = LoggerFactory.getLogger(TubeExamplePlugin.class);

    private Server server;
    private Subscription joinSubscription;

    @Override
    public String name() {
        return "TubeExamplePlugin";
    }

    @Override
    public void enable(Server server, Path pluginsDirectory) {
        this.server = server;
        LOGGER.info("Enabling {} on Tube {} (Minecraft {})",
                name(), server.version(), server.minecraftVersion());

        server.commands().register("tubeexample", (sender, args) -> {
            sender.sendMessage("Hello, " + sender.name() + "!");
            sender.sendMessage("Running " + server.name() + " on Tube " + server.version()
                    + " (Minecraft " + server.minecraftVersion() + ").");
        }, "te");

        joinSubscription = server.events().subscribe(PlayerJoinEvent.class, event -> {
            String playerName = event.player().name();
            event.setJoinMessage(Component.text("Welcome " + playerName + "!", NamedTextColor.GREEN));
            LOGGER.info("Player {} joined", playerName);
        });
    }

    @Override
    public void disable() {
        if (joinSubscription != null) {
            joinSubscription.cancel();
            joinSubscription = null;
        }

        if (server != null) {
            LOGGER.info("Disabling {}", name());
            server.commands().unregister("tubeexample");
            server = null;
        }
    }
}
