# NObf

> **Archived project** — An early Java bytecode obfuscator experiment built with OW2 ASM 7.1, originally created around May 2021. Kept here for archival and reference purposes; no longer maintained.

## Overview

NObf reads an input `.jar` file, loads all `.class` entries into ASM `ClassNode` trees, runs a configurable pipeline of bytecode transformers, and writes the result to `<input>-Obf.jar`.

## Transformers

Enabled by default in `NObf_Initializer`:

- **`BadAnnotationTransformer`** — injects malformed `@` visible and invisible annotations onto classes, methods, and fields to disrupt decompilers.
- **`AntiCrasherTransformer`** — adds junk resource entries with randomly generated Java-keyword names to the output JAR.
- **`WatermarkTransformer`** — injects a `public void Obf_by_naftus()` method into every class.
- **`InvalidClassTransformer`** — adds a synthetic class entry with an invalid name (`<?php><sdd>...`) to confuse decompilers/analyzers.
- **`Base64Transformer`** — Base64-encodes short string constants (`<= 10` chars) in `LdcInsnNode` instructions.

Additional/WIP transformers included in the source:

- **`BadStringCantTransformer`** — replaces `StringBuilder.toString()` calls with `String.valueOf(Object)`.
- **`ClassNameTransformer` / `MethodNameTransformer` / `FieldNameTransformer`** — experimental name-mangling transformers (preserving `main`, `onEnable`, `onDisable`, and `net.minecraft` classes).

## Usage

Build with Maven (Java 8):

```bash
mvn package
```

Run against a target JAR:

```bash
java -cp target/N-Obf-1.0-SNAPSHOT.jar xyz.naftus.obf.NObf_Initializer input.jar
```

Output is written alongside the input as `input-Obf.jar`.
