package com.marksandspencer.es.webservice.logging;

import io.micronaut.aop.Around;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Around
@Retention(RetentionPolicy.RUNTIME)
public @interface AspectjLogger {
}
