# NexusDocs — Development Notes

---

## Phase 0 — Workspace Structure Setup

**Date:** 2026-04-13

### Actions Performed

- Reviewed `README.md` (design doc) and `ExecutionPlan.md` to identify the required repository structure
- Created the 10 top-level module directories as defined in Section 3 of ExecutionPlan.md:
  - `frontend/` — React frontend application
  - `api-gateway/` — API Gateway (routing, JWT validation, rate limiting)
  - `auth-service/` — Authentication & federation (OAuth2, OIDC, SAML)
  - `user-service/` — User & group management + ACL/permissions
  - `document-service/` — Document system (Notebook → Section → Document)
  - `task-service/` — Task management with entity linking
  - `chat-service/` — Real-time chat (1:1 + group)
  - `notification-service/` — Event-driven notifications
  - `common-lib/` — Shared contracts, DTOs, and enums
  - `infra/` — Infrastructure configs (Postgres, Redis, Kafka, Docker, K8s)
- Created the frontend internal structure under `frontend/src/` as defined in Section 10:
  - `pages/` — Page-level components (DocsPage, TasksPage, ChatPage)
  - `components/` — Reusable UI components (NotebookTree, DocumentEditor, TaskBoard, ChatWindow)
  - `services/` — API client services
  - `store/` — State management (Zustand)
  - `hooks/` — Custom React hooks
  - `layouts/` — Layout components
- Added `.gitkeep` files to all leaf directories to ensure they are tracked by version control

---

## Phase 1 — Common Library (`common-lib`)

**Date:** 2026-04-13

### Actions Performed

- Created `build.gradle` with:
  - `java-library` plugin (library, not a bootable app)
  - Spring Boot 3.3.0 BOM for dependency management
  - Java 21 toolchain
  - Dependencies: Spring Web, Validation, Jackson (with JSR-310), JJWT 0.12.6, Lombok
- Created `settings.gradle` with project name `common-lib`
- Created `gradle/wrapper/gradle-wrapper.properties` targeting Gradle 8.8

#### Enum Definitions (`com.nexusdocs.common.enums`)
- `TaskStatus` — NEW, IN_PROGRESS, READY_FOR_REVIEW, IN_REVIEW, FINISHED
- `Visibility` — PUBLIC, PRIVATE
- `PermissionType` — VIEW, EDIT, OWNER
- `ResourceType` — NOTEBOOK, SECTION, DOCUMENT

#### Data Models (`com.nexusdocs.common.model`)
- `BaseResponse<T>` — Generic API response wrapper with `success`, `message`, `data`, `timestamp` fields and static factory methods (`success()`, `error()`)
- `ErrorResponse` — Structured error response with `status`, `errorCode`, `message`, `fieldErrors`, `traceId`, `path`, `timestamp`
- `JWTClaims` — JWT token claims carrying `userId`, `tenantId`, `email`, `name`, `roles`

#### Exception Handling (`com.nexusdocs.common.exception`)
- `GlobalExceptionHandler` — `@RestControllerAdvice` handling validation errors, 404, 401, 403, and catch-all 500 with trace IDs
- `ResourceNotFoundException` — HTTP 404
- `UnauthorizedException` — HTTP 401
- `ForbiddenException` — HTTP 403

#### Entry Point
- `CommonLibMarker` — Marker class for `@ComponentScan` (not a `@SpringBootApplication` since this is a library)

### How Other Services Import This Module
Services add this to their `build.gradle`:
```groovy
dependencies {
    implementation project(':common-lib')
}
```
And optionally scan shared components:
```java
@ComponentScan(basePackageClasses = CommonLibMarker.class)
```

### Build & Verify
```bash
cd common-lib
gradle wrapper   # generates gradlew script
./gradlew build
```
