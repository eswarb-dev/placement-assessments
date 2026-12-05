# Java Placement Assessment Programs

<p align="center">
  <strong>86 beginner-friendly Java programs</strong><br>
  Printing, arithmetic, decisions, geometry, dates, and unit conversion
</p>

**Last updated: Saturday, 5 December 2026**

Each exercise is a standalone Java class in [`java/`](java/). Programs prompt for
their input at runtime. The example output shows the result only, without the
interactive prompt; enter values in the order shown in each table.
The solutions favor explicit beginner-friendly loops, conditions, and classic
switch statements.

## Contents

- [Getting started](#getting-started)
- [1. Printing and basic output](#1-printing-and-basic-output)
- [2. Arithmetic and digits](#2-arithmetic-and-digits)
- [3. Geometry and conversions](#3-geometry-and-conversions)
- [4. Number comparisons and conditions](#4-number-comparisons-and-conditions)
- [5. Character checks](#5-character-checks)
- [6. Triangle and point checks](#6-triangle-and-point-checks)
- [7. Year and month checks](#7-year-and-month-checks)
- [8. Switch-case programs](#8-switch-case-programs)
- [9. Loop and sequence programs](#9-loop-and-sequence-programs)
- [10. Hollow grid patterns](#10-hollow-grid-patterns)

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
by spaces or newlines unless the table specifies one value per line.

## 1. Printing and basic output

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [PrintTwoNumbers](java/PrintTwoNumbers.java) | Reads two numbers and prints each on a separate line. | `10 20` | `10`<br>`20` |
| [PrintCharacterInSingleQuotes](java/PrintCharacterInSingleQuotes.java) | Reads a character and prints it surrounded by single quotes. | `A` | `'A'` |
| [PrintTwoWordsInDoubleQuotes](java/PrintTwoWordsInDoubleQuotes.java) | Reads two words and prints them surrounded by double quotes. | `Hello World` | `"Hello" "World"` |
| [PrintDateOfBirth](java/PrintDateOfBirth.java) | Reads a date of birth and prints it in `DD/MM/YYYY` format. | `1 1 2000` (day, month, year) | `01/01/2000` |
| [PrintIntegerWithPlusSign](java/PrintIntegerWithPlusSign.java) | Reads an integer and prints it with an explicit sign. | `42` | `+42` |
| [PrintPrimitiveSizes](java/PrintPrimitiveSizes.java) | Waits for Enter, then prints the storage sizes of Java's `char`, `int`, `float`, and `double` types. | Press Enter | `char: 2 bytes`<br>`int: 4 bytes`<br>`float: 4 bytes`<br>`double: 8 bytes` |
| [PrintRollNumberAndName](java/PrintRollNumberAndName.java) | Reads a roll number and name, then prints them in the requested format. | `123 John` | `Roll No: 123, Name: John` |
| [PrintFiveSubjectMarks](java/PrintFiveSubjectMarks.java) | Reads five subject marks and prints each on a new line. | `85 90 78 88 92` | `85`<br>`90`<br>`78`<br>`88`<br>`92` |
| [PrintBloodGroup](java/PrintBloodGroup.java) | Reads and prints a blood group. | `O+` | `O+` |
| [PrintCurrentTime](java/PrintCurrentTime.java) | Reads a time and prints it in `HH:mm:ss` format. | `14 5 9` (hour, minute, second) | `14:05:09` |
| [PrintAddressOnMultipleLines](java/PrintAddressOnMultipleLines.java) | Reads street, city, and country, then prints each on a new line. | `123 Main Street`<br>`Springfield`<br>`USA` (one value per line) | `123 Main Street`<br>`Springfield`<br>`USA` |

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

## 4. Number comparisons and conditions

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [GreatestOfTwoNumbers](java/GreatestOfTwoNumbers.java) | Prints the greater of two integers. | `8 3` | `8` |
| [SmallestOfTwoNumbers](java/SmallestOfTwoNumbers.java) | Prints the smaller of two integers. | `8 3` | `3` |
| [OddOrEven](java/OddOrEven.java) | Checks whether an integer is odd or even. | `7` | `Odd` |
| [DifferenceEvenOrOdd](java/DifferenceEvenOrOdd.java) | Checks the parity of the difference between two integers. | `8 3` | `Odd` |
| [CheckThreeDigitNumber](java/CheckThreeDigitNumber.java) | Checks whether an integer has exactly three digits. | `-125` | `Three-digit number` |
| [GreatestOfThreeNumbers](java/GreatestOfThreeNumbers.java) | Prints the greatest of three integers. | `8 3 12` | `12` |
| [SmallestOfThreeNumbers](java/SmallestOfThreeNumbers.java) | Prints the smallest of three integers. | `8 3 12` | `3` |
| [LastDigitDivisibleByThree](java/LastDigitDivisibleByThree.java) | Checks whether the last digit is divisible by 3. | `128` | `No` |
| [OddOrEvenUsingBitwise](java/OddOrEvenUsingBitwise.java) | Checks parity using the least significant bit. | `12` | `Even` |
| [SumEvenOrOdd](java/SumEvenOrOdd.java) | Checks whether the sum of two integers is odd or even. | `4 7` | `Odd` |
| [FirstDigitOddOrEvenOfThreeDigitNumber](java/FirstDigitOddOrEvenOfThreeDigitNumber.java) | Checks the parity of the first digit of a three-digit integer. | `583` | `Odd` |
| [LastDigitOddOrEven](java/LastDigitOddOrEven.java) | Checks the parity of an integer's last digit. | `-123` | `Odd` |
| [CheckPositiveNegativeOrZero](java/CheckPositiveNegativeOrZero.java) | Classifies an integer as positive, negative, or zero. | `-5` | `Negative` |
| [DivisibleByThreeAndFive](java/DivisibleByThreeAndFive.java) | Checks divisibility by both 3 and 5. | `30` | `Yes` |
| [DivisibleByThreeOrSeven](java/DivisibleByThreeOrSeven.java) | Checks divisibility by 3 or 7. | `14` | `Yes` |
| [DivisibleByTwoAndFiveButNotEight](java/DivisibleByTwoAndFiveButNotEight.java) | Checks divisibility by 2 and 5, but not by 8. | `10` | `Yes` |
| [SameLastDigit](java/SameLastDigit.java) | Checks whether two integers have the same last digit. | `123 43` | `Yes` |
| [DigitCountCategory](java/DigitCountCategory.java) | Classifies an integer by whether it has one, two, or three digits. | `-42` | `Two-digit` |
| [ProductSign](java/ProductSign.java) | Determines whether the product of two integers is positive, negative, or zero. | `-4 3` | `Negative` |
| [AutomorphicTwoDigitNumber](java/AutomorphicTwoDigitNumber.java) | Checks whether a positive two-digit number's square ends in that number. | `25` | `Automorphic` |
| [NeonNumber](java/NeonNumber.java) | Checks whether a non-negative number equals the sum of the digits of its square. | `9` | `Neon` |

## 5. Character checks

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [AsciiValueParity](java/AsciiValueParity.java) | Checks whether the input character's numeric character value is odd or even. | `A` | `Odd` |
| [VowelOrConsonant](java/VowelOrConsonant.java) | Classifies an alphabetic character as a vowel or consonant. | `e` | `Vowel` |
| [CharacterType](java/CharacterType.java) | Classifies a character as uppercase, lowercase, digit, or special symbol. | `G` | `Uppercase` |
| [AlphabetCheck](java/AlphabetCheck.java) | Checks whether a character is an alphabetic letter. | `7` | `Not an alphabet` |
| [DigitCheck](java/DigitCheck.java) | Checks whether a character is a digit. | `7` | `Digit` |
| [CharactersEqual](java/CharactersEqual.java) | Checks whether two characters are equal. | `a a` | `Equal` |

## 6. Triangle and point checks

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [TriangleType](java/TriangleType.java) | Validates three side lengths and classifies the triangle by its sides. | `5 5 6` | `Isosceles` |
| [RightAngledTriangle](java/RightAngledTriangle.java) | Checks whether three valid side lengths form a right-angled triangle. | `3 4 5` | `Right-angled` |
| [PointQuadrant](java/PointQuadrant.java) | Reports the quadrant, axis, or origin containing a point. | `-2 3` | `Quadrant II` |
| [ValidTriangleByAngles](java/ValidTriangleByAngles.java) | Checks whether three positive angles sum to 180 degrees. | `60 60 60` | `Valid triangle` |
| [ValidTriangleBySides](java/ValidTriangleBySides.java) | Checks whether three positive side lengths satisfy the triangle inequality. | `3 4 5` | `Valid triangle` |
| [SquareOrRectangleFromFourSides](java/SquareOrRectangleFromFourSides.java) | Classifies positive side lengths as a square, rectangle, or neither. | `4 4 4 4` | `Square` |

## 7. Year and month checks

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [LeapYear](java/LeapYear.java) | Checks whether a positive year is a leap year in the Gregorian calendar. | `2024` | `Leap year` |
| [CenturyYear](java/CenturyYear.java) | Checks whether a positive year is divisible by 100. | `1900` | `Century year` |
| [YearFirstTwoEqualsLastTwo](java/YearFirstTwoEqualsLastTwo.java) | Checks whether a four-digit year's first two digits match its last two. | `2020` | `Equal` |
| [SameLastDigitOfYears](java/SameLastDigitOfYears.java) | Checks whether two years have the same last digit. | `1994 2024` | `Yes` |
| [DaysInMonth](java/DaysInMonth.java) | Validates a positive year and month, then prints the month's day count. | `2024 2` (year, month) | `29` |

## 8. Switch-case programs

The grade program uses these bands: A = 90–100, B = 70–89, C = 50–69, and
Fail = 0–49. Day numbers use Monday = 1 through Sunday = 7. Seasons are for the
Northern Hemisphere.

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [ArithmeticCalculatorSwitch](java/ArithmeticCalculatorSwitch.java) | Performs addition, subtraction, multiplication, division, or remainder using the entered operator. | `12 * 3` (first number, operator, second number) | `36.0` |
| [StudentGrade](java/StudentGrade.java) | Assigns a grade from A to C or Fail based on marks out of 100. | `85` | `B` |
| [WeekdayOrWeekend](java/WeekdayOrWeekend.java) | Classifies day numbers 1–5 as weekdays and 6–7 as weekends. | `6` | `Weekend` |
| [SeasonByMonth](java/SeasonByMonth.java) | Prints the Northern Hemisphere season for a month number. | `4` | `Spring` |
| [MiniAtm](java/MiniAtm.java) | Simulates checking a balance, depositing, or withdrawing. Input is initial balance, menu choice (1 = check, 2 = deposit, 3 = withdraw), then an amount for deposit or withdrawal. | `500 3 125` | `New balance: 375.0` |

## 9. Loop and sequence programs

Each program reads a non-negative integer `n`. Sequence programs print one
number per line, from 1 up to and including `n`. The factorial program accepts
values from 0 to 20 and calculates `1 × 2 × ... × n` (`0!` is `1`); larger
factorials do not fit in a `long`.

| Program | Description | Input | Example output |
| --- | --- | --- | --- |
| [PrintNumbersFromOneToN](java/PrintNumbersFromOneToN.java) | Prints all integers from 1 through `n`. | `5` | `1`<br>`2`<br>`3`<br>`4`<br>`5` |
| [PrintEvenNumbersUpToN](java/PrintEvenNumbersUpToN.java) | Prints even integers from 1 through `n`. | `7` | `2`<br>`4`<br>`6` |
| [PrintOddNumbersUpToN](java/PrintOddNumbersUpToN.java) | Prints odd integers from 1 through `n`. | `7` | `1`<br>`3`<br>`5`<br>`7` |
| [SumOfFirstNNumbers](java/SumOfFirstNNumbers.java) | Calculates the sum of integers from 1 through `n`. | `5` | `15` |
| [FactorialOfN](java/FactorialOfN.java) | Calculates the product of integers from 1 through `n` (`n!`), for `0 ≤ n ≤ 20`. | `5` | `120` |
| [SumOfEvenNumbersUpToN](java/SumOfEvenNumbersUpToN.java) | Calculates the sum of even integers from 1 through `n`. | `10` | `30` |
| [ArmStrongNumber](java/ArmStrongNumber.java) | Checks whether a non-negative integer equals the sum of each digit raised to the number of digits. | `153` | `Armstrong Number` |
| [MagicNumber](java/MagicNumber.java) | Repeatedly adds the digits of a non-negative integer and checks whether the result reduces to 1. | `19` | `Magic Number` |
| [AdamNumber](java/AdamNumber.java) | Checks whether the square of a number's reverse equals the reverse of its square. | `12` | `Adam Number` |
| [StrongNumber](java/StrongNumber.java) | Checks whether the sum of the factorials of a non-negative integer's digits equals the number. | `145` | `Strong Number` |

## 10. Hollow grid patterns

[HollowGridPatterns](java/HollowGridPatterns.java) draws the 18 requested patterns
using an `n × n` grid. Enter an odd `n` for centered diagonals, then choose a
pattern number from 1 to 18, or enter `0` to print all patterns in order.

Example input (`n = 5`, print pattern 1):

```text
5
1
```

Example output:

```text
Pattern 1:
*
* *
*   *
*     *
* * * * *
```
