package com.marksandspencer.dataextract.utils.logging;

import org.slf4j.MDC;

import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A Utility class with logging related utility methods.
 */
public class LoggingUtils {

    private LoggingUtils() {

    }

    /**
     * Returns the transactionId in lower case, which is already set in MDC with the key <strong>appUuidKey</strong> provided.
     * If the provided key is not available in MDC, a new transactionId is generated and returned after setting in MDC with <strong>x-transaction-id</strong> as key
     * If the provided key is null, the key will be considered as <strong>x-transaction-id</strong>
     *
     * @param appUuidKey the key with which transaction Id should be retrieved/set.
     * @return the transactionId for the <strong>appUuidKey</strong> if present in Context, or one is set and returned with key <strong>appUuidKey</strong>.
     *
     */
    public static String retrieveTransactionId(final String appUuidKey) {
        String key;
        if (appUuidKey == null) {
            key = "x-transaction-id";
        } else {
            key = appUuidKey;
        }
        String transactionId = MDC.get(key);
        if (transactionId != null) {
            Pattern p = Pattern.compile("[a-z0-9]([-a-z0-9]*[a-z0-9])?(\\\\\\\\.[a-z0-9]([-a-z0-9]*[a-z0-9])?)*");
            Matcher transactionIdMatcher = p.matcher(transactionId.toLowerCase());
            if (transactionIdMatcher.matches()) {
                return MDC.get(key).toLowerCase();
            }
        }
        String uuId = UUID.randomUUID().toString().toLowerCase();
        MDC.put(key, uuId);
        return uuId;
    }
}
