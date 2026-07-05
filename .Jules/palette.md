## 2026-07-05 - Semantic Tables and Document Structure in Servlets
**Learning:** Legacy Servlets often output partial HTML fragments (e.g., just `<ul>` without `<html>` or `<head>`). Providing a complete, valid HTML5 document structure with `lang` attributes, viewport meta tags, and semantic `<table>` elements with `<caption>` and `<thead>` significantly improves accessibility and professional appearance with minimal code.
**Action:** Always wrap Servlet HTML output in a full document structure and use semantic tables for structured data.
