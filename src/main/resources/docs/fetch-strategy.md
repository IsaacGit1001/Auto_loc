
# JPA Fetch Strategy and Cascade Configuration

## 1. Introduction

This document explains the fetch strategies and cascade configurations used for the JPA relationships in the AutoLoc application.

LAZY loading is used where possible to avoid loading unnecessary related entities and improve application performance.

## 2. Relationship Configuration

| Association | Fetch Strategy | Cascade | Justification |
|---|---|---|---|
| Contract → Payment | LAZY | ALL + orphanRemoval | Payments depend on their contract and are removed with it. |
| Agency → Vehicle | LAZY | None | Vehicles have an independent lifecycle and survive agency deletion. |
| Agency → Employee | LAZY | None | Employees have an independent lifecycle. |
| Vehicle ↔ Equipment | LAZY | None | Equipment can be shared by multiple vehicles. |
| Customer → Reservation | LAZY | PERSIST | Saving a customer can automatically persist new reservations. |
| Reservation → Vehicle | LAZY | None | Vehicles exist independently of reservations. |
| Reservation ↔ Contract | LAZY | ALL on Reservation | Contract lifecycle operations are propagated from Reservation. |
| Vehicle → Maintenance | LAZY | PERSIST | Saving a vehicle can automatically persist new maintenance records. |

## 3. Explanation of Fetch Strategies

### LAZY Loading

LAZY loading retrieves related entities only when they are accessed. This reduces unnecessary database queries and improves performance.

It is used for the associations in this project.

### EAGER Loading

EAGER loading retrieves related entities immediately when the parent entity is loaded. It can increase query cost when related data is not needed.

It is not selected for these associations.

## 4. Explanation of Cascade Types

- **PERSIST:** Automatically saves new related entities.
- **ALL:** Propagates all entity lifecycle operations.
- **orphanRemoval = true:** Deletes a payment when it is removed from its contract's payment collection.
- **No cascade:** Keeps the related entities' lifecycles independent.

## 5. Conclusion

The AutoLoc application uses LAZY loading to limit unnecessary data retrieval. Cascade operations are applied selectively according to the lifecycle dependency between entities. This helps maintain data integrity and application performance.
