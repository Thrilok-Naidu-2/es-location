package com.marksandspencer.dataextract.utils.json.serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.io.IOException;

public class JsonSerializerUtils {

    public static <T> String serialize(Class<? extends T> type, JsonSerializer<T> serializer, T object) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        SimpleModule module = new SimpleModule();
        module.addSerializer(type, serializer);
        objectMapper.registerModule(module);

        String serializedObject = objectMapper.writeValueAsString(object);
        return serializedObject;
    }

    public static <T> T deserialize(Class<T> type, JsonDeserializer<T> deserializer, String serialized) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        SimpleModule module = new SimpleModule();
        module.addDeserializer(type, deserializer);
        objectMapper.registerModule(module);

        T deserializedObject = objectMapper.readValue(serialized, type);
        return deserializedObject;
    }

}
