package com.marksandspencer.dataextract.helper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;

public class ExtractUtility {

    private final String tempDir;

    private final String tempFileName;

    public ExtractUtility(String tempDir, String tempFileName) {
        this.tempFileName = tempFileName;
        this.tempDir = tempDir;
    }

    public <T> String createJsonFile(T items) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        final File tempFile = new File(tempDir, tempFileName);

        mapper.writeValue(tempFile, items);

        return tempFile.getAbsolutePath();
    }
}
