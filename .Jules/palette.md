## 2026-06-11 - [Character Encoding and Localization]
**Learning:** For web applications using non-ASCII characters (like Ukrainian), setting `response.setContentType("text/html;charset=UTF-8")` is critical. Without it, the browser might default to ISO-8859-1, leading to broken characters. Additionally, always set `lang="uk"` in the `<html>` tag to assist screen readers and search engines in identifying the content's language.
**Action:** Always verify character encoding when working on localized UIs and ensure the `lang` attribute matches the primary content language.
