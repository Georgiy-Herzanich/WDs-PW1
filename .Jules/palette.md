## 2026-06-28 - Accessible Data Tables in Servlets
**Learning:** Legacy Servlets often use simple `<ul>` lists for data that is inherently tabular. Converting these to semantic `<table>` elements with a `<caption>` and `<thead>` (using `th scope="col"`) significantly improves screen reader accessibility and visual clarity.
**Action:** When encountering data lists in Servlets, prioritize refactoring to semantic tables and ensure UTF-8 encoding is explicitly set in the response to support localization.
