package com.marksandspencer.dataextract.helper;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.marksandspencer.dataextract.utils.json.serializer.CustomInstantIsoSerializer;
import com.marksandspencer.dataextract.utils.json.serializer.CustomLocalDateIsoSerializer;


import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;

public class ExtractUtility {

    private final String tempDir;

    private final String tempFileName;

    public ExtractUtility(String tempDir, String tempFileName) {
        this.tempFileName = tempFileName;
        this.tempDir = tempDir;
    }

    public <T> String createJsonFile(T items) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();

        //subject to correction
        // Register JavaTimeModule (to support LocalDate)
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
//
//        // Register Custom Serializer for LocalDate
//        SimpleModule module = new SimpleModule();
//        module.addSerializer(LocalDate.class, new CustomLocalDateIsoSerializer());
//        module.addSerializer(Instant.class, new CustomInstantIsoSerializer());
//        mapper.registerModule(module);

        final File tempFile = new File(tempDir, tempFileName);

        mapper.writeValue(tempFile, items);

        return tempFile.getAbsolutePath();
    }
}
