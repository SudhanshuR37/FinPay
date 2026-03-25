# FinPay — Banking-Grade Payment Processing Platform

FinPay is a modular, scalable, and extensible **banking-grade payment processing system** built using **Java and Spring Boot**, implementing **SOLID principles and all major GoF design patterns**. The system simulates real-world fintech and banking architectures including fraud detection, transaction orchestration, bank adapters, and event-driven notifications.

This project is designed to demonstrate **low-level design expertise, clean architecture, and production-grade backend engineering**.

---

# Architecture Overview

FinPay follows a **layered modular architecture**:

```
Controller → Facade → Processor → Mediator → Services
```

Core modules:

* Payment Processing Engine
* Fraud Detection Pipeline
* Bank Integration Layer
* Transaction Ledger
* Notification System
* Account Hierarchy Engine
* Risk Rule Engine

---

# Key Features

### Payment Processing

* Multi-rail payments (UPI, NEFT, IMPS, Card)
* Template-based processing pipeline
* State-driven transaction lifecycle
* Retry and logging decorators
* Command-based async execution

### Fraud Detection Engine

* Strategy-based fraud rules
* Chain-of-responsibility validation pipeline
* Prototype-based rule cloning
* Proxy-based caching layer

### Bank Integration

* Adapter pattern for external banks
* Unified BankClient interface
* Pluggable bank routing

### Transaction Ledger

* Double-entry ledger creation
* Builder-based transaction creation
* Iterator-based statement traversal
* Visitor-based audit and fee computation

### Event Driven Notifications

* Observer pattern for SMS, Email, Audit
* Publish-subscribe payment events
* Decoupled notification system

### Account Hierarchy

* Composite pattern for corporate accounts
* Nested wallet structures
* Recursive balance computation

---

# Design Patterns Implemented

## Creational

* Singleton — PaymentConfig, CurrencyCache
* Factory — PaymentProcessorFactory
* Builder — Transaction & LedgerEntry
* Prototype — FraudRule cloning
* Abstract Factory — BankFactory

## Structural

* Adapter — Bank integrations
* Bridge — Payment type vs channel
* Composite — Corporate accounts
* Decorator — Logging & Retry
* Facade — PaymentFacade
* Flyweight — Currency cache
* Proxy — FraudServiceProxy

## Behavioral

* Strategy — Fraud algorithms
* Template Method — Payment pipeline
* Chain of Responsibility — Fraud pipeline
* Command — Payment queue
* Observer — Notification listeners
* State — Payment lifecycle
* Iterator — Transaction history
* Mediator — Service orchestration
* Visitor — Audit & fee calculation
* Memento — Payment rollback

---

# Payment Processing Flow

```
Controller
   ↓
PaymentFacade
   ↓
Factory → Processor
   ↓
Template Method
   ↓
Fraud Chain
   ↓
Bank Adapter
   ↓
Ledger Builder
   ↓
Observer Notifications
```

---

# Tech Stack

Backend

* Java 17
* Spring Boot
* Spring Data JPA
* Lombok

Architecture

* SOLID Principles
* Clean Architecture
* Domain Driven Modules

Infra Ready

* Docker (ready)
* PostgreSQL (ready)
* Redis (optional)
* Kafka (optional)

---

# Project Structure

```
payment
fraud
ledger
bank
account
notification
common
config
```

Each module encapsulates **its own domain + design patterns**.

---

# Example API

Create Payment

```
POST /payments
```

Request

```
{
  "fromAccount": "ACC123",
  "toAccount": "ACC456",
  "amount": 5000,
  "currency": "INR",
  "paymentType": "UPI"
}
```

---

# Example Processing

```
UPI Payment
→ Fraud Check
→ Bank Adapter
→ Ledger Entry
→ Notification Event
→ Success State
```

---

# LLD Concepts Demonstrated

* SOLID principles
* Low coupling / high cohesion
* Event-driven architecture
* Strategy based rule engine
* Pluggable payment rails
* Bank adapter abstraction
* Transaction state machine
* Retry & resiliency patterns

---

# Why This Project

This project demonstrates:

* Real fintech architecture
* Backend system design skills
* Strong LLD understanding
* Clean production-ready code
* Design pattern mastery

---

# Future Enhancements

* Idempotency keys
* Distributed transactions
* Kafka event streaming
* Redis caching layer
* Rate limiting
* Webhook system
* Reconciliation engine

---

# Author

Sudhanshu Randive
Backend & AI Engineer
Java | Spring Boot | System Design | Fintech Architecture
