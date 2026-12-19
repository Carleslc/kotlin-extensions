# KotlinExtensions
[![](https://jitpack.io/v/Carleslc/kotlin-extensions.svg)](https://jitpack.io/#Carleslc/kotlin-extensions) [![Tests](https://github.com/Carleslc/kotlin-extensions/actions/workflows/tests.yml/badge.svg)](https://github.com/Carleslc/kotlin-extensions/actions/workflows/tests.yml)

Utility extensions, properties and useful methods to boost your programming with Kotlin.

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/carleslc)

## What is included?

KotlinExtensions is a set of small, general purpose extensions for the JVM that fill some gaps of the Kotlin standard library:

- **Literals** for arrays, lists, sets and maps: `A[1, 2]`, `L[1, 2]`, `S[1, 2]`, `M["a" to 1]`.
- **Collections, arrays and matrices** helpers: null checks, halves, splits, combinations, 2D arrays and unique random numbers.
- **Numbers and math**: `pow`, `gcd`, `lcm`, `clamp`, rounding, logarithms, primes, factorials, binomials and Fibonacci, also for `BigInteger` and `BigDecimal`.
- **Dates, times and timing**: a small DSL like `5.minutes.ago` or `2 days fromNow`, days of the week, conversions and human-readable durations.
- **Conversions** between strings, numbers and booleans with defaults instead of exceptions.
- **Preconditions** that return the checked value, so they can be chained.
- **Strings, HTML, memory sizes, ranges, tuples and files** helpers.
- **Functional helpers**: `10 times { }`, `letIf`, `alsoIf`, partial application, function composition and `Try { }`.

Each package is independent, so you only import what you need. See the [packages available](#packages-available) below for the details.

It also brings these libraries as dependencies:

- [Arrow Core](https://github.com/arrow-kt/arrow) (`Either` is used by `Try`).
- [Guava](https://github.com/google/guava) (Android flavor) for some math methods.
- [kotlin-pluralizer](https://github.com/cesarferreira/kotlin-pluralizer) for `pluralize` and `singularize`.

### Requirements

KotlinExtensions is built with **Kotlin 2.5.0** and compiled to Java 8 bytecode, so it runs on Java 8 or newer. Your project needs Kotlin 2.4 or newer to use it.

## How to install

### Maven
Add the following repository to your `pom.xml`:
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

Add the following dependency to your `pom.xml`:
```xml
<dependencies>
    <dependency>
        <groupId>me.carleslc</groupId>
        <artifactId>kotlin-extensions</artifactId>
        <version>0.9</version>
    </dependency>
</dependencies>
```

You can also use `com.github.Carleslc` as the _groupId_.

If you need more powerful extensions and tools check the [optional libraries section](#optional-libraries).

### Gradle

Add the following repository to your `build.gradle`:

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}
```

Add the following dependency to your `build.gradle`:
```groovy
dependencies {
    implementation 'me.carleslc:kotlin-extensions:0.9'
}
```

Or, if you use the Kotlin DSL (`build.gradle.kts`):

```kotlin
repositories {
    maven("https://jitpack.io")
}

dependencies {
    implementation("me.carleslc:kotlin-extensions:0.9")
}
```

If you need more powerful extensions and tools check the [optional libraries section](#optional-libraries).

### Manual

1. `git clone https://github.com/Carleslc/kotlin-extensions.git`
2. `cd kotlin-extensions`
3. Build the KotlinExtensions with `./mvnw clean install` (JDK 17 or newer is needed to build it). This also adds this project to your local Maven repository.

If you wish, you can use these steps to add the dependency using Maven or Gradle without accessing to the `jitpack.io` remote repository.

Otherwise, you will need to add the `kotlin-extensions-<version>.jar` from the generated `target` folder as external dependency of your project.

If you need more powerful extensions and tools check the [optional libraries section](#optional-libraries).

## How to use

In order to use any of the extensions or methods of KotlinExtensions you only need to import them.

### Import a single extension
```kotlin
import me.carleslc.kotlinextensions.standard.times
```

### Import all extensions of a package
```kotlin
import me.carleslc.kotlinextensions.standard.*
```

## Documentation

Every function is documented with KDoc: what it does, its parameters, what it returns, the exceptions it throws and examples. IDEs like IntelliJ IDEA show it while you write, from the sources jar that JitPack publishes with each version.

Browse all the packages and functions in the [API reference](https://carleslc.me/kotlin-extensions/), generated with [Dokka](https://kotlinlang.org/docs/dokka-introduction.html) from the `master` branch.

## Packages available

All packages are under `me.carleslc.kotlinextensions`.

| Package | What it offers |
| --- | --- |
| [arrays](#arrays) | Array literals, null checks, swap and shuffle, 2D arrays and matrices |
| [bytes](#bytes) | Memory size units and conversions, memory usage |
| [collections](#collections) | List and set literals, null checks, trims, splits, combinations, random lists |
| [conversions](#conversions) | Parse strings and convert between numbers and booleans |
| [files](#files) | Empty a directory |
| [html](#html) | Generate HTML tags |
| [map](#map) | Map literals and `joinToString` |
| [number](#number) | Math for primitive numbers, `BigInteger` and `BigDecimal` |
| [preconditions](#preconditions) | Requirements that return the checked value |
| [ranges](#ranges) | Size of ranges without overflows |
| [standard](#standard) | General purpose and functional helpers |
| [strings](#strings) | String helpers, pluralization |
| [time](#time) | Dates, periods and durations DSL, timing and human-readable durations |
| [tuples](#tuples) | `joinToString` for pairs and triples |

### Arrays
`import me.carleslc.kotlinextensions.arrays.*`

Extensions for arrays, a syntactic-sugar way to create literal arrays like `A[1, 2, 3]` instead of the typical `arrayOf(1, 2, 3)`
and methods to work with 2D arrays and matrices (2D arrays with fixed columns size) easier.

```kotlin
val array = A[1, 2, 3]                     // arrayOf(1, 2, 3)
5.timesToArrayOf { it * it }               // [0, 1, 4, 9, 16]
array.swap(0, 2)                           // [3, 2, 1] (swaps in place and returns the same array)
array.shuffle()                            // The same array with its elements in random order
array.getRandom()                          // A random element of the array
arrayOf(1, null).anyNull()                 // true
arrayOf<Int?>(null, null).allNull()        // true
emptyArray<Int>().isBlank()                // true (also for null arrays)

val grid = matrix(2, 3) { row, col -> row * 3 + col } // [[0, 1, 2], [3, 4, 5]]
grid.rowSize                               // 2
grid.columnSize                            // 3
grid.totalSize                             // 6
grid.rows                                  // 0..1
grid.columns                               // 0..2
grid.anyInner { it > 4 }                   // true
grid.copy()                                // [[0, 1, 2], [3, 4, 5]] (a new matrix, independent of grid)
matrixOf(2, 2, "-")                        // [["-", "-"], ["-", "-"]]
matrixOfNulls<String>(3, 3).allNull()      // true
```

### Bytes
`import me.carleslc.kotlinextensions.bytes.*`

Extensions for memory size conversions _(from bits to pebibytes and petabytes)_.

Inspired from [ktunits](https://github.com/sargunster/ktunits) library.

```kotlin
1.KiB.toBytes            // 1024
1.KB.toBytes             // 1000
1.byte.toBits            // 8
(1.GiB + 512.MiB).MiB    // 1536
(2.MB * 3).MB            // 6
1.MiB / 1.KiB            // 1024
1023.B.KiB               // 0 (conversions to bigger units are truncated)
val (percent, usage) = getMemoryUsage() // 2 to "120 / 4096 MB in use (2%)", the memory used by the JVM
```

### Collections
`import me.carleslc.kotlinextensions.collections.*`

Extensions for collections, syntactic-sugar for list and set literals with `L[values]` or `S[values]` and other global methods to create collections.

```kotlin
val list = L[1, 2, 3]                     // listOf(1, 2, 3)
val set = S[1, 2, 2]                      // setOf(1, 2)
listOf("a", null, " ", "b").trim()        // [a, b] (without nulls and blank strings)
listOf(1, null, 2).trimNulls()            // [1, 2]
listOf(1, null, 2).countNulls()           // 1
listOf(1, 2).combine(listOf("a", "b"))    // [(1, a), (1, b), (2, a), (2, b)]
listOf(1, 2, 3, 4, 5).firstHalf()         // [1, 2]
listOf(1, 2, 3, 4, 5).secondHalf()        // [3, 4, 5]
listOf(1, 2, 3, 4, 5).split()             // ([1, 2], [3, 4, 5])
listOf(listOf(1, 2), listOf(3)).concat()  // [1, 2, 3]
listOf(1, 2, 3).init()                    // [1, 2]
listOf(1, 2, 3).swapped(0, 2)             // [3, 2, 1] (a new list)
3.timesToListOf { it * 2 }                // [0, 2, 4]
randomIntList(5, bound = 10)              // 5 random numbers between 0 and 9, like [7, 0, 3, 3, 9]
uniqueRandoms(5, 1L..10L)                 // 5 distinct random numbers between 1 and 10, like [4, 9, 1, 6, 2]
```

### Conversions
`import me.carleslc.kotlinextensions.conversions.*`

Extensions for conversions between basic types.

```kotlin
"42".toIntOrDefault()       // 42
"abc".toIntOrDefault()      // 0
"abc".toIntOrDefault(-1)    // -1
"abc".toIntOrNull()         // null
"abc".toIntOrRun { it.length } // 3 (the block receives the string that could not be parsed)
"abc".toIntOrThrow { IllegalArgumentException("$this is not a number") } // Throws IllegalArgumentException: abc is not a number
"TRUE".toBooleanOrNull()    // true
1.toBoolean()               // true (any number other than 0)
true.toInt()                // -1 (all bits set, so true.toInt().inv() is false.toInt())
5.toBinaryString()          // "101"

val any: Any? = "3.9"
any.toInt()                 // 3
any.toBoolean()             // false (only "true", true and numbers other than 0 are true)
```

### Files
`import me.carleslc.kotlinextensions.files.*`

Extensions for files.

```kotlin
File("build/tmp").deleteDirContents() // Deletes everything inside the directory, but keeps the directory
```

### HTML
`import me.carleslc.kotlinextensions.html.*`

Extensions to generate HTML in a more readable way.

```kotlin
"Title".h(2)                               // <h2>Title</h2>
"Kotlin".href("https://kotlinlang.org")    // <a href="https://kotlinlang.org">Kotlin</a>
"Warning".span("color: red")               // <span style="color: red">Warning</span>
"text".tag("p", attr("class" to "note"))   // <p class="note">text</p>
```

### Map
`import me.carleslc.kotlinextensions.map.*`

Extensions for maps and syntactic-sugar for Map literals with `M[pairs]`.

```kotlin
val map = M["a" to 1, "b" to 2]   // mapOf("a" to 1, "b" to 2)
map.joinToString()                // { a: 1, b: 2 }
```

### Number
`import me.carleslc.kotlinextensions.number.*`

Extensions for numbers and math operations, for primitive numbers and for `BigInteger` and `BigDecimal`.

```kotlin
4.even()                        // true
2 pow 10                        // 1024L
15.clamp(0, 10)                 // 10
gcd(12, 18)                     // 6
lcm(4, 6)                       // 12
7 roundDiv 2                    // 4
97.isPrime()                    // true
3.14159.round(2)                // "3.14"
10L.log2(RoundingMode.FLOOR)    // 3
180.0.toRadians()               // 3.141592653589793

25.factorial()                  // 15511210043330985984000000 (BigInteger)
52 binomial 5                   // 2598960 (BigInteger)
100.fibonacci()                 // 354224848179261915075 (BigInteger)
2.5.round(1, RoundingMode.HALF_EVEN) // 2 (BigDecimal)
BigInteger.TEN.pow(400).ln()    // 921.0340371976183
```

### Preconditions
`import me.carleslc.kotlinextensions.preconditions.*`

Extensions to ensure preconditions easily. They return the checked value, so they can be used inline,
and they accept a custom message or exception and a block to run before failing.

```kotlin
25.require({ this >= 0 }, "Age cannot be negative")        // 25
(-1).require({ this >= 0 }, "Age cannot be negative")      // Throws IllegalArgumentException: Age cannot be negative
(-1).require({ this >= 0 }, IllegalStateException("Negative")) // Throws the given exception
"Ada".requireNotBlank("Name is required")                 // "Ada"
"  ".requireNotBlank("Name is required")                  // Throws IllegalArgumentException: Name is required
listOf(1, 2).requireNotEmpty()                            // [1, 2]
listOf(1, 2).requireSize(3)                               // Throws IllegalArgumentException: must be of size 3
0.requireNonDefault("Missing id")                         // Throws IllegalArgumentException: Missing id

val name: String? = null
name.requireNotNull("Missing name") { log("Missing name") } // Calls log and then throws IllegalArgumentException: Missing name
```

### Ranges
`import me.carleslc.kotlinextensions.ranges.*`

Extensions to get the size of ranges, using a bigger type to avoid overflows.

```kotlin
('a'..'z').size                         // 26
(1..10).size                            // 10L
(Long.MIN_VALUE..Long.MAX_VALUE).size   // 18446744073709551616 (BigInteger)
(5..1).size                             // 0L
```

### Standard
`import me.carleslc.kotlinextensions.standard.*`

General purpose extensions and global methods that do not match any other package category.

```kotlin
10 times { println("Hello $it") }        // Prints "Hello 0" to "Hello 9"
3 * { println("Hi") }                    // Prints "Hi" 3 times

val nullable: String? = "kotlin"
nullable.letOrElse("default") { it.uppercase() } // "KOTLIN" ("default" if nullable is null)
true.letIfTrue { println("yes") }        // Prints "yes" (only runs if the boolean is true)
false.letIfTrue({ "yes" }, { "no" })     // "no"
5.letIf({ this > 3 }, { it * 2 }, { it }) // 10 (2 would return 2)
15.alsoIf({ this > 10 }) { println("$it is big") } // Prints "15 is big" and returns 15
5 with { this * 2 }                      // 10
42.println("value")                      // Prints "value = 42" and returns 42

val sum = { a: Int, b: Int -> a + b }
val three = sum.with(1, 2)               // A function () -> Int that calls sum(1, 2)
three()                                  // 3
sum.collapseParams()(arrayOf(1, 2))      // 3 (sum with its params in an array)
val minus = { a: Int, b: Int -> a - b }
minus.flip()(1, 10)                      // 9 (minus(10, 1))
val greet = { println("Hi") } butBefore { println("Hello") }
greet()                                  // Prints "Hello" and then "Hi"
({ 21 } andThen { this * 2 })()          // 42

Try { "42".toInt() }                     // Either.Right(42)
Try { "abc".toInt() }                    // Either.Left(NumberFormatException)
FIXME("handle negative values")          // Throws Error: An operation needs a fix: handle negative values
```

> `print` and `println` are extensions of any value, so inside a class `println("text")` calls `this.println("text")` and prints `text = ` followed by the object.
> Call `kotlin.io.println("text")` there, or import only the extensions you need instead of `standard.*`.

### Strings
`import me.carleslc.kotlinextensions.strings.*`

Extensions for strings.

`pluralize` and `singularize` methods are extracted from [kotlin-pluralizer](https://github.com/cesarferreira/kotlin-pluralizer).

```kotlin
"=" * 10                                  // "=========="
0.341.toFixed(2)                          // "0.34"
"person".pluralize()                      // "people"
"apple".pluralize(1)                      // "apple"
"geese".singularize()                     // "goose"
"hello wORLD".capitalizeFirstChar()       // "Hello World"
"Hello, World! 123".removeNonAlpha()      // "Hello World"
"a b a c".uniquifyWords()                 // "a b c"
"Hi NAME".replace(false, "NAME" to "Ada") // "Hi Ada"
concat("a", 1, true)                      // "a1true"
joinWith(", ", "a", "b")                  // "a, b"
```

### Time
`import me.carleslc.kotlinextensions.time.*`

Extensions for timing, format and manage time or dates easily.

Inspired from [kxdate](https://github.com/yole/kxdate) and [khronos](https://github.com/hotchemi/khronos) libraries.

```kotlin
// Durations and periods
90.seconds                               // Duration.ofSeconds(90)
2.hours + 30.minutes                     // Duration.ofMinutes(150)
2.daysDuration                           // Duration.ofDays(2)
3.weeks                                  // Period.ofWeeks(3)
1.month + LocalDateTime.of(2024, 1, 31, 10, 0) // 2024-02-29T10:00

// Relative to now
5.minutes.ago                            // now() - 5 minutes, a LocalDateTime
2 days fromNow                           // now() + 2 days, a LocalDateTime
1.year.later                             // now() + 1 year, a LocalDateTime
today()                                  // LocalDate.now()
tomorrow()                               // today() + 1 day
lastMonth()                              // today() - 1 month
nextHour()                               // LocalTime.now() + 1 hour

// Dates and times
val saturday = LocalDateTime.of(2024, 1, 6, 12, 0)
saturday.isSaturday()                    // true
saturday.isWeekend()                     // true
saturday.isWeekday()                     // false
val (date, time) = saturday.destructured() // 2024-01-06 and 12:00
date.atTime(13.hours)                    // 2024-01-06T13:00 (the duration is the time since midnight)
LocalTime.of(1, 30).duration             // Duration.ofMinutes(90) (time since midnight)

// Conversions
"2024-03-15 12:30".parseDate(SimpleDateFormat("yyyy-MM-dd HH:mm")) // 2024-03-15T12:30
LocalDateTime.of(2024, 3, 15, 12, 30).format(SimpleDateFormat("dd/MM/yyyy")) // "15/03/2024"
LocalDateTime.of(2024, 3, 15, 12, 30).toDate() // java.util.Date of that instant in the default time zone
Date().toLocalDateTime()                 // LocalDateTime of the current instant

// Timing
measure { work() }                       // Duration that work() took
val (elapsed, result) = measureAndReturn { compute() } // Duration that compute() took and its result
measureAndPrint { compute() }            // Prints how long it took, like "1 second 250 milliseconds", and returns the result
Durations.between(1, 3, TimeUnit.SECONDS) // Duration.ofSeconds(2)

// Human-readable durations
Duration.ofSeconds(3725).humanize()      // "1 hour 2 minutes 5 seconds"
Duration.ofSeconds(3725).humanize(formatter = TimeUnitFormatter.SHORT) // "1 h 2 m 5 s"
Duration.ofMillis(1500).humanize(limit = TimeUnit.SECONDS) // "2 seconds" (the last unit is rounded)
```

### Tuples
`import me.carleslc.kotlinextensions.tuples.*`

Extensions for pairs and triples.

```kotlin
("a" to 1).joinToString()                   // "a, 1"
Triple(1, 2, 3).joinToString("-", "[", "]") // "[1-2-3]"
```

## Contribute

_Do you want to contribute to this project? Great!_

Simply fork and do a pull request. Then if it makes sense I will merge it creating a new version of this project.

Follow this rules when doing a pull request in order to be accepted:

1. Match the code style of this project (default in _IntelliJ_). You can do `⌘ + Option + L` in Mac with _IntelliJ_ IDE to reformat your code.
2. Inline your extensions when possible. Include `@file:Suppress("NOTHING_TO_INLINE")` to suppress warnings at top of your file.
3. Ensure that your extensions/methods are general enough to be used in many different contexts.
4. Be descriptive in the title and description of your pull request.
5. Unit Test your code. There is a test class for every file of extensions in `src/test`, named like the file with the `KtTest` suffix.
6. Document every public extension or method with [KDoc](https://kotlinlang.org/docs/kotlin-doc.html): what it does, its parameters and an example if it helps.

You need JDK 17 or newer to build the project and run the tests. Maven is not needed, the project includes the Maven Wrapper:

```sh
# Run tests
./mvnw test

# Generate the documentation in target/dokka/index.html
# It fails if a public declaration is not documented
./mvnw dokka:dokka
```

Tests and documentation also run automatically for every pull request.

## Optional Libraries

### [Arrow](https://github.com/arrow-kt/arrow)

This library adds functional stuff to boost your programming with Kotlin. It is a perfect library to use together with KotlinExtensions.

We've already included `arrow-core` in KotlinExtensions.

### [Guava](https://github.com/google/guava)

This library from Google includes a lot of useful classes and methods to extend the language. It is written in Java but it can be used from Kotlin with no problem.

It is already included in KotlinExtensions, available for Android use.

### [Android KTX](https://developer.android.com/kotlin/ktx) and [Splitties](https://github.com/LouisCAD/Splitties)

If you need extensions and useful tools for Android these libraries are recommended for your Android development.
