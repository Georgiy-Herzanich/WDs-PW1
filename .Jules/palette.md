## 2026-06-15 - [Accessible Data Tables in Servlets]
**Learning:** In legacy-style Java Servlet applications that generate HTML directly, transforming plain lists into semantic `<table>` elements with `<caption>`, `<thead>`, and `<th> scope="col"` dramatically improves the experience for screen reader users and makes tabular data much more digestible.
**Action:** Always prefer semantic `<table>` over `<ul>` for data with multiple attributes (like ID, Title, Price), and include a small `<style>` block for zebra-striping to aid visual scanning.
