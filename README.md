# Memento in Kotlin

**Pattern type:** Behavioral (GoF).

The editor creates an opaque snapshot that callers can keep and return to restore the text.

## Design tradeoff

Snapshots simplify undo but retain earlier state for as long as callers hold them.

## Big O complexity

Save and restore take O(1) time and extra space per snapshot by sharing immutable strings. Retained text consumes space proportional to its length.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc MementoExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar MementoExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
Draft
```
