package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "city",
        "postcode",
        "country",
        "addressLine"
        })
@XmlType(propOrder = {
        "city",
        "postcode",
        "country",
        "addressLine"
        })
@XmlRootElement(name = "address")
//@MappedEntity("Address")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class Address {

    @Id
    @JsonProperty
    //@MappedProperty(value = "_id")
    private String addressId;

    @JsonProperty
    //@MappedProperty(value = "city")
    private String city;

    @JsonProperty
    //@MappedProperty(value = "postcode")
    private String postcode;

    @JsonProperty
    //@MappedProperty(value = "country")
    private String country;

    @JsonProperty
    //@MappedProperty(value = "addressLine")
    private String addressLine;

//    public String getAddressId() {
//        return addressId;
//    }
//
//    public void setAddressId(String addressId) {
//        this.addressId = addressId;
//    }

    public String getCity() {
        return city;
    }

    public void setCity(final String city) {
        this.city = city;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(final String postcode) {
        this.postcode = postcode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(final String country) {
        this.country = country;
    }

    public String getAddressLine() {
        return addressLine;
    }

    public void setAddressLine(final String addressLine) {
        this.addressLine = addressLine;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        final Address address = (Address) o;

        return new EqualsBuilder()
                .append(city, address.city)
                .append(postcode, address.postcode)
                .append(country, address.country)
                .append(addressLine, address.addressLine)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(city)
                .append(postcode)
                .append(country)
                .append(addressLine)
                .toHashCode();
    }

    @Override
    public String toString() {
        return "Address{"
                + "city='"
                + city
                + '\''
                + ", postcode='"
                + postcode
                + '\''
                + ", country='"
                + country
                + '\''
                + ", addressLine='"
                + addressLine
                + '\''
                + '}';
    }
}