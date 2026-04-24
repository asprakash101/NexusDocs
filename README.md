# 📄 NexusDocs — Production-Grade Design & Execution Spec (Antigravity Ready)

---

# 1. Overview

## 1.1 Objective

Design and implement **NexusDocs**, a multi-tenant collaboration platform with:

* Notebook-based **text document system (V1)**
* Integrated tasks and chat
* Enterprise authentication + **SAML / OAuth2 / OIDC federation**
* Fine-grained **permission model (user + group based)**
* Mobile-ready API-first architecture

---

# 2. Core Product Model

## 2.1 UI Areas

1. Documents
2. Tasks
3. Chat

---

## 2.2 Notebook Hierarchy

```
Notebook → Section → Document
```

---

# 3. Permission & Access Control Model (CRITICAL)

## 3.1 Entities

```
User(id)
Group(id, tenantId, name)
GroupMembership(userId, groupId)
```

---

## 3.2 Resource Types

* Notebook
* Section
* Document

---

## 3.3 Visibility

Each resource has:

```
visibility = PUBLIC | PRIVATE
```

### Rules:

* **PUBLIC** → All users in tenant can view
* **PRIVATE** → Only explicitly granted users/groups

---

## 3.4 Permissions

Each resource supports:

```
VIEW
EDIT
OWNER
```

---

## 3.5 ACL Model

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

## 3.6 Inheritance Rules

* Notebook permissions propagate to sections & documents
* Section permissions override notebook
* Document permissions override section

---

## 3.7 Authorization Logic

Pseudo:

```
if resource.visibility == PUBLIC:
    allow VIEW

resolve permissions:
    direct user permissions
    + group permissions

check highest permission
```

---

## 3.8 Edit Rules

* EDIT required to modify
* OWNER required to change permissions

---

# 4. Services Architecture

## 4.1 Services

* Auth Service
* User/Group Service
* Document Service
* Task Service
* Chat Service
* Notification Service

---

# 5. Data Model

## 5.1 Document System

```
Notebook(id, tenantId, name, visibility)
Section(id, notebookId, name, visibility)
Document(id, sectionId, content, version, visibility)
```

---

## 5.2 Task System

```
Task(
  id,
  tenantId,
  title,
  status,
  linkedEntityType,
  linkedEntityId
)
```

### Status:

* NEW
* IN_PROGRESS
* READY_FOR_REVIEW
* IN_REVIEW
* FINISHED

---

## 5.3 Chat System

```
Chat(id, type)
ChatMember(chatId, userId)
Message(id, chatId, senderId, content)
```

---

# 6. Core Functional Flows

## 6.1 Create Task from Document

1. User clicks "Create Task"
2. Backend:

   * capture documentId
   * create task with link
3. Emit event → Kafka

---

## 6.2 Navigate Task → Document

* Task contains entity reference
* UI deep links to:

```
/docs/{docId}
```

---

## 6.3 Permission Check Flow

```
Request → API Gateway → Service
 → Permission Service
   → Fetch ACL
   → Resolve groups
   → Evaluate
 → Allow / Deny
```

---

# 7. Federation (Auth Service)

## Supports:

* OAuth2 login
* OIDC provider
* SAML SP
* SAML IdP

---

# 8. APIs (Execution Contracts)

## 8.1 Permission APIs

```
POST /permissions/grant
POST /permissions/revoke
GET /permissions/{resource}
```

---

## 8.2 Group APIs

```
POST /groups
POST /groups/{id}/members
GET /groups
```

---

## 8.3 Document APIs

```
POST /notebooks
POST /sections
POST /documents
```

---

## 8.4 Task APIs

```
POST /tasks
PATCH /tasks/{id}
GET /tasks
```

---

## 8.5 Chat APIs

```
POST /chats
POST /messages
```

---

# 9. Real-Time Events

## Topics (Kafka)

* document.events
* task.events
* chat.events

---

## Event Example

```
{
  type: "TASK_CREATED",
  entityId,
  linkedDocumentId
}
```

---

# 10. Execution Plan (Antigravity)

## Phase 1 — Foundation

* Setup repo structure
* Auth service (OAuth only)
* User + Group service
* PostgreSQL schema

---

## Phase 2 — Document System

* Notebook/Section/Document APIs
* Basic UI
* Permission model enforcement

---

## Phase 3 — Task System

* Task CRUD
* Linking to documents
* Status transitions

---

## Phase 4 — Chat System

* WebSocket infra
* 1:1 + group chat

---

## Phase 5 — Federation

* Add SAML SP
* Add OIDC provider

---

## Phase 6 — Hardening

* Observability
* Rate limiting
* Load testing

---

# 11. Engineering Requirements (STRICT)

## Code Quality

* Layered architecture
* DTO separation
* Unit + integration tests

## Security

* JWT validation at gateway
* Permission checks in service layer

## Performance

* Redis caching for ACL
* DB indexing (tenantId, resourceId)

---

# 12. Non-Functional Requirements

* P95 latency < 200ms
* Horizontal scalability
* Stateless services

---

# 13. Future Enhancements

* Spreadsheet + presentation support
* CRDT editing
* AI task generation

---

# 🚀 END — ANTIGRAVITY EXECUTION SPEC

This document is:

* Deterministic
* Implementation-ready
* Structured for autonomous agent execution
