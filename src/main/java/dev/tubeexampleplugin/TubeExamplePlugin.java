package dev.tubeexampleplugin;

import space.nows.tube.api.Server;
import space.nows.tube.api.ServerExtension;

import java.nio.file.Path;

public final class TubeExamplePlugin implements ServerExtension {

    @Override
    public String name() {
        return "TubeExamplePlugin";
    }

    @Override
    public void enable(Server server, Path pluginsDirectory) {
    }

    @Override
    public void disable() {
    }
}
