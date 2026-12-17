# Banker's Algorithm

A Java console application that demonstrates the Banker's Algorithm for deadlock avoidance. It checks whether a resource allocation state is safe and evaluates resource requests before applying them.

## Features

- Start with the classic five-process, three-resource example or enter a system state manually.
- Display the Allocation, Maximum, and Need matrices, along with currently Available resources.
- Check for a safe sequence of processes.
- Request resources for a process. A request is granted only if it does not exceed that process's remaining need or the available resources, and the resulting state is safe.
- Keep the system unchanged when a request is invalid or would make the state unsafe.

The Need matrix is calculated as `Maximum - Allocation`. Processes and resource types are numbered from zero (for example, `P0` and `R0`).

## Requirements

- JDK with `javac` and `java` available on your `PATH`
- No external libraries or build tool required

## Build and run

From the repository root, in PowerShell:

```powershell
$javaFiles = Get-ChildItem -Path src, test -Recurse -Filter *.java | ForEach-Object FullName
javac -d bin $javaFiles
java -cp bin App
```

At startup, choose the saved example or enter the process count, resource type count, Allocation matrix, Maximum matrix, and Available vector. For the saved example, enter the Available vector when prompted; the classic example uses `3 3 2`.

The interactive menu lets you request resources, display the current state and safety result again, or exit.

## Run tests

Compile the application and test sources with the build command above, then run:

```powershell
java -cp bin BankersAlgorithmTest
```

The test program checks safe and unsafe states, accepted and denied requests, invalid requests, and whether accepted or denied requests update the system correctly. It prints `All Banker's Algorithm tests passed.` when all checks pass.

## Project layout

```text
src/
  App.java                         Console application entry point and menu
  algorithm/BankersAlgorithm.java  Safety checks and resource request handling
  input/InputHandler.java          Interactive input and validation
  model/                           System state and result models
  output/OutputHandler.java        State, safety, and request display
test/
  BankersAlgorithmTest.java        Standalone test program
```
