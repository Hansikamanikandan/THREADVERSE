# ⚙️ THREADVERSE — Inside the World of Concurrent Java

![Animated Control Room Banner](https://capsule-render.vercel.app/api?type=waving&color=0:050816,40:123B63,75:00B8D9,100:7B61FF&height=220&section=header&text=THREADVERSE&fontSize=58&fontColor=FFFFFF&fontAlignY=38&desc=Threads%20%E2%80%A2%20Synchronization%20%E2%80%A2%20Scheduling&descSize=16&descAlignY=60&animation=twinkling)

<p align="center">

![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Concurrency](https://img.shields.io/badge/Concept-Concurrency-00B8D9?style=for-the-badge)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-7B61FF?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Experimenting-00C853?style=for-the-badge)

</p>

> **What happens when multiple tasks compete for execution?**  
> THREADVERSE explores the mechanics of concurrent programming through five practical Java experiments.

---

## 🖥️ SYSTEM OVERVIEW

Imagine a miniature operating system laboratory. Threads execute independently, shared resources need protection, and processes wait for their turn.

This repository explores these concepts through working Java programs.

```text
       ┌──────────────────────────────────┐
       │          THREADVERSE              │
       │       JAVA CONCURRENCY LAB        │
       └────────────────┬─────────────────┘
                        │
       ┌────────────────┼────────────────┐
       │                │                │
   MULTITHREADING   SYNCHRONIZATION   SIMULATION
       │                │                │
   Prime +          Producer +        Digital Clock
   Factorial        Consumer           Traffic Signal
                                     
                        │
                  CPU SCHEDULING
                        │
                      FCFS
```

## 🧪 FIVE EXPERIMENTS

### 01 — Dual Thread Execution

**Prime Number Checker + Factorial Calculator**

Two independent threads perform different mathematical operations.

- One thread checks whether a number is prime.
- Another thread calculates its factorial.
- Both threads are started using `start()`.

**Concepts:** `Thread`, `start()`, `run()`, concurrent execution.

### 02 — Producer–Consumer System

**A Shared Resource Synchronization Experiment**

A producer generates data while a consumer retrieves it from a shared one-slot buffer.

- Synchronized methods protect shared data.
- `wait()` pauses a thread when the buffer cannot be used.
- `notifyAll()` wakes waiting threads.

**Concepts:** Synchronization, inter-thread communication, race-condition prevention.

### 03 — Digital Clock

**A Live Clock Using Java Swing**

A graphical clock displays the current time and refreshes every second.

- JFrame creates the window.
- JLabel displays the time.
- Swing Timer updates the display.

**Concepts:** GUI development, event handling, timer-based updates.

### 04 — Traffic Signal Simulation

**Red → Yellow → Green**

A graphical traffic signal changes its state automatically.

| Signal | Meaning |
|---|---|
| 🔴 Red | STOP |
| 🟡 Yellow | WAIT |
| 🟢 Green | GO |

**Concepts:** Java Swing, timer events, state transitions.

### 05 — CPU Scheduling

**First Come, First Served (FCFS)**

A simple CPU scheduling simulation that processes jobs in arrival order.

- Accepts process burst times.
- Calculates waiting time.
- Calculates turnaround time.
- Displays average waiting and turnaround times.

**Concepts:** CPU scheduling, process execution order, scheduling calculations.

---

## 🧵 HOW THE EXPERIMENTS WORK

### 1. Multithreading Architecture

```mermaid
flowchart TD
    A([Main Thread]) --> B[Create Prime Thread]
    A --> C[Create Factorial Thread]
    B --> D[Check Prime Number]
    C --> E[Calculate Factorial]
    D --> F[Thread Completes]
    E --> G[Thread Completes]
    F --> H([Both Tasks Executed])
    G --> H
```

### 2. Producer–Consumer Synchronization

```mermaid
flowchart TD
    A([Producer]) --> B{Buffer Empty?}
    B -->|Yes| C[Produce Item]
    B -->|No| D[Wait]
    C --> E[Notify Consumer]
    E --> F([Consumer])
    F --> G{Buffer Full?}
    G -->|Yes| H[Consume Item]
    G -->|No| I[Wait]
    H --> J[Notify Producer]
    J --> B
```

### 3. Traffic Signal State Machine

```mermaid
stateDiagram-v2
    [*] --> RED
    RED --> YELLOW
    YELLOW --> GREEN
    GREEN --> RED
```

### 4. FCFS CPU Scheduling

```mermaid
flowchart TD
    A([Start]) --> B[Read Number of Processes]
    B --> C[Read Burst Times]
    C --> D[Calculate Waiting Times]
    D --> E[Calculate Turnaround Times]
    E --> F[Calculate Average Times]
    F --> G[Display Scheduling Results]
    G --> H([End])
```

---

## 📁 PROJECT STRUCTURE

```text
THREADVERSE/
│
├── 01_Multithreading_Prime_Factorial/
│   └── PrimeFactorialThreads.java
│
├── 02_Producer_Consumer/
│   └── ProducerConsumer.java
│
├── 03_Digital_Clock/
│   └── DigitalClock.java
│
├── 04_Traffic_Signal/
│   └── TrafficSignal.java
│
├── 05_CPU_Scheduling/
│   └── FCFCScheduling.java
│
└── README.md
```

---

## ▶️ RUN THE EXPERIMENTS

Make sure Java JDK is installed.

**Step 1 — Clone the repository**

```bash
git clone https://github.com/Hansikamanikandan/THREADVERSE.git
```

**Step 2 — Enter a program folder**

For example:

```bash
cd THREADVERSE/01_Multithreading_Prime_Factorial
```

**Step 3 — Compile**

```bash
javac PrimeFactorialThreads.java
```

**Step 4 — Execute**

```bash
java PrimeFactorialThreads
```

Repeat the same process inside the respective folders using their Java filenames.

---

## 🧠 CONCEPTS EXPLORED

| Java Concept | Practical Application |
|---|---|
| Multithreading | Prime and factorial execution |
| Thread class | Creating independent threads |
| Synchronization | Shared buffer protection |
| `wait()` and `notifyAll()` | Producer–consumer communication |
| Java Swing | Digital clock and traffic signal |
| Swing Timer | Periodic GUI updates |
| FCFS | CPU scheduling |

---

## 🎯 LEARNING OBJECTIVES

- Understand how multiple threads execute.
- Explore communication between threads.
- Learn why shared resources need synchronization.
- Build simple graphical simulations using Swing.
- Understand the FCFS scheduling algorithm.
- Apply Java concepts through practical experiments.

---

## 👩‍💻 AUTHOR

**Hansika B. M**

Second-Year Computer Science and Engineering Student

[![GitHub](https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge&logo=github)](https://github.com/Hansikamanikandan)

---

<p align="center">

**FIVE EXPERIMENTS. ONE CONCURRENT WORLD.**

![Footer](https://capsule-render.vercel.app/api?type=waving&color=0:7B61FF,45:00B8D9,100:050816&height=120&section=footer&animation=twinkling)

</p>
