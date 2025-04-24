package com.marksandspencer.es.webservice.domain.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

/**
 * Used to make consistent response for json or xml.
 */
@JsonRootName(value = "message")
@NoArgsConstructor
@Getter
@ToString
public class MessageResponse {

    /**
     * The message.
     */
    @JsonProperty
    @Setter(AccessLevel.NONE)
    private String message;

    /**
     * Constructor to create a message to send in a controller response.
     *
     * @param message string representation of message to pass
     */
    public MessageResponse(final String message) {
        setMessage(message);
    }

    public void setMessage(final String message) {
        String errorReference = UUID.randomUUID().toString();
        this.message = message + " : Error Reference: " + errorReference;
    }

}
