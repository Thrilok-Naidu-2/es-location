package com.marksandspencer.es.webservice.domain.environment;

import jakarta.inject.Singleton;

/**
 * Created by c2072347 on 11/04/2017.
 */
@Singleton
public class ServerInfo {

    private int port;

    public int getPort() {
        return port;
    }

    public void setPort(final int port) {
        this.port = port;
    }
}
