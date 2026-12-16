Lookup lookup = Lookup.of("lookup-prefilled", "itemId")
        .label("Infrastructure item")
        .suggestUrl("/api/htmx/lookup/suggest?id=lookup-prefilled")
        .value("ITEM-3").description("Database Gamma")
        .build();
// {#include components/forms/lookup lookup=lookup /}
