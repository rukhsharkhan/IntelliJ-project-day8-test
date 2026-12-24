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

c. Checked: an expected situation(known) the app must handle (waiting list, another train). 

d. Unchecked: a bug in index handling in 100 we are finding 120.

## Q7

It does not compile: a.fetch(), fails because the reference type Animal has no fetch(). Without that line, a.sound() prints Woof, the object is a Dog, and overridden methods are chosen at runtime. by using d.fetch() can be call safely;




