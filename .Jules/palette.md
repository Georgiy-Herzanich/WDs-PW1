## 2026-05-25 - [Structured Data vs Lists]
**Learning:** For product-related data, using a `<table>` instead of a `<ul>` significantly improves screen reader navigation and visual scannability. It allows users to associate titles with costs more efficiently.
**Action:** Always favor structured tables for listing items with multiple attributes (like name and price) to enhance both UX and accessibility.

## 2026-05-25 - [Navigation Continuity]
**Learning:** In multi-page servlet applications, users often feel "stuck" on subpages if there's no clear way to return to the entry point.
**Action:** Ensure every dynamically generated page includes a "Back to Home" link with an appropriate ARIA label.
