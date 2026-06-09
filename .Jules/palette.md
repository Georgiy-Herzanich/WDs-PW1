# Palette's Journal - UX & Accessibility Learnings

## 2026-06-09 - Semantic Navigation and Document Structure in Java Servlets
**Learning:** In legacy or server-side rendered applications like Java Servlets, basic accessibility (lang attribute, doctype) and navigation (back links) are often overlooked. Providing a consistent "Back to Home" link prevents user trapping and improves the overall flow. Using semantic `<table>` instead of simple lists for structured data like product catalogs improves screen reader experience and visual clarity.
**Action:** Always wrap Servlet HTML output in a complete, valid HTML5 document structure with appropriate `lang` and `charset` attributes. Ensure every sub-page has clear navigation back to the main entry point.
