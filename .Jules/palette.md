## 2024-06-03 - [Semantic HTML & Navigation in Java Servlets]
**Learning:** In legacy Java web applications where Servlets generate HTML directly, it is crucial to manually include the `<!DOCTYPE html>` and `lang` attribute to ensure accessibility. Additionally, providing a consistent "Back to Home" link prevents user trapping in deep-linked Servlet views.
**Action:** Always wrap Servlet HTML output in a complete, valid document structure and ensure character encoding is explicitly set to UTF-8 before writing the response.
