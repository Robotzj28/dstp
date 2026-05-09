# Repository Guidelines

## Project Structure & Module Organization
- Root `pom.xml` aggregates modules; build everything from here.
- `ruoyi-admin` hosts the Spring Boot entry point and web adapters; resources live under `ruoyi-admin/src/main/resources`.
- Domain and shared logic reside in `ruoyi-framework`, `ruoyi-system`, `ruoyi-quartz`, `ruoyi-common`, and `ruoyi-generator`; place new business code beside similar packages.
- `ruoyi-dev` contains sandbox examples and the current test suite; `sql/` stores schema and seed scripts; `doc/` captures product and process references.

## Build, Test, and Development Commands
- `mvn -pl ruoyi-admin -am spring-boot:run` boots the backend with hot reload against local configs.
- `mvn clean package` compiles all modules and repackages `ruoyi-admin/target/ruoyi-admin.jar` for deployment.
- `./ry.sh start|stop|restart|status` (or `ry.bat` on Windows) manages the packaged jar in production-like environments.

## Coding Style & Naming Conventions
- Target Java 17 with 4-space indentation and UNIX line endings; keep imports ordered by IDE optimise-on-save.
- Class names use UpperCamelCase (`UserPostController`), interfaces prefixed with `I`, and implementations suffixed with `Impl`.
- Expose REST endpoints under `ruoyi-admin/src/main/java/com/ruoyi/web/...`; align MyBatis mapper XML with package names under `ruoyi-admin/src/main/resources/mybatis`.
- Centralise configuration in `application.yml` plus profile-specific `application-druid.yml`; externalise secrets via environment variables.

## Testing Guidelines
- Tests live in `src/test/java`; mirror production package paths (`com.ruoyi.*`) for discovery.
- Use JUnit 4 with `SpringRunner` or `@SpringBootTest` for integration coverage, and Mockito for unit seams.
- Execute `mvn -pl ruoyi-dev test` for fast feedback, or `mvn test` before pushing cross-module changes; include failing command output in reviews when fixes land.
- When adding SQL-dependent logic, update relevant fixtures in `sql/` and document required data resets.

## Commit & Pull Request Guidelines
- Match existing history: single-sentence Mandarin summaries without trailing punctuation (e.g., `修复菜单授权缓存`); squash WIP commits locally.
- Reference tracking IDs in the body (`关联: #123`) and list impacted modules or services.
- PR descriptions must outline purpose, validation steps (commands, screenshots), config or schema changes, and backward-compatibility notes; request review from module owners before merging.

## Configuration & Environment Tips
- Configure datasource credentials and Redis endpoints through environment overrides rather than editing committed YAML.
- Rebuild code generators after metadata changes with `mvn -pl ruoyi-generator exec:java` to keep templates in sync.
- Keep deployment scripts in `bin/` aligned with `ry.sh` JVM options; document any custom flags in the PR introducing them.
