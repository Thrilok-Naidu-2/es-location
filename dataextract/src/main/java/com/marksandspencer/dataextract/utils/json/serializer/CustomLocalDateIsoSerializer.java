package com.marksandspencer.dataextract.utils.json.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;
import java.time.LocalDate;

/**
 * This custom serializer provides the ISO-8601 format of a LocalDate.
 * Custom serializer is used because while Jackson can serialize LocalDate but the format is not ISO-8601 format.
 * Also could not achieve the required result with the @JsonFormat annotation.
 */
public class CustomLocalDateIsoSerializer extends StdSerializer<LocalDate> {

    public CustomLocalDateIsoSerializer() {
        super(LocalDate.class);
    }

    @Override
    public void serialize(final LocalDate value, final JsonGenerator gen, final SerializerProvider provider) throws IOException {
        gen.writeString(value.toString());
    }

}