package com.winlator.voidmobile;

import java.io.File;

/**
 * Represents a classic Silkroad Online client folder on shared storage
 * (the Void Online client). The server address lives inside the client
 * itself, so there is no config file for the app to manage.
 */
public class GameFolder {
    public final File root;

    public GameFolder(File root) {
        this.root = root;
    }

    public GameFolder(String path) {
        this(new File(path));
    }

    public boolean isValid() {
        return getLauncherExe().isFile() || getClientExe().isFile();
    }

    /** The launcher is the preferred entry point: it patches and starts the game. */
    public File getLauncherExe() {
        return findIgnoreCase("SilkroadLauncher.exe");
    }

    public File getClientExe() {
        return findIgnoreCase("sro_client.exe");
    }

    /** Exe the PLAY flow launches: launcher when present, game client otherwise. */
    public File getStartExe() {
        File launcher = getLauncherExe();
        return launcher.isFile() ? launcher : getClientExe();
    }

    private File findIgnoreCase(String name) {
        File exact = new File(root, name);
        if (exact.isFile()) return exact;
        File[] files = root.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().equalsIgnoreCase(name)) return file;
            }
        }
        return exact;
    }

    public File getMarkerFile() {
        return new File(root, "voidmobile.json");
    }
}
