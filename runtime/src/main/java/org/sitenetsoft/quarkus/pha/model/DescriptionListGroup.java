package org.sitenetsoft.quarkus.pha.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import io.quarkus.qute.TemplateData;

import java.util.Objects;

/**
 * One term/description pair of a {@link DescriptionList}. The description is
 * plain text, an anchor, or a PatternFly inline link button with a leading
 * icon; decorate the term with {@link #termIcon}.
 */
@TemplateData
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DescriptionListGroup {

    public enum Kind { TEXT, LINK, LINK_BUTTON, HTML }

    private Kind kind;
    private String term;
    private String termIcon;
    private String descText;
    private String href;
    private String buttonIcon;
    private String descHtml;
    private String id;
    private String css;
    private String termCss;
    private String descCss;

    private DescriptionListGroup() {
    }

    private DescriptionListGroup copy() {
        DescriptionListGroup g = new DescriptionListGroup();
        g.kind = kind;
        g.term = term;
        g.termIcon = termIcon;
        g.descText = descText;
        g.href = href;
        g.buttonIcon = buttonIcon;
        g.descHtml = descHtml;
        g.id = id;
        g.css = css;
        g.termCss = termCss;
        g.descCss = descCss;
        return g;
    }

    /** Plain text description. */
    public static DescriptionListGroup of(String term, String descText) {
        DescriptionListGroup g = new DescriptionListGroup();
        g.kind = Kind.TEXT;
        g.term = Objects.requireNonNull(term, "term");
        g.descText = Objects.requireNonNull(descText, "descText");
        return g;
    }

    /** Anchor description ({@code <a href="#">}). */
    public static DescriptionListGroup link(String term, String descText) {
        return link(term, descText, "#");
    }

    /** Anchor description with an explicit href. */
    public static DescriptionListGroup link(String term, String descText, String href) {
        DescriptionListGroup g = of(term, descText);
        g.kind = Kind.LINK;
        g.href = Objects.requireNonNull(href, "href");
        return g;
    }

    /** Inline link-button description with a leading icon, e.g. {@code "fa:circle-plus"}. */
    public static DescriptionListGroup linkButton(String term, String descText, String buttonIcon) {
        DescriptionListGroup g = of(term, descText);
        g.kind = Kind.LINK_BUTTON;
        g.buttonIcon = Objects.requireNonNull(buttonIcon, "buttonIcon");
        return g;
    }

    /** Copy with a leading term icon, e.g. {@code "fa:cube"}. */
    /**
     * Group whose description is trusted HTML rendered unescaped (a {@code <time datetime>}, a link
     * with a class, a formatted amount). Template-author controlled: never user data without escaping.
     */
    public static DescriptionListGroup html(String term, String descHtml) {
        DescriptionListGroup g = new DescriptionListGroup();
        g.kind = Kind.HTML;
        g.term = Objects.requireNonNull(term, "term");
        g.descHtml = Objects.requireNonNull(descHtml, "descHtml");
        return g;
    }

    /** Copy with a DOM id on the group element. */
    public DescriptionListGroup id(String id) {
        DescriptionListGroup g = copy();
        g.id = Objects.requireNonNull(id, "id");
        return g;
    }

    /** Copy with extra classes on the group element (microformat roots such as {@code h-adr}, test hooks). */
    public DescriptionListGroup css(String css) {
        DescriptionListGroup g = copy();
        g.css = Objects.requireNonNull(css, "css");
        return g;
    }

    /** Copy with extra classes on the term text element. */
    public DescriptionListGroup termCss(String termCss) {
        DescriptionListGroup g = copy();
        g.termCss = Objects.requireNonNull(termCss, "termCss");
        return g;
    }

    /** Copy with extra classes on the description text element (microformat properties such as {@code p-given-name}). */
    public DescriptionListGroup descriptionCss(String descCss) {
        DescriptionListGroup g = copy();
        g.descCss = Objects.requireNonNull(descCss, "descCss");
        return g;
    }

    public DescriptionListGroup termIcon(String termIcon) {
        DescriptionListGroup g = copy();
        g.termIcon = Objects.requireNonNull(termIcon, "termIcon");
        return g;
    }

    public String term() {
        return term;
    }

    public String termIcon() {
        return termIcon;
    }

    public String descText() {
        return descText;
    }

    public boolean isLink() {
        return kind == Kind.LINK;
    }

    public boolean isLinkButton() {
        return kind == Kind.LINK_BUTTON;
    }

    public boolean isHtml() {
        return kind == Kind.HTML;
    }

    public String descHtml() {
        return descHtml;
    }

    public String id() {
        return id;
    }

    public String css() {
        return css;
    }

    public String termCss() {
        return termCss;
    }

    public String descCss() {
        return descCss;
    }

    public String href() {
        return href;
    }

    public String buttonIcon() {
        return buttonIcon;
    }
}
