package com.marksandspencer.dataextract.logging;

import io.micronaut.aop.Around;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Around
@Retention(RetentionPolicy.RUNTIME)
public @interface AspectjLogger {
}
