# JVM Basics

## JDK, JRE, JVM

The JVM (Java Virtual Machine) is the program that actually runs Java code — it reads
compiled `.class` files and executes their bytecode on the underlying OS and CPU. The
JRE (Java Runtime Environment) is the JVM plus the standard library classes a program
needs at runtime (`String`, `ArrayList`, etc). The JDK (Java Development Kit) is the
JRE plus the tools to develop Java — `javac`, `javadoc`, and so on. They nest: JDK ⊃
JRE ⊃ JVM. Running a compiled program only needs a JRE; writing and compiling one, as
in this project, needs the JDK.

## Bytecode

`javac Main.java` doesn't produce machine code for your specific CPU — it produces
bytecode, a platform-independent instruction format, saved into `Main.class`. When you
run `java Main`, the JVM loads that file and executes the bytecode, either by
interpreting it or compiling hot paths to native code on the fly (JIT). The `.class`
file is the product of compilation and the only thing the JVM ever runs — never raw
source.

## "Write once, run anywhere"

A compiled `.class` file runs unmodified on any machine with a JVM for its platform,
with no recompiling. `javac` targets the JVM, not a specific OS or CPU — each
platform's JVM handles that difference underneath. Contrast with C, where the compiler
targets the machine directly: a binary built on Linux won't run on Windows without
recompiling from source. Java moves that translation step into the JVM, so the
compiled code doesn't have to change per platform.