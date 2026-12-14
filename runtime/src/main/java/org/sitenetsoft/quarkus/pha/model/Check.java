package org.sitenetsoft.quarkus.pha.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import io.quarkus.qute.TemplateData;

import java.util.Objects;

/**
 * Typed model for the Check (checkbox) component ({@code pf-v6-c-check}).
 *
 * <pre>
 * Check.of("cb-basic").label("Accept terms").build()
 * Check.of("cb-req").label("I agree to the terms").required().build()
 * Check.of("cb-rev").label("Label first").reversed().build()
 * Check.standalone("cb-standalone", "Select all rows").build()
 * </pre>
 *
 * <p>Ids derive as in the shell: {@code {id}-wrap} on the wrapper, the input
 * carries {@code id} itself, {@code {id}-description} wires aria-describedby.
 */
@TemplateData
@JsonDeserialize(builder = Check.Builder.class)
public final class Check {

    private final String id;
    private final String label;
    private final String ariaLabel;
    private final String description;
    private final String body;
    private final boolean checked;
    private final boolean disabled;
    private final boolean required;
    private final boolean reversed;
    private final boolean standalone;
    private final String attrs;

    private Check(Builder b) {
        this.id = b.id;
        this.label = b.label;
        this.ariaLabel = b.ariaLabel;
        this.description = b.description;
        this.body = b.body;
        this.checked = b.checked;
        this.disabled = b.disabled;
        this.required = b.required;
        this.reversed = b.reversed;
        this.standalone = b.standalone;
        this.attrs = b.attrs;
    }

    public static Builder of(String id) {
        Builder b = new Builder();
        b.id = Objects.requireNonNull(id, "id");
        return b;
    }

    /** No visible label — pair with an external accessible name. */
    public static Builder standalone(String id, String ariaLabel) {
        Builder b = of(id);
        b.standalone = true;
        b.ariaLabel = Objects.requireNonNull(ariaLabel, "ariaLabel");
        return b;
    }

    public String id() {
        return id;
    }

    public String label() {
        return label;
    }

    public String ariaLabel() {
        return ariaLabel;
    }

    public String description() {
        return description;
    }

    public String bodyText() {
        return body;
    }

    public boolean isChecked() {
        return checked;
    }

    public boolean isDisabled() {
        return disabled;
    }

    public boolean isRequired() {
        return required;
    }

    public boolean isReversed() {
        return reversed;
    }

    public boolean isStandalone() {
        return standalone;
    }

    /**
     * Raw attribute passthrough on the control element itself ({@code data-*}, {@code autocomplete},
     * {@code hx-*}, {@code x-*}). Template-author controlled: never
     * build it from user data, never {@code style=} or {@code on*=} handlers.
     */
    public String attrs() {
        return attrs;
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static final class Builder {
        private String id;
        private String label;
        private String ariaLabel;
        private String description;
        private String body;
        private boolean checked;
        private boolean disabled;
        private boolean required;
        private boolean reversed;
        private boolean standalone;

        private String attrs;

        private Builder() {
        }

        /** Raw attribute passthrough on the control element; see {@link Check#attrs()}. */
        public Builder attrs(String attrs) {
            this.attrs = attrs;
            return this;
        }

        public Builder label(String label) {
            this.label = label;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /** Extra body content under the description — fine print or links. */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder checked() {
            this.checked = true;
            return this;
        }

        public Builder checked(boolean checked) {
            this.checked = checked;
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

        public Builder required() {
            this.required = true;
            return this;
        }

        public Builder required(boolean required) {
            this.required = required;
            return this;
        }

        /** Label before the input (DOM order — PF v6 has no modifier class). */
        public Builder reversed() {
            this.reversed = true;
            return this;
        }

        public Builder reversed(boolean reversed) {
            this.reversed = reversed;
            return this;
        }


        /* JSON contract: field-named setters (generated for the view-model contract). */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder ariaLabel(String ariaLabel) {
            this.ariaLabel = ariaLabel;
            return this;
        }

        public Builder standalone(boolean standalone) {
            this.standalone = standalone;
            return this;
        }

        public Check build() {
            if (!standalone && label == null) {
                throw new IllegalStateException("A check needs a label (or use Check.standalone)");
            }
            return new Check(this);
        }
    }
}
