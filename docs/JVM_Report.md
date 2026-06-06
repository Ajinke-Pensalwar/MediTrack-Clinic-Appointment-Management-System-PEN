# JVM Report

## Java Virtual Machine Overview

The JVM executes Java bytecode and provides the following subsystems:

- Class Loader: loads classes and interfaces into the runtime.
- Runtime Data Areas: manages memory for stack frames, heap objects, method area, and program counter.
- Execution Engine: interprets bytecode and triggers the Just-In-Time compiler.
- Garbage Collector: reclaims unused heap objects.

## Runtime Data Areas

- Heap: stores all object instances, including patients, doctors, and appointments.
- Stack: holds local variables and method frames for running methods.
- Method Area: stores class metadata, constant pool, and static variables.
- PC Register: tracks the current instruction for each thread.

## JIT Compiler vs Interpreter

- Interpreter executes bytecode directly.
- JIT Compiler converts frequently used bytecode to native machine code for better performance.

## Write Once, Run Anywhere

Java bytecode can run on any platform with a compatible JVM. MediTrack compiled once and can execute on Windows, macOS, or Linux without recompilation.
