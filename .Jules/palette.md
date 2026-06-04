## 2026-06-04 - Semantic structure and localization in Java Servlets
**Learning:** Even in legacy or simple Java Servlet applications that output HTML directly, applying modern semantic structure (table, header, main, nav) and explicit localization (lang="uk", UTF-8) significantly improves accessibility and user experience. Providing a "Back to Home" link is crucial for navigation flow when the app lacks a global layout.
**Action:** Always wrap Servlet HTML output in a full HTML5 document structure and include navigation links to prevent user trapping.
