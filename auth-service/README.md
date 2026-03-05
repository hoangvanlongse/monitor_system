### 1. application.yml
```yml
# application.yml
server:
  port: ${SERVER_PORT:8080}

spring:
  application:
    name: ${SERVER_NAME:auth-service}
  datasource:
    url: jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:order_db}
    username: ${DB_USERNAME:postgres}
    password: ${DB_PASSWORD:12345678}
    driver-class-name: org.postgresql.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
# environment
SERVER_PORT=9000
SERVER_PORT=server-name
DB_HOST=postgres-db
DB_NAME=auth_db
DB_USERNAME=admin
DB_PASSWORD=mysecretpass
AUTH_PASSWORD_PEPPER=change-me-in-real-env
LOG_LOCATION:logs/auth-service.log
```