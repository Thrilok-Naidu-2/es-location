package com.marksandspencer.es.webservice.configuration;


import com.marksandspencer.es.webservice.domain.environment.ServerInfo;
import io.micronaut.runtime.event.annotation.EventListener;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class ApplicationEventListener /*implements ApplicationListener<ServletWebServerInitializedEvent>*/ {

    @Inject
    ServerInfo serverInfo;


//    @Override
//    @EventListener
//    public void onApplicationEvent(final ServletWebServerInitializedEvent event) {
//        final int port = event.getWebServer().getPort();
//        serverInfo.setPort(port);
//    }
}
