## 2026-07-02 - Accessible Data Tables in Servlets
**Learning:** In legacy Servlet applications without external CSS, semantic HTML `<table>` elements with `<caption>`, `<thead>`, and `<th scope="col">` are essential for accessibility. Zebra-striping via internal CSS significantly improves readability for long data lists.
**Action:** Use a standardized template for Servlet tables that includes a `<caption>` immediately after the `<table>` tag, a `<thead>` section, and a simple internal `<style>` block for basic UX polish.
