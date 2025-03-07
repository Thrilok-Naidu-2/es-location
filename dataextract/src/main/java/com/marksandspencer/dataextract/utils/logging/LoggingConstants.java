package com.marksandspencer.dataextract.utils.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;

/**
 * We want to keep to the schema as much as possible but some values will not be found in the XML messages.
 * For required fields we need to save a string, not null.
 */
public class LoggingConstants {

    public static final String SELECTED_MDC_KEYS_FOR_THREADS = "mdcKeys";

    public static final String STRING_NOT_DEFINED = "NotDefined";

    // For some attributes we want to stick to ISO formats, e.g. country code, which has a limit of characters
    public static final String STRING_SHORT_NOT_DEFINED = "ND";

    public static final int INT_NOT_DEFINED = -1;

    public static final double DOUBLE_NOT_DEFINED = -1.0;

    public static final Instant INSTANT_NOT_DEFINED = Instant.EPOCH;

    public static final LocalDate LOCAL_DATE_NOT_DEFINED = LocalDate.ofEpochDay(0);

    public static final LocalTime LOCAL_TIME_NOT_DEFINED = LocalTime.MIN;

    public static final LocalDateTime LOCAL_DATE_TIME_NOT_DEFINED = LocalDateTime.ofEpochSecond(0, 0, ZoneOffset.UTC);

    public static final Logger logger = LoggerFactory.getLogger(LoggingConstants.class.getName());

    public static void logRequiredAttributeMsg(final String attributeName) {
        logger.warn("Failing attribute: " + attributeName);
    }
}
