# 📄 NexusDocs — Antigravity Execution Plan (Production-Grade)

---

# 1. Objective

This document provides a **step-by-step execution plan** to build NexusDocs using Antigravity (Claude Opus), including:

* Phases and implementation steps
* Component architecture
* Data models per service
* API contracts
* Execution constraints

This is **deterministic and implementation-ready**.

---

# 2. System Overview

## Core Components

* Frontend (React)
* API Gateway
* Auth Service (OAuth2, OIDC, SAML)
* User & Group Service
* Permission (ACL) System
* Document Service (Notebook model)
* Task Service
* Chat Service
* Notification Service
* Infra (Postgres, Redis, Kafka)

---

# 3. Repository Structure

```
nexusdocs/
  ├── frontend/
  ├── api-gateway/
  ├── auth-service/
  ├── user-service/
  ├── document-service/
  ├── task-service/
  ├── chat-service/
  ├── notification-service/
  ├── common-lib/
  ├── infra/
```

---

# 4. Common Library (Shared Contracts)

## Data Models

```
BaseResponse<T>
ErrorResponse
JWTClaims(userId, tenantId, roles)
```

## Enums

```
TaskStatus = { NEW, IN_PROGRESS, READY_FOR_REVIEW, IN_REVIEW, FINISHED }

Visibility = { PUBLIC, PRIVATE }

PermissionType = { VIEW, EDIT, OWNER }

ResourceType = { NOTEBOOK, SECTION, DOCUMENT }
```

---

# 5. Phase 1 — Auth & Federation

## Components

### Auth Service

### Responsibilities:

* JWT issuance
* OAuth2 login
* SAML SP
* OIDC Provider

---

## Data Models

```
UserAuth(id, userId, provider, providerUserId)
RefreshToken(id, userId, token, expiry)
```

---

## APIs

```
POST /auth/login
POST /auth/token/refresh
GET /auth/oauth/callback
POST /auth/saml/acs
GET /auth/.well-known/openid-configuration
```

---

## Architecture

* Spring Security
* Stateless JWT
* Token validation at gateway

---

# 6. Phase 2 — User, Group & Permissions

## Components

### User Service

### Data Models

```
User(id, email, name, status, tenantId)

Group(id, tenantId, name)

GroupMembership(userId, groupId)
```

---

### Permission (ACL)

```
ACL(
  id,
  resourceType,
  resourceId,
  subjectType (USER | GROUP),
  subjectId,
  permission
)
```

---

## Permission Engine

### Logic

```
1. Check visibility
2. Fetch direct user permissions
3. Fetch group permissions
4. Merge + evaluate highest privilege
5. Apply inheritance
```

---

## APIs

```
POST /users
POST /groups
POST /groups/{id}/members

POST /permissions/grant
POST /permissions/revoke
GET /permissions/{resource}
```

---

## Architecture

* Redis cache for ACL
* DB indexed on resourceId + tenantId

---

# 7. Phase 3 — Document Service (Notebook Model)

## Component

### Document Service

---

## Data Models

```
Notebook(id, tenantId, name, visibility)

Section(id, notebookId, name, visibility)

Document(id, sectionId, content, version, visibility)
```

---

## Hierarchy

```
Notebook → Section → Document
```

---

## APIs

```
POST /notebooks
GET /notebooks

POST /sections
GET /sections

POST /documents
GET /documents/{id}
PATCH /documents/{id}
```

---

## Architecture

* Enforce permissions via PermissionService
* Store content as text (V1)
* Versioning via version field

---

## Real-Time Component

* WebSocket channel per document
* Broadcast updates

---

# 8. Phase 4 — Task Service

## Component

### Task Service

---

## Data Model

```
Task(
  id,
  tenantId,
  title,
  description,
  status,
  linkedEntityType,
  linkedEntityId,
  createdBy
)
```

---

## Features

* Inline task creation from document/section/notebook
* Task lifecycle tracking

---

## APIs

```
POST /tasks
GET /tasks
GET /tasks/{id}
PATCH /tasks/{id}
```

---

## Architecture

* Validate permission on linked entity
* Emit events to Kafka

---

# 9. Phase 5 — Chat Service

## Component

### Chat Service

---

## Data Models

```
Chat(id, type) // DIRECT or GROUP

ChatMember(chatId, userId)

Message(id, chatId, senderId, content, timestamp)
```

---

## APIs

```
POST /chats
POST /messages
GET /chats
```

---

## Architecture

* WebSocket-based messaging
* Message persistence in DB

---

# 10. Phase 6 — Frontend (React)

## Stack

* React + TypeScript
* Vite
* TailwindCSS
* Zustand
* React Router

---

## Component Architecture

```
src/
  ├── pages/
  │     ├── DocsPage
  │     ├── TasksPage
  │     ├── ChatPage
  ├── components/
  │     ├── NotebookTree
  │     ├── DocumentEditor
  │     ├── TaskBoard
  │     ├── ChatWindow
  ├── services/
  ├── store/
  ├── hooks/
  ├── layouts/
```

---

## UI Structure

### 3 Areas

* Documents
* Tasks
* Chat

---

## Key Features

### Document Area

* Notebook → Section → Document navigation
* Editor (textarea / rich editor)

---

### Task Area

* Kanban board (5 phases)

---

### Chat Area

* 1:1 chat
* Group chat

---

## API Integration

* Axios client
* JWT interceptor
* Refresh token handling

---

## Permission Handling

* Disable edit if no EDIT permission
* Hide content if no VIEW permission

---

# 11. Phase 7 — API Gateway

## Responsibilities

* Routing
* JWT validation
* Rate limiting

---

## Tech

* Spring Cloud Gateway

---

# 12. Phase 8 — Event System

## Kafka Topics

```
document.events
task.events
chat.events
```

---

## Example Event

```
{
  type: TASK_CREATED,
  entityId,
  linkedEntityId
}
```

---

# 13. Phase 9 — Observability

## Metrics

* Latency
* Error rate

## Tools

* Micrometer
* Prometheus

---

## Logging

* Structured JSON logs
* Trace IDs

---

## Resilience

* Retry
* Circuit breaker

---

# 14. Phase 10 — Deployment

## Docker

* Dockerfile per service

---

## Kubernetes

* Deployments
* Services
* ConfigMaps
* Secrets

---

# 15. Execution Rules for Antigravity

## Strict Instructions

* Always request **one service at a time**
* Always define:

  * Entities
  * APIs
  * Expected behavior

---

## Prompt Pattern

```
Build [service-name] with:

- Entities
- Repositories
- Services
- Controllers

Return:
- Full code
- No explanation
```

---

## Validation Loop

After each step:

1. Build
2. Run locally
3. Fix errors
4. Proceed

---

# 16. Recommended Execution Order

1. Auth Service
2. User + Group
3. ACL System
4. Document Service
5. Frontend (start early)
6. Task Service
7. Chat Service
8. Gateway
9. Kafka
10. Observability

---

# 17. Future Enhancements

* Spreadsheet support
* Presentation editor
* CRDT-based collaboration
* AI-assisted task creation
* Mobile applications (React Native / Flutter)

---

# 🚀 END OF DOCUMENT

This execution plan is:

* Deterministic
* Production-oriented
* Optimized for Antigravity code generation
* Suitable for building a Google-level project
