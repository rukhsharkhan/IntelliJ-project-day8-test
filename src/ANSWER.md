# Day 8 test: Rukhshar Khan
## Q1
Prediction: true, false, true

Reason: Both point to the same object and new String creates a separate object. == compares references, equals compares the text.

Actual output: true, false, true
## Q2
Prediction: 3.0.
Reason: Total and count is int type so that's why it is giving 3.0 no type casting is there.

Actual output: 3.0.

## Q3
Prediction: 500 500

Reason: y = x copies the reference, so both points to one object and y.balance = 500 changes it. y = new Account() moves only y to a new object. x still points to the old one.

Actual output: 500 500

## Q4
Prediction: A C 1

Reason: Runs before the method actually returns. The value 1 is held while C prints, then returned and printed by main. B is skipped as nothing is thrown.

Actual output: A C 1

## Q5
Prediction: L2 start, L3 start, Caught in main Done

Reason: The output is L2 start, L3 start, Caught in main, and Done. Division by zero causes an ArithmeticException, so the remaining statements are skipped, and the exception is caught in main.

Actual output: L2 start, L3 start, Caught in main Done

## Q6
a. Checked: an outside failure(The railway's booking server doesn't respond) the caller can recover from (retry).

b. Unchecked: a programming error, fixing the code works.

c. Checked: an expected situation(known) the app must handle.

d. Unchecked: a bug in index handling in 100 we are finding 120.

## Q7

It does not compile: a.fetch(), fails because the reference type Animal has no fetch(). Without that line, a.sound() prints Woof, the object is a Dog, and overridden methods are chosen at runtime. by using d.fetch() can be call safely.

## Part A

## A1

Only units above 400 could use a higher rate, and each slab has its own rate. 350 x 4.50 would also charge the free and Rs 2.25 units at Rs 4.50. My code charges the part above a limit, then lowers units to that limit, so no unit is counted twice.

Returning is useful when the amount is used further, for example adding tax or totalling all houses.

## A2

66 most likely means integer division: sum / marks.length done in int. Cast to double.

For {91, 91, 60} the code gives 60. I treat "second highest" as the second highest distinct mark, since both 91s share first place. (If all marks are equal, this code prints Integer.MIN_VALUE, so handle that case if needed.)

Each swap fixes two positions, so half the array is enough. Running to the end swaps everything back to the original order.
