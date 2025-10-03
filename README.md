Microservices-demo (minimal local version)
=========================================

Structure:
- service-discovery          - Eureka server
- config-server              - Spring Cloud Config (native, serves files from config-repo)
- api-gateway                - Spring Cloud Gateway
- user-service               - Minimal REST service (in-memory)
- product-service            - Minimal REST service (in-memory)
- order-service              - Minimal REST service (in-memory)
- config-repo                - configuration files used by config-server
- pom.xml                    - parent multi-module pom

Run locally (without Docker)
1. Install Java 21 and Maven.
2. (Optional) Create local MySQL if you want DB support:
   - CREATE DATABASE microservices;
   - CREATE USER 'demo'@'localhost' IDENTIFIED BY 'demo';
   - GRANT ALL PRIVILEGES ON microservices.* TO 'demo'@'localhost';
3. Build:
   mvn clean install -DskipTests
4. Run modules (in this order):
   - mvn -pl service-discovery spring-boot:run
   - mvn -pl config-server spring-boot:run
   - mvn -pl api-gateway spring-boot:run
   - mvn -pl user-service spring-boot:run
   - mvn -pl product-service spring-boot:run
   - mvn -pl order-service spring-boot:run

Checks:
- Eureka UI: http://localhost:8761
- Config Server: http://localhost:8888/user-service/default
- Gateway: http://localhost:8080/users -> routes to user-service
- User API: http://localhost:8081/users

Notes:
- Services are minimal and use in-memory sample endpoints so you can test routing without DB.
- Config-server is set to 'native' mode and reads files from config-repo folder.
