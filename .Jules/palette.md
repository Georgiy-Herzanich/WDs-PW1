## 2026-05-28 - [Setting UTF-8 encoding in Servlets]
**Learning:** For Ukrainian text to render correctly in all environments, it's essential to set the character encoding to UTF-8 in the Servlet's response content type.
**Action:** Always use `response.setContentType("text/html;charset=UTF-8")` when outputting non-ASCII text from a Java Servlet.

## 2026-05-28 - [Avoiding accidental log commits]
**Learning:** Build and server log files (like `jetty.log`) can easily be accidentally included in a PR if they are generated in the project root.
**Action:** Regularly check for new untracked files and ensure build artifacts/logs are deleted or added to `.gitignore` before final submission.
