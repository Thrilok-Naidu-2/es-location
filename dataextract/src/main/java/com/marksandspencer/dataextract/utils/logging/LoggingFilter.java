package com.marksandspencer.dataextract.utils.logging;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.apache.commons.lang3.StringUtils;
//import org.slf4j.MDC;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.UUID;

public class LoggingFilter /*extends OncePerRequestFilter*/ {
//
//    private String appUuidKey;
//
//    private boolean isLowerCaseToken;
//
//    /**
//     * Creates a LoggingFilter instance which can be configured in Filter chain to log request URI, unique token or transaction ID
//     * and also to log response headers like response status, response time, and response transaction ID.
//     *
//     * @param appUuidKey The name using which the unique token or transaction ID to be logged
//     *
//     * @deprecated Use the other constructor, which accepts an additional boolean value to set the case of the unique token or transactin ID explicitly.
//     *
//     */
//    @Deprecated
//    public LoggingFilter(final String appUuidKey) {
//        this.appUuidKey = appUuidKey;
//    }
//
//    /**
//     * Creates a LoggingFilter instance which can be configured in Filter chain to log request URI, unique token or transaction ID
//     * and also to log response headers like response status, response time, and response transaction ID.
//     *
//     * @param appUuidKey The name using which the unique token or transaction ID to be logged
//     * @param isLowerCaseToken set as true, if the unique token or transationID to be set is in lower case.
//     *                            If the token or transationID to be set in upper case, this has to be set as false.
//     *
//     */
//    public LoggingFilter(final String appUuidKey, boolean isLowerCaseToken) {
//        this.appUuidKey = appUuidKey;
//        this.isLowerCaseToken = isLowerCaseToken;
//    }
//
//    @Override
//    protected void doFilterInternal(final HttpServletRequest request, final HttpServletResponse response, final FilterChain filterChain) throws ServletException, IOException {
//
//        try {
//            String token = StringUtils.isNotBlank(request.getHeader(appUuidKey))
//                    ? request.getHeader(appUuidKey) : UUID.randomUUID().toString();
//            if (isLowerCaseToken) {
//                token = token.toLowerCase().replace("-", "");
//            } else {
//                token = token.toUpperCase().replace("-", "");
//            }
//            MDC.put(appUuidKey, token);
//            response.addHeader(appUuidKey, token);
//
//            logger.info("request Uri: " + request.getRequestURI()
//                        + (request.getQueryString() != null ? "?" + request.getQueryString() : ""));
//            filterChain.doFilter(request, response);
//
//        } finally {
//            logger.info("response Status: " + response.getStatus());
//            logger.info("response Timestamp: " + response.getHeader("Date"));
//            logger.info("response Transaction Id: " + response.getHeader(appUuidKey));
//            MDC.clear();
//        }
//    }
}