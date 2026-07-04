# Palette's Journal

## 2026-07-04 - Semantic Tables for Accessible Data
**Learning:** Using a semantic `<table>` with `<caption>`, `<thead>`, and `<th scope="col">` significantly improves screen reader navigation and data clarity compared to flat lists. Character encoding (`UTF-8`) is non-negotiable for localized content in Java Servlets to prevent mojibake.
**Action:** Always prefer `<table>` for structured data and explicitly set `response.setContentType("text/html;charset=UTF-8");` before getting the writer.
