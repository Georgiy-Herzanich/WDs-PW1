## 2026-07-07 - Accessible Data Presentation in Servlets
**Learning:** Legacy Servlets often use simple `<ul>` lists for tabular data, which lacks structural context for screen readers. Using semantic `<table>` with `<caption>` and `<thead>` (with `scope="col"`) significantly improves accessibility and provides a more professional look through simple zebra-striping CSS.
**Action:** Always prefer semantic tables over lists for presenting multiple attributes of an entity (like ID, Name, Price).

## 2026-07-07 - Repository Hygiene and Build Tools
**Learning:** Running local build tools like `mvnw` may require changing file permissions or generate large log files (like `jetty.log`). These changes are considered "noise" or "pollution" in a PR focused on UX and can lead to rejection.
**Action:** Always ensure temporary logs are deleted and file metadata changes (like the executable bit) are restored before final submission.
