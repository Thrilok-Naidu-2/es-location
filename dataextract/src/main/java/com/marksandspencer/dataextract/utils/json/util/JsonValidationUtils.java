package com.marksandspencer.dataextract.utils.json.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SchemaLocation;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class JsonValidationUtils {
    private final JsonSchemaFactory jsonSchemaFactory;

    private final Map<String, JsonSchema> jsonSchemaMap;

    private final ObjectMapper objectMapper;

    public JsonValidationUtils(final String schemaDirectory, final ObjectMapper objectMapper) {

        this.jsonSchemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012, builder ->
                // This creates a mapping from $id which starts with https://www.example.org/ to the retrieval URI classpath:schema/
                builder.schemaMappers(schemaMappers -> schemaMappers.mapPrefix("https://www.example.com/schema", "resource:/".concat(schemaDirectory)))
        );
        jsonSchemaMap = Collections.synchronizedMap(new HashMap<>());
        this.objectMapper = objectMapper;

    }

    /**
     * This method will test a given object against a given schema.
     *
     * @param object
     *         the object to validate
     * @param schemaName
     *      the name of schema to be used for validation
     * @return a Set of validation messages, if the validation fails, an empty Set otherwise.
     * @throws IllegalArgumentException if the object is not a valid object for schema validation
     */
    public Set<ValidationMessage> validateObjectAgainstSchema(final Object object, final String schemaName) {
        JsonSchema jsonSchema = jsonSchemaMap.get(schemaName);
        JsonNode jsonNode = null;
        if (jsonSchema == null) {
            jsonSchema = jsonSchemaFactory.getSchema(SchemaLocation.of("https://www.example.com/schema/".concat(schemaName)));
            jsonSchema.initializeValidators();
            jsonSchemaMap.put(schemaName, jsonSchema);
        }
        jsonNode = this.objectMapper.valueToTree(object);
        return jsonSchema.validate(jsonNode,
                executionContext -> executionContext.getExecutionConfig().setFormatAssertionsEnabled(true));
    }
}
