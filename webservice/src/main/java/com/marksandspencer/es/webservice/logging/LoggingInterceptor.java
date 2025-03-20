package com.marksandspencer.es.webservice.logging;

import io.micronaut.aop.InterceptorBean;
import io.micronaut.aop.MethodInterceptor;
import io.micronaut.aop.MethodInvocationContext;
import io.micronaut.core.annotation.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;

@InterceptorBean(AspectjLogger.class)
public class LoggingInterceptor implements MethodInterceptor<Object, Object> {

    private static final Logger LOGGER = LoggerFactory.getLogger("es-location-service-webservice-aop");

    @Override
    public @Nullable Object intercept(MethodInvocationContext<Object, Object> context) {
        String methodName = context.getTargetMethod().getName();
        String declaringClass = context.getDeclaringType().getName();

        Instant start = Instant.now();
        LOGGER.trace("Entering method: '{}' of class [{}] with arguments: {}",
                methodName, declaringClass, context.getParameterValues());

        try {
            Object result = context.proceed();
            long elapsedTime = Instant.now().toEpochMilli() - start.toEpochMilli();
            LOGGER.trace("Exiting method: '{}' of class [{}] with result: {} took {} ms",
                    methodName, declaringClass, result, elapsedTime);
            return result;
        } catch (Throwable t) {
            LOGGER.error("Exception in method: '{}' of class [{}]", methodName, declaringClass, t);
            throw t;
        }
    }
}

