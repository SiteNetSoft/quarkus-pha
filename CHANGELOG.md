# Changelog

All notable changes to this project are documented in this file.
Format: [Keep a Changelog](https://keepachangelog.com/en/1.1.0/);
versioning: [SemVer](https://semver.org/).

## [Unreleased]

### Added
- `forms/lookup.html` with the `Lookup` and `LookupOption` models and `lookup.js`: a reference picker
  (WAI-ARIA combobox over server suggestions, a Browse modal, a plain link without JavaScript),
  with a showcase page and a Playwright spec. `lazy-modal` closes on a `close-modal` window event.
- `attrs` raw attribute passthrough on the form control models and templates (text input, text
  area, form select, check, radio, number input) and `css`/`attrs` on `Form.Group`.
- `DescriptionListGroup`: `id`, `css`, `termCss`, `descriptionCss` hooks and an HTML kind
  (`DescriptionListGroup.html(term, html)`); `TableRow.withClass`/`id`; `TableCell.html(html, text)`.
  These carry microformat classes, `<time datetime>` values and test hooks without new templates.
- Typed Java component models for all PatternFly component buckets (builder-style,
  `@TemplateData`, zero template shadowing) alongside the Qute include shells.
- GraalVM native-image support, validated against the full Playwright suite.
- Extension catalog metadata, contribution/security/changelog docs, C4 architecture
  diagrams in the README.
- CI that mirrors the local `e2e.sh` pipeline.

### Changed
- Quarkus 3.40.1 (LTS), PatternFly 6.7.0, Alpine.js 3.17.6, htmx 2.0.11, MapLibre GL 6.22.0
  (fixes GHSA-jrc7-96c5-q579), Monaco 0.58.0, Video.js 8.24.1, D3 7.9.2, Cytoscape 3.35.1,
  Font Awesome 7.3.1, Playwright 1.62.0. Stale Jackson and jsoup forces removed (the BOM's
  versions carry the fixes).
- Demo sample media no longer ships inside the extension JAR (moved to the
  integration-tests demo app).
