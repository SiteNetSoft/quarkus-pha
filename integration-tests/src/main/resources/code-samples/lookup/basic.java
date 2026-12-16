Lookup lookup = Lookup.of("lookup-basic", "itemId")
        .label("Infrastructure item")
        .suggestUrl("/api/htmx/lookup/suggest?id=lookup-basic")
        .browseUrl("/api/htmx/lookup/browse?id=lookup-basic")
        .placeholder("Type a name")
        .build();
// {#include components/forms/lookup lookup=lookup /}
