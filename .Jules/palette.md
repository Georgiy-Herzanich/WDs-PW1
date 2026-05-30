# Palette's Journal - UX & Accessibility Learnings

## 2026-05-30 - Improving Navigation and Accessibility in Servlet-based Marketplace
**Learning:** Legacy-style Servlet applications often lack proper HTML5 document structure, accessibility attributes (like `lang`), and consistent navigation back to the home page, which can trap users and confuse screen readers. Cyrillic text also requires explicit UTF-8 encoding in the response header to render correctly.
**Action:** Always wrap Servlet output in a full HTML5 structure with `lang="uk"`, include a "Back to Home" link, and set `response.setContentType("text/html;charset=UTF-8")` before obtaining the `PrintWriter`.
