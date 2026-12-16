package org.sitenetsoft.quarkus.pha.it;

import io.quarkus.qute.TemplateGlobal;
import org.sitenetsoft.quarkus.pha.model.Lookup;

/**
 * Demo data for the lookup examples. Globals so the standalone example route, which renders
 * templates without data, sees them too. Mirrored by the snippets in
 * resources/code-samples/lookup/ served on the example cards' Java tab.
 */
@TemplateGlobal
public class LookupDemoData {

    public static Lookup lookupBasic = Lookup.of("lookup-basic", "itemId")
            .label("Infrastructure item")
            .suggestUrl("/api/htmx/lookup/suggest?id=lookup-basic")
            .browseUrl("/api/htmx/lookup/browse?id=lookup-basic")
            .placeholder("Type a name")
            .build();

    public static Lookup lookupPrefilled = Lookup.of("lookup-prefilled", "itemId")
            .label("Infrastructure item")
            .suggestUrl("/api/htmx/lookup/suggest?id=lookup-prefilled")
            .value("ITEM-3").description("Database Gamma")
            .build();
}
