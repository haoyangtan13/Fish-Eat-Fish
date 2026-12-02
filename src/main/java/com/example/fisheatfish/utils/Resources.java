package com.example.fisheatfish.utils;

import java.net.URISyntaxException;
import java.net.URL;

/** Resolves files under src/main/resources so images and sounds load on any machine. */
public final class Resources {

    private Resources() {
    }

    /** Returns a URL string for a classpath resource, e.g. "/sound/bgm.wav". */
    public static String url(String path) {
        URL resource = Resources.class.getResource(path);
        if (resource == null) {
            throw new IllegalArgumentException("Resource not found: " + path);
        }
        try {
            return resource.toURI().toString();
        } catch (URISyntaxException e) {
            return resource.toExternalForm();
        }
    }
}
