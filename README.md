# Java Placement Assessment Programs

<p align="center">
  <strong>32 beginner-friendly Java programs</strong><br>
  Printing, arithmetic, digits, geometry, and unit conversion
</p>

Each exercise is a standalone Java class in [`java/`](java/). Programs that perform
calculations read their input from standard input; printing exercises use the
sample values shown below. Replace personal-detail examples with your own values
if needed.

## Contents

- [Getting started](#getting-started)
- [1. Printing and basic output](#1-printing-and-basic-output)
- [2. Arithmetic and digits](#2-arithmetic-and-digits)
- [3. Geometry and conversions](#3-geometry-and-conversions)

## Getting started

Requires a JDK (Java 25 or later is suitable). From the repository root, compile
all exercises into an `out` directory:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem .\java\*.java
javac -d out $sources.FullName
```

Run a program by its class name. For example:

```powershell
java -cp out SumOfTwoNumbers
```

Enter the input values in the order shown in the tables. Values can be separated
by spaces or newlines.

## 1. Printing and basic output

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [PrintTwoNumbers](java/PrintTwoNumbers.java) | Prints two numbers on separate lines. | None | `10`<br>`20` |
| [PrintCharacterInSingleQuotes](java/PrintCharacterInSingleQuotes.java) | Prints a character surrounded by single quotes. | None | `'A'` |
| [PrintTwoWordsInDoubleQuotes](java/PrintTwoWordsInDoubleQuotes.java) | Prints two words surrounded by double quotes. | None | `"Hello" "World"` |
| [PrintDateOfBirth](java/PrintDateOfBirth.java) | Prints a sample date of birth in `DD/MM/YYYY` format. | None | `01/01/2000` |
| [PrintIntegerWithPlusSign](java/PrintIntegerWithPlusSign.java) | Prints an integer with an explicit sign. | None | `+42` |
| [PrintPrimitiveSizes](java/PrintPrimitiveSizes.java) | Prints the storage sizes of Java's `char`, `int`, `float`, and `double` types. | None | `char: 2 bytes`<br>`int: 4 bytes`<br>`float: 4 bytes`<br>`double: 8 bytes` |
| [PrintRollNumberAndName](java/PrintRollNumberAndName.java) | Prints a sample roll number and name in the requested format. | None | `Roll No: 123, Name: John` |
| [PrintFiveSubjectMarks](java/PrintFiveSubjectMarks.java) | Prints five sample subject marks, one per line. | None | `85`<br>`90`<br>`78`<br>`88`<br>`92` |
| [PrintBloodGroup](java/PrintBloodGroup.java) | Prints a sample blood group. | None | `O+` |
| [PrintCurrentTime](java/PrintCurrentTime.java) | Prints the local current time in `HH:mm:ss` format. | None | `14:05:09` (example; changes with the current time) |
| [PrintAddressOnMultipleLines](java/PrintAddressOnMultipleLines.java) | Prints a sample address on multiple lines using `\n`. | None | `123 Main Street`<br>`Springfield`<br>`USA` |

## 2. Arithmetic and digits

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [SumOfTwoNumbers](java/SumOfTwoNumbers.java) | Adds two integers. | `7 5` | `12` |
| [DifferenceOfTwoNumbers](java/DifferenceOfTwoNumbers.java) | Subtracts the second integer from the first. | `7 5` | `2` |
| [ProductOfTwoNumbers](java/ProductOfTwoNumbers.java) | Multiplies two integers. | `7 5` | `35` |
| [QuotientOfTwoNumbers](java/QuotientOfTwoNumbers.java) | Prints the integer quotient of two integers. | `17 5` | `3` |
| [RemainderOfTwoNumbers](java/RemainderOfTwoNumbers.java) | Prints the remainder after integer division. | `17 5` | `2` |
| [SwapNumbersUsingThirdVariable](java/SwapNumbersUsingThirdVariable.java) | Swaps two integers using a temporary variable. | `3 8` | `8 3` |
| [SwapNumbersWithoutThirdVariable](java/SwapNumbersWithoutThirdVariable.java) | Swaps two integers using XOR operations. | `3 8` | `8 3` |
| [PrintLastDigit](java/PrintLastDigit.java) | Prints the last digit of an integer as a non-negative digit. | `-123` | `3` |
| [PrintAllDigitsExceptLast](java/PrintAllDigitsExceptLast.java) | Prints the integer formed by removing the last digit. | `1234` | `123` |
| [SumFirstAndLastDigitOfThreeDigitNumber](java/SumFirstAndLastDigitOfThreeDigitNumber.java) | Adds the first and last digits of a three-digit number. | `583` | `8` |
| [PrintMiddleDigitOfThreeDigitNumber](java/PrintMiddleDigitOfThreeDigitNumber.java) | Prints the middle digit of a three-digit number. | `583` | `8` |

## 3. Geometry and conversions

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [AreaOfRectangle](java/AreaOfRectangle.java) | Calculates rectangle area (`length × width`). | `5 3` (length, width) | `15.0` |
| [AreaOfSquare](java/AreaOfSquare.java) | Calculates square area (`side × side`). | `4` (side) | `16.0` |
| [AreaOfTriangle](java/AreaOfTriangle.java) | Calculates triangle area (`½ × base × height`). | `10 4` (base, height) | `20.0` |
| [AreaOfCircle](java/AreaOfCircle.java) | Calculates circle area (`π × radius²`). | `2` (radius) | `12.566370614359172` |
| [DistanceBetweenTwoPoints](java/DistanceBetweenTwoPoints.java) | Calculates the Euclidean distance between two `(x, y)` points. | `0 0 3 4` (`x1 y1 x2 y2`) | `5.0` |
| [FahrenheitToCelsius](java/FahrenheitToCelsius.java) | Converts a temperature from Fahrenheit to Celsius. | `212` (Fahrenheit) | `100.0` |
| [CelsiusToFahrenheit](java/CelsiusToFahrenheit.java) | Converts a temperature from Celsius to Fahrenheit. | `25` (Celsius) | `77.0` |
| [PerimeterOfSquare](java/PerimeterOfSquare.java) | Calculates square perimeter (`4 × side`). | `4` (side) | `16.0` |
| [PerimeterOfRectangle](java/PerimeterOfRectangle.java) | Calculates rectangle perimeter (`2 × (length + width)`). | `5 3` (length, width) | `16.0` |
| [PerimeterOfTriangle](java/PerimeterOfTriangle.java) | Calculates triangle perimeter by adding its three side lengths. | `3 4 5` (side lengths) | `12.0` |
