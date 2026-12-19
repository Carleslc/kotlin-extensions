# Module KotlinExtensions

Utility extensions, properties and useful methods to boost your programming with Kotlin.

Small, general purpose extensions for the JVM that fill some gaps of the Kotlin standard library.
Each package is independent, so you only import what you need:

```kotlin
import me.carleslc.kotlinextensions.time.*
```

See the [README](https://github.com/Carleslc/kotlin-extensions#readme) for installation and examples.

# Package me.carleslc.kotlinextensions.arrays

Array literals like `A[1, 2, 3]`, null checks, swap and shuffle, 2D arrays and matrices.

# Package me.carleslc.kotlinextensions.bytes

Memory sizes in bits and bytes (`8.MB`, `1.GiB`), conversions between units, human-readable sizes and memory usage of the JVM.

# Package me.carleslc.kotlinextensions.collections

List and set literals like `L[1, 2]` and `S[1, 2]`, null checks, trims, halves, splits, combinations and random lists.

# Package me.carleslc.kotlinextensions.conversions

Parse strings and convert between numbers, characters and booleans, with defaults instead of exceptions.

# Package me.carleslc.kotlinextensions.files

File system helpers.

# Package me.carleslc.kotlinextensions.html

Generate HTML tags and attributes.

# Package me.carleslc.kotlinextensions.map

Map literals like `M["a" to 1]` and `joinToString` for maps.

# Package me.carleslc.kotlinextensions.number

Math for primitive numbers, `BigInteger` and `BigDecimal`: powers, roots, `gcd` and `lcm`, rounding, clamping, logarithms, primes, factorials, binomials, Fibonacci and more.

# Package me.carleslc.kotlinextensions.preconditions

Requirements that throw an `IllegalArgumentException` if they are not met, or return the checked value so they can be chained.

# Package me.carleslc.kotlinextensions.ranges

Size of ranges without overflows.

# Package me.carleslc.kotlinextensions.standard

General purpose and functional helpers: `10 times { }`, `letIf`, `alsoIf`, partial application, function composition, `Try { }` and more.

# Package me.carleslc.kotlinextensions.strings

String helpers: repeat, wrap, trim, alignment, transformations, pluralization and more.

# Package me.carleslc.kotlinextensions.time

Dates, periods and durations DSL like `5.minutes.ago` or `2.days.fromNow`, days of the week, conversions between date and time types, timing and human-readable durations.

# Package me.carleslc.kotlinextensions.tuples

`joinToString` for pairs and triples.
