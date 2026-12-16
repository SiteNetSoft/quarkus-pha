package org.sitenetsoft.quarkus.pha.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import io.quarkus.qute.TemplateData;

import java.util.Objects;

/**
 * Typed model for the Lookup component: a reference picker that stores a key and shows its
 * description. It composes PatternFly's typeahead menu toggle, a menu of options filled by the
 * server over htmx, and a Browse button that opens a modal with a full search, or follows a
 * plain link when JavaScript is off.
 *
 * <pre>
 * Lookup.of("owner", "ownerPartyId")
 *     .label("Owner")
 *     .suggestUrl("/parties/suggest")       // returns lookup-options markup for ?q=
 *     .browseUrl("/parties/find?pick=owner") // full search page or modal body
 *     .value("10010").description("Acme Ltd [10010]")
 *     .build()
 * </pre>
 *
 * <p>The visible input carries the description and the name {@code {id}-q}; the key travels in
 * a hidden input named {@link #name()}. Picking an option, in the menu or in the browse modal,
 * fires {@code pha-lookup-picked} with {@code {id, key, description}} on the component root.
 */
@TemplateData
@JsonDeserialize(builder = Lookup.Builder.class)
public final class Lookup {

    private final String id;
    private final String name;
    private final String label;
    private final String value;
    private final String description;
    private final String suggestUrl;
    private final String browseUrl;
    private final String browseLabel;
    private final String placeholder;
    private final String queryParam;
    private final int minLength;
    private final int delayMs;
    private final boolean required;
    private final boolean disabled;
    private final String validated;
    private final String attrs;

    private Lookup(Builder b) {
        this.id = b.id;
        this.name = b.name;
        this.label = b.label;
        this.value = b.value;
        this.description = b.description;
        this.suggestUrl = b.suggestUrl;
        this.browseUrl = b.browseUrl;
        this.browseLabel = b.browseLabel;
        this.placeholder = b.placeholder;
        this.queryParam = b.queryParam;
        this.minLength = b.minLength;
        this.delayMs = b.delayMs;
        this.required = b.required;
        this.disabled = b.disabled;
        this.validated = b.validated;
        this.attrs = b.attrs;
    }

    /**
     * Starts a lookup.
     * @param id the DOM id; derives {@code {id}-field}, {@code {id}-listbox}, {@code {id}-value}, {@code {id}-browse}
     * @param name the name of the hidden input that submits the key
     * @return the builder
     */
    public static Builder of(String id, String name) {
        Builder b = new Builder();
        b.id = Objects.requireNonNull(id, "id");
        b.name = Objects.requireNonNull(name, "name");
        return b;
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    /** The accessible name of the text input and of the Browse button; the visible label is the form group's. */
    public String label() {
        return label;
    }

    public String value() {
        return value;
    }

    /** What the input shows: the description, or the key when there is none. */
    public String displayText() {
        if (description != null && !description.isEmpty()) {
            return description;
        }
        return value == null ? "" : value;
    }

    public String suggestUrl() {
        return suggestUrl;
    }

    public String browseUrl() {
        return browseUrl;
    }

    public String browseLabel() {
        return browseLabel;
    }

    public String placeholder() {
        return placeholder;
    }

    /** The name of the query parameter that carries the typed text to the suggestion endpoint (default {@code q}). */
    public String queryParam() {
        return queryParam;
    }

    public int minLength() {
        return minLength;
    }

    public int delayMs() {
        return delayMs;
    }

    public boolean isRequired() {
        return required;
    }

    public boolean isDisabled() {
        return disabled;
    }

    public String validated() {
        return validated;
    }

    public boolean isError() {
        return "error".equals(validated);
    }

    /** The id of the browse modal, {@code {id}-browse}. */
    public String browseModalId() {
        return id + "-browse";
    }

    /** The browse modal's title: the Browse label and the field label. */
    public String browseTitle() {
        return label == null || label.isEmpty() ? browseLabel : browseLabel + ": " + label;
    }

    /** Whether the component has a server endpoint for suggestions. */
    public boolean isSuggest() {
        return suggestUrl != null && !suggestUrl.isEmpty();
    }

    /** Whether the component offers a full search to browse. */
    public boolean isBrowse() {
        return browseUrl != null && !browseUrl.isEmpty();
    }

    /**
     * Raw attribute passthrough on the visible input. Template-author controlled: never build it
     * from user data, never {@code style=} or {@code on*=} handlers.
     */
    public String attrs() {
        return attrs;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String id;
        private String name;
        private String label;
        private String value;
        private String description;
        private String suggestUrl;
        private String browseUrl;
        private String browseLabel = "Browse";
        private String placeholder;
        private String queryParam = "q";
        private int minLength = 1;
        private int delayMs = 300;
        private boolean required;
        private boolean disabled;
        private String validated;
        private String attrs;

        private Builder() {
        }

        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /** The key the hidden input submits. */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /** What the visible input shows for the current key. */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /** GET endpoint called with {@code ?q=}; returns {@code components/forms/lookup-options} markup. */
        public Builder suggestUrl(String suggestUrl) {
            this.suggestUrl = suggestUrl;
            return this;
        }

        /** Page with the full search: the modal body over htmx, the link target without JavaScript. */
        public Builder browseUrl(String browseUrl) {
            this.browseUrl = browseUrl;
            return this;
        }

        public Builder browseLabel(String browseLabel) {
            this.browseLabel = browseLabel;
            return this;
        }

        public Builder placeholder(String placeholder) {
            this.placeholder = placeholder;
            return this;
        }

        /** The query parameter that carries the typed text (default {@code q}). */
        public Builder queryParam(String queryParam) {
            this.queryParam = queryParam;
            return this;
        }

        /** Characters typed before the first suggestion request (default 1). */
        public Builder minLength(int minLength) {
            this.minLength = minLength;
            return this;
        }

        /** Debounce of the suggestion requests in milliseconds (default 300). */
        public Builder delayMs(int delayMs) {
            this.delayMs = delayMs;
            return this;
        }

        public Builder required() {
            this.required = true;
            return this;
        }

        public Builder required(boolean required) {
            this.required = required;
            return this;
        }

        public Builder disabled() {
            this.disabled = true;
            return this;
        }

        public Builder disabled(boolean disabled) {
            this.disabled = disabled;
            return this;
        }

        /** error | success | warning: the PatternFly status of the input. */
        public Builder validated(String validated) {
            this.validated = validated;
            return this;
        }

        /** Raw attribute passthrough on the visible input; see {@link Lookup#attrs()}. */
        public Builder attrs(String attrs) {
            this.attrs = attrs;
            return this;
        }

        /* JSON contract: field-named setters (generated for the view-model contract). */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Lookup build() {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(name, "name");
            return new Lookup(this);
        }
    }
}
