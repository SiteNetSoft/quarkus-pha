package org.sitenetsoft.quarkus.pha.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import io.quarkus.qute.TemplateData;

import java.util.Objects;

/**
 * One suggestion of a {@link Lookup}: the key it stores, the description it shows, and an
 * optional secondary line. A suggestion endpoint renders a list of these with
 * {@code components/forms/lookup-options}.
 *
 * <pre>
 * LookupOption.of("10010", "Acme Ltd [10010]").detail("Customer, Montréal").build()
 * </pre>
 */
@TemplateData
@JsonDeserialize(builder = LookupOption.Builder.class)
public final class LookupOption {

    private final String key;
    private final String description;
    private final String detail;

    private LookupOption(Builder b) {
        this.key = b.key;
        this.description = b.description;
        this.detail = b.detail;
    }

    public static Builder of(String key, String description) {
        Builder b = new Builder();
        b.key = Objects.requireNonNull(key, "key");
        b.description = Objects.requireNonNull(description, "description");
        return b;
    }

    public String key() {
        return key;
    }

    public String description() {
        return description;
    }

    public String detail() {
        return detail;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String key;
        private String description;
        private String detail;

        private Builder() {
        }

        /** A secondary line under the description. */
        public Builder detail(String detail) {
            this.detail = detail;
            return this;
        }

        /* JSON contract: field-named setters (generated for the view-model contract). */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public LookupOption build() {
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(description, "description");
            return new LookupOption(this);
        }
    }
}
