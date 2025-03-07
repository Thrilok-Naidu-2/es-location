package com.marksandspencer.dataextract.utils.json.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;
import java.time.Instant;

/**
 * This custom serializer provides the ISO-8601 format of an Instant.
 * Custom serializer is used because while Jackson can serialize Instant but the format is not ISO-8601 format.
 * Also could not achieve the required result with the @JsonFormat annotation.
 */
public class CustomInstantIsoSerializer extends StdSerializer<Instant> {

    public CustomInstantIsoSerializer() {
        super(Instant.class);
    }

    @Override
    public void serialize(final Instant value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException, JsonProcessingException {
        //Instant.toString() provides the ISO-8601 format by contract
        gen.writeString(value.toString());
    }
}
