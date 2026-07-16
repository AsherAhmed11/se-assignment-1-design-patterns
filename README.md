# Software Engineering (CS-3004) — Assignment 1: Design Patterns

This repository contains the complete implementation for Software Engineering Assignment 1, completed by Student Roll No. **23K-0511**. 

The assignment focuses on practical implementations of foundational object-oriented design patterns—primarily the **Adapter Pattern**, **Strategy Pattern**, and **Factory Method Pattern**—in the context of decoupling a client application from third-party payment integration SDKs.

---

## 🏗️ Architectural Overview & Design Patterns

The repository is structured into six independent Java projects (`base` and `exercise1` through `exercise5`). Each project contains a structured layout separating the client logic, core interface, integration adapters, and external SDKs:

```
[Client (PaymentClient)] ──> [Core Interface (PaymentService)]
                                      ▲
                                      │ (implements)
                         [Integration Layer (Adapter)]
                                      │ (delegates/adapts)
                                      ▼
                         [External Third-Party SDK]
```

### Key Design Patterns Implemented:
1. **Adapter Pattern (Class & Object Adaption):** Adapts disparate external service APIs (using cents, custom string statuses, different currencies, or simulation triggers) to conform to the standardized internal `PaymentService` interface.
2. **Strategy Pattern:** Decouples the client `PaymentClient` from concrete payment provider implementations, allowing the client's execution strategy to be injected at runtime and updated dynamically.
3. **Factory Method Pattern:** Centralizes instantiation logic in a creation class (`PaymentFactory`) to polymorphically instantiate the correct adapter based on identifier strings.
4. **Decorator/Wrapper Concept (Stream Interception):** Used in Exercise 3 to mute third-party console pollution and output standardized company logs.

---

## 📁 Repository Structure

Each module is structured as follows:
* `core/`: Contains the common interface (`PaymentService.java`) and factory logic where applicable.
* `external/`: Represents third-party/legacy SDK modules that cannot be directly modified.
* `integration/`: Houses the Adapter/Decorator classes bridging the interface and the external SDKs.
* `client/`: Houses the main customer-facing clients and application entry points.
* `bin/`: Holds compiled `.class` binaries.

```
.
├── base/                   # Base payment integration using LegacyPayService
├── exercise1/              # Dollar-to-cents unit conversion adapter
├── exercise2/              # Parameterized and currency-aware adapter
├── exercise3/              # System.out stream redirection/logging decorator adapter
├── exercise4/              # PaymentFactory and dynamic Strategy pattern execution
├── exercise5/              # Simulation-based Mock Payment adapter for testing
└── .gitignore              # Ignores compiler output (bin/, *.class) and IDE files (.idea/)
```

---

## 🔍 Detailed Exercise Breakdown

### 🔹 Base Project: Legacy Adapter
* **Pattern Applied:** Adapter Pattern
* **Objective:** Adapt `LegacyPayService` (which has a `makePayment(double valueInDollars)` method) to the unified `PaymentService` interface containing `pay(double amount)`.
* **Flow:** `Main` ➡️ `PaymentClient` ➡️ `LegacyPayIntegration` ➡️ `LegacyPayService`.

### 🔹 Exercise 1: Cents Adapter
* **Pattern Applied:** Adapter Pattern (Data Type/Unit Translation)
* **Objective:** Adapt `CentPayService` (which expects payments in integer **cents** via `processCents(long cents)`) to the unified dollar-based double `PaymentService`.
* **Implementation:** The adapter class `CentPayIntegration` automatically converts dollars to cents using `Math.round(amount * 100)` before delegating the call.

### 🔹 Exercise 2: Parameterized Currency Adapter
* **Pattern Applied:** Adapter Pattern (Stateful Adaptation)
* **Objective:** Adapt `GlobalPayService` (which requires passing a currency code alongside the amount) to the standard currency-agnostic `PaymentService`.
* **Implementation:** `GlobalPayIntegration` allows configuring a stateful `currency` code via constructor parameterization (defaulting to `"USD"`) and maps the result String (`"success"`) to the interface's boolean return type.

### 🔹 Exercise 3: Logging & Interception Adapter
* **Pattern Applied:** Adapter with Output Stream Interception (Decorator style)
* **Objective:** Adapt `LegacyPayService` but completely silence its noisy stdout prints, outputting a standardized enterprise log message instead: `[AlphaSoft Log] Payment successful -> TXN-OK :: Amount=<amount>`.
* **Implementation:** `StandardLogIntegration` temporarily overrides `System.out` with a silent `OutputStream` during the third-party invocation, restoring it afterward via a `try-finally` block to print the standardized log.

### 🔹 Exercise 4: Factory Method & Strategy Patterns
* **Patterns Applied:** Factory Method Pattern & Strategy Pattern
* **Objective:** 
  1. Centralize instantiation of different payment adapters using a Factory class.
  2. Allow `PaymentClient` to dynamically switch payment strategies at runtime.
* **Implementation:**
  * **Factory:** `PaymentFactory` utilizes a `switch` expression to return a `PaymentService` adapter instance based on a string parameter (`"legacy"`, `"global"`).
  * **Strategy:** `PaymentClient` features a setter method `setService(PaymentService service)` allowing client code to switch from Legacy to Global payment strategies seamlessly without reconstruction.

### 🔹 Exercise 5: Mock Payment Adapter
* **Pattern Applied:** Adapter Pattern / Test Double
* **Objective:** Integrate `MockPayService` for offline developer testing/sandbox simulations.
* **Implementation:** `MockPayIntegration` adapts `MockPayService.simulate(double amount)` to the standard interface, facilitating testing of the checkout workflow without routing requests to real payment processors.

---

## 🚀 How to Compile and Run

Each exercise can be compiled and executed directly from the terminal. Commands should be run from the root of the workspace.

### 🔨 Compilation Commands

Run the following commands to compile each module into its respective `bin/` directory:

```bash
# Compile Base
javac -d base/bin base/core/*.java base/external/*.java base/integration/*.java base/client/*.java

# Compile Exercise 1
javac -d exercise1/bin exercise1/core/*.java exercise1/external/*.java exercise1/integration/*.java exercise1/client/*.java

# Compile Exercise 2
javac -d exercise2/bin exercise2/core/*.java exercise2/external/*.java exercise2/integration/*.java exercise2/client/*.java

# Compile Exercise 3
javac -d exercise3/bin exercise3/core/*.java exercise3/external/*.java exercise3/integration/*.java exercise3/client/*.java

# Compile Exercise 4
javac -d exercise4/bin exercise4/core/*.java exercise4/external/*.java exercise4/integration/*.java exercise4/client/*.java

# Compile Exercise 5
javac -d exercise5/bin exercise5/core/*.java exercise5/external/*.java exercise5/integration/*.java exercise5/client/*.java
```

### 🏃 Execution Commands & Expected Outputs

Run the compiled programs with the following commands:

#### 1. Base Project
```bash
java -cp base/bin client.Main
```
*Expected Output:*
```text
Client initiating payment...
[LegacyPayService] Processing payment of $250.0
Payment completed successfully.
```

#### 2. Exercise 1
```bash
java -cp exercise1/bin client.Main
```
*Expected Output:*
```text
Client initiating payment...
[CentPayService] Processing payment of 9999 cents
Payment completed successfully.
```

#### 3. Exercise 2
```bash
java -cp exercise2/bin client.Main
```
*Expected Output:*
```text
Client initiating payment...
[GlobalPayService] Processing 150.75 USD
Payment completed successfully.
```

#### 4. Exercise 3
```bash
java -cp exercise3/bin client.Main
```
*Expected Output:*
```text
Client initiating payment...
[AlphaSoft Log] Payment successful -> TXN-OK :: Amount=300.0
Payment completed successfully.
```

#### 5. Exercise 4
```bash
java -cp exercise4/bin client.Main
```
*Expected Output:*
```text
Client initiating payment...
[LegacyPayService] Processing payment of $120.0
Payment completed successfully.
[System] Payment provider switched.
Client initiating payment...
[GlobalPayService] Processing 120.0 EUR
Payment completed successfully.
```

#### 6. Exercise 5
```bash
java -cp exercise5/bin client.Main
```
*Expected Output:*
```text
Client initiating payment...
[MockPayService] Simulating payment of $500.0
[Test Mode] No real transaction executed.
Payment completed successfully.
```

---

## 🛠️ Verification & Compilation Checks
All code has been verified and compiled successfully. The compilation issues (such as the missing opening brace on the `pay` method in Exercise 3) have been fixed to ensure clean building out-of-the-box.
