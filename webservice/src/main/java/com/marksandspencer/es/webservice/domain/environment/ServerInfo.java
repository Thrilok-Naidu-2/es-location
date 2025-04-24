package com.marksandspencer.es.webservice.domain.environment;

import jakarta.inject.Singleton;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by c2072347 on 11/04/2017.
 */
@Singleton
@Getter
@Setter
public class ServerInfo {

    private int port;

}
