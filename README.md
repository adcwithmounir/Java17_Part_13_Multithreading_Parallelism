<div align="center">

# ☕ Java SE 17 — Part 13: Multithreading & Parallelism

### Master threads, ExecutorService, synchronized, locks, concurrent collections & parallel streams and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 13 — Multithreading & Parallelism** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (catalog, player, ratings, recommendations…), so every thread has a real job: a movie loads in the background, the home page is prepared by a team of workers, and thousands of views are counted without losing one.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 12** — comfortable with lambdas, collections and streams | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — `ExecutorService`, `synchronized` and the concurrent collections are specific to Java |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — `run` vs `start`, `submit` vs `execute`, locks and the order in parallel streams are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_13_1_Multithreading_Parallelism` | **Doing several things at once** | `Thread`, `Runnable`, `start` vs `run`, daemon threads, thread states, `sleep` and `interrupt` | ✅ |
| 2 | `Part_13_2_Multithreading_Parallelism` | **Let Java manage your threads** | `ExecutorService`, `submit` and `execute`, `Callable`, `Future`, scheduled tasks, thread pools | ✅ |
| 3 | `Part_13_3_Multithreading_Parallelism` | **When threads share the same data** | Race conditions, atomic classes, `synchronized`, `ReentrantLock`, `CyclicBarrier` | ✅ |
| 4 | `Part_13_4_Multithreading_Parallelism` | **Collections built for many threads** | `ConcurrentHashMap`, the SkipList collections, `CopyOnWriteArrayList`, `LinkedBlockingQueue` | ✅ |
| 5 | `Part_13_5_Multithreading_Parallelism` | **When threads get stuck** | Deadlock, starvation, livelock, race conditions, and always taking locks in the same order | ✅ |
| 6 | `Part_13_6_Multithreading_Parallelism` | **Speeding up streams with many cores** | `parallelStream`, `forEachOrdered`, the rules of `reduce`, concurrent collectors | ✅ |
| 7 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Managing concurrent code execution**
  - Create worker threads using `Runnable` and `Callable`, manage the thread lifecycle, including automations provided by different `Executor` services and the concurrent API
  - Develop thread-safe code, using different locking mechanisms and the concurrent API
  - Process Java collections concurrently, including the use of parallel streams
- **Working with streams and lambda expressions**
  - Perform decomposition, concatenation and reduction, and grouping and partitioning on sequential and parallel streams

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java**: syntax (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)), lambdas (covered in [Part 8](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming)), collections (covered in [Part 9](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety)) and streams (covered in [Part 10](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism.git
cd Java17_Part_13_Multithreading_Parallelism

# 2. Open the folder of the video you are watching
cd Part_13_1_Multithreading_Parallelism
```

Each folder is independent. Compile and run the class with the `main` method (its name is shown in the video), for example in `Part_13_1_Multithreading_Parallelism`:

```bash
javac MovieNight.java
java MovieNight
```

> With several threads, the order of the lines can change from one run to the next. That is normal, and it is one of the lessons of this part.

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 13 playlist | [Java SE 17 (Part 13) Multithreading & Parallelism](https://www.youtube.com/playlist?list=PLFrMa1d6GdjI) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) |

---

## 🧭 Course roadmap

This repository is **Part 13** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | ✅ |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
