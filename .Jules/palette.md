## 2026-06-13 - Semantic Tables for Data Lists
**Learning:** For structured data like product lists, semantic `<table>` elements with proper `<caption>`, `<thead>`, and `scope` attributes provide a significantly better experience for screen readers and visual users alike compared to simple `<ul>` lists.
**Action:** Always prefer `<table>` for structured, multi-column data, ensuring `scope="col"` is used on headers and a descriptive `<caption>` is provided.
