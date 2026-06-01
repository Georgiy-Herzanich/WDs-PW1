## 2026-06-01 - Standardizing Servlet HTML Output
**Learning:** Legacy Java Servlets often lack basic HTML structure (DOCTYPE, lang, charset) when outputting directly via PrintWriter, leading to accessibility and encoding issues.
**Action:** Always wrap Servlet HTML output in a valid document structure, set UTF-8 encoding explicitly, and provide navigation links back to a home page to improve UX and accessibility.
