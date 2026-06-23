## 2026-06-23 - Accessible Data Tables in Servlets
**Learning:** In a Java Servlet environment without a CSS framework, using a semantic `<table>` with a `<caption>`, `<thead>`, and `<th> scope="col"` significantly improves screen reader navigation. Minimal embedded CSS for zebra-striping (`tr:nth-child(even)`) enhances readability for sighted users without requiring external dependencies.
**Action:** Use the `<caption>` tag for table titles and `scope="col"` for headers in all future data-heavy Servlet views to maintain high accessibility standards.
