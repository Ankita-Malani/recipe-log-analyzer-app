mvn spring-boot:run

# Final Notes
This approach is scalable because:

- each module has its own package
- Swagger groups APIs separately
- controllers remain isolated
- easy to add future modules

Future modules can be:

```text
com.cgi.app.user
com.cgi.app.payment
com.cgi.app.audit