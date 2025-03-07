package com.marksandspencer.dataextract.utils.json.serializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.time.LocalDate;

/**
 * This custom deserializer provides LocalDate from a ISO-8601 date string.
 * Custom deserializer is used because the default Jackson LocalDate deserializer expects different format
 * and could not achieve the required result with the @JsonFormat annotation either.
 */
public class CustomLocalDateIsoDeserializer extends JsonDeserializer<LocalDate> {

    @Override
    public LocalDate deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException, JsonProcessingException {
        JsonNode node = p.getCodec().readTree(p);
        String text = node.asText();
        return LocalDate.parse(text);
    }
}
