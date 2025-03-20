package com.marksandspencer.es.webservice;

import io.micronaut.runtime.Micronaut;

public class Application {
    public static void main(String[] args) {
        Micronaut.run(Application.class, args);
    }

//    @Bean
//    @Autowired
//    public MappedInterceptor getMappedInterceptor(LoggerInterceptor loggerInterceptor) {
//        return new MappedInterceptor(new String[]{"/api/**"}, loggerInterceptor);
//    }
//
//    @ControllerAdvice
//    public static class MyExceptionHandler {
//        @ExceptionHandler(RequestHeaderMissingException.class)
//        @ResponseBody
//        public Map<String, Object> handler() {
//            Map<String, Object> errorMap = new HashMap<>();
//            errorMap.put("status", "error");
//            errorMap.put("message", "Sorry, your request is missing the 'Application-Name' header.");
//            return errorMap;
//        }
//    }
}