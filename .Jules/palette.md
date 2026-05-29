## 2025-05-29 - Multi-page accessibility and navigation patterns
**Learning:** In legacy Java Servlet applications, sub-pages often lack basic accessibility (DOCTYPE, lang attributes) and navigation (back links), leading to user frustration and screen reader confusion.
**Action:** Always wrap Servlet HTML output in a valid document structure with `lang` attribute and include a "Back to Home" link for better user flow.
