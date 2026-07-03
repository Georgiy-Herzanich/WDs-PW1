## 2026-07-03 - [Semantic Tables and Encoding in Servlets]
**Learning:** Raw Servlets often omit basic accessibility and encoding headers, leading to broken character rendering (especially for non-ASCII like Ukrainian) and poor screen reader support. Using a semantic `<table>` with `<thead>` and `<caption>` significantly improves data clarity.
**Action:** Always set `response.setContentType("text/html;charset=UTF-8");` and wrap Servlet output in a full HTML5 document structure with appropriate `lang` attributes and semantic elements.
