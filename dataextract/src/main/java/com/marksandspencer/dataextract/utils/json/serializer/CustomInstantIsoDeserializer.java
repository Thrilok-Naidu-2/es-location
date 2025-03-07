package com.marksandspencer.dataextract.utils.json.serializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.time.Instant;

import static com.marksandspencer.dataextract.utils.datetime.InstantUtils.fromIsoDateTime;

//import static com.marksandspencer.utils.datetime.InstantUtils.fromIsoDateTime;

/**
 * This custom deserializer provides Instant from a ISO-8601 date&time string.
 * Custom deserializer is used because the default Jackson Instant deserializer expects different format
 * and could not achieve the required result with the @JsonFormat annotation either.
 */
public class CustomInstantIsoDeserializer extends JsonDeserializer<Instant> {

    @Override
    public Instant deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException, JsonProcessingException {
        JsonNode node = p.getCodec().readTree(p);
        String text = node.asText();
        return fromIsoDateTime(text);
    }
}
