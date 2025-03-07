package com.marksandspencer.dataextract.utils.json.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchema;
import com.github.fge.jsonschema.main.JsonSchemaFactory;
import jakarta.inject.Singleton;

import java.io.IOException;

/**
 * A utility class which provides methods to validate an object against a given schema.
 *
 * @deprecated in favour of {@link com.marksandspencer.dataextract.utils.json.util.JsonValidationUtils}
 *
 * @see com.marksandspencer.dataextract.utils.json.util.JsonValidationUtils
 *
 */
@Deprecated(since = "3.3.1001", forRemoval = true)
@Singleton
public class ValidationJsonUtils {

    private final String uri; // = "resource:/contract/raml/responses/product.schema.json#/properties/product";

    public ValidationJsonUtils(final String schemaUri) {
        this.uri = schemaUri;
    }

    /**
     * This method will test your java object against a given schema.
     *
     * @param object
     *         the java object to create json from
     * @return report from the json vs schema validation
     * @throws IOException
     *         file not found
     * @throws ProcessingException
     *         not valid json
     * @deprecated use {@link com.marksandspencer.utils.json.util.JsonValidationUtils#validateObjectAgainstSchema(Object, String)} instead
     *
     * @see com.marksandspencer.utils.json.util.JsonValidationUtils#validateObjectAgainstSchema(Object, String)
     *
     *
     */
    @Deprecated(since = "3.3.1001", forRemoval = true)
    public ProcessingReport getJsonValidationReport(final Object object) throws IOException, ProcessingException {
        return getJsonValidationReport(object, uri);
    }

    /**
     * This method will test your java object against a given schema.
     *
     * @param object
     *         the java object to create json from
     * @param overrideUri
     *      string of the schema in resource:/ format
     * @return report from the json vs schema validation
     * @throws IOException
     *         file not found
     * @throws ProcessingException
     *         not valid json
     * @deprecated use {@link com.marksandspencer.utils.json.util.JsonValidationUtils#validateObjectAgainstSchema(Object, String)} instead
     *
     *
     * @see com.marksandspencer.utils.json.util.JsonValidationUtils#validateObjectAgainstSchema(Object, String)
     *
     */
    @Deprecated(since = "3.3.1001", forRemoval = true)
    public static ProcessingReport getJsonValidationReport(final Object object, final String overrideUri) throws IOException, ProcessingException {
        // Create json tree from the product object
        final ObjectMapper mapper = new ObjectMapper();
        JavaTimeModule module = new JavaTimeModule();
        mapper.registerModule(module);
        final JsonNode node = mapper.valueToTree(object);

        // Create json schema using product schema
        final JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
        final JsonSchema schema = factory.getJsonSchema(overrideUri);
        return schema.validateUnchecked(node, true);
    }
}
