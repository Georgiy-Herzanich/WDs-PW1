## 2024-06-24 - Semantic Product Tables in Servlets
**Learning:** For server-side generated HTML in Servlets, using semantic `<table>` elements with `<caption>` and `<thead>` (including `scope="col"`) provides immediate accessibility wins over simple lists. Additionally, ensuring consistent UTF-8 encoding in both the Servlet response and the HTML `<meta>` tag is critical for localized content.
**Action:** Always prefer structured tables for data lists and verify encoding settings when dealing with non-ASCII characters.
