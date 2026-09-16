/*
===========================================================
METHODS + PARAMETER PASSING + ARRAYS + STRINGS
===========================================================


// ========================================================
// NOTES
// ========================================================


// ========================================================
// 1. METHODS
// ========================================================

// A method is a block of code that performs a specific task.
// Methods help in:
// 1. Code reusability
// 2. Modularity
// 3. Readability
// 4. Easier debugging

// SYNTAX:
//
// returnType methodName(parameters) {
//     // code
//     return value;
// }


// Example:

static int add(int a, int b) {
    return a + b;
}

// Calling the method:
//
// int result = add(10, 20);
// System.out.println(result);


// IMPORTANT TERMS:
//
// Parameter -> Variable written in method declaration.
// Argument  -> Actual value passed during method call.
//
// Example:
//
// add(10, 20);
//
// a and b = parameters
// 10 and 20 = arguments


// ========================================================
// 2. TYPES OF METHODS
// ========================================================


// A. NO PARAMETER + NO RETURN VALUE

static void greet() {
    System.out.println("Hello!");
}


// B. PARAMETER + NO RETURN VALUE

static void printNumber(int n) {
    System.out.println(n);
}


// C. NO PARAMETER + RETURN VALUE

static int getNumber() {
    return 100;
}


// D. PARAMETER + RETURN VALUE

static int square(int n) {
    return n * n;
}


// ========================================================
// 3. RETURN KEYWORD
// ========================================================

// return sends a value back to the calling method.

// Example:

static int multiply(int a, int b) {
    return a * b;
}

// A method with void does not return a value.
//
// static void display() {
//     System.out.println("Hello");
// }


// ========================================================
// 4. PARAMETER PASSING
// ========================================================

// IMPORTANT:
// Java is ALWAYS PASS-BY-VALUE.

// For primitive data types:
// A COPY of the value is passed.

// Example:

static void change(int x) {
    x = 100;
}

// main:
//
// int a = 10;
// change(a);
// System.out.println(a);
//
// Output:
// 10
//
// Why?
// A copy of a was passed to x.
// Changing x does not change a.


// ========================================================
// 5. PASSING ARRAYS TO METHODS
// ========================================================

// Arrays are objects in Java.
// When an array is passed to a method,
// the value of its reference is passed.

// Therefore, changes to array elements can be
// visible outside the method.

static void changeArray(int[] arr) {
    arr[0] = 100;
}

// main:
//
// int[] a = {10, 20, 30};
// changeArray(a);
// System.out.println(a[0]);
//
// Output:
// 100


// IMPORTANT EXAM LINE:
//
// Java does NOT have true pass-by-reference.
// Java always uses pass-by-value.
// For objects/arrays, the copied value is a reference
// pointing to the same object/array.


// ========================================================
// 6. METHOD OVERLOADING
// ========================================================

// Method overloading means:
// Same method name + different parameter list.

// Difference can be:
// 1. Number of parameters
// 2. Type of parameters
// 3. Order of parameters


static int add(int a, int b) {
    return a + b;
}

static int add(int a, int b, int c) {
    return a + b + c;
}

static double add(double a, double b) {
    return a + b;
}


// THIS IS NOT VALID:
//
// int add(int a, int b)
// double add(int a, int b)
//
// Return type alone cannot overload a method.


// ========================================================
// 7. ARRAYS
// ========================================================

// Array stores multiple values of the same data type.

// Array size is fixed after creation.


// DECLARATION:

int[] arr;


// CREATION:

arr = new int[5];


// DECLARATION + CREATION:

int[] numbers = new int[5];


// INITIALIZATION:

int[] marks = {80, 90, 75, 88, 95};


// ========================================================
// 8. ARRAY INDEX
// ========================================================

// Array index starts from 0.

// Example:
//
// int[] arr = {10, 20, 30, 40};
//
// Index:   0   1   2   3
// Value:  10  20  30  40


// Access:

// System.out.println(arr[0]);  // 10


// Modify:

// arr[1] = 100;


// Last index:
//
// arr.length - 1


// ========================================================
// 9. ARRAY LENGTH
// ========================================================

// For arrays, use:
//
// arr.length
//
// NOT:
//
// arr.length()


// Example:

int[] a = {10, 20, 30};

System.out.println(a.length);  // 3


// ========================================================
// 10. TRAVERSING AN ARRAY
// ========================================================


// Using normal for loop:

static void printArray(int[] arr) {

    for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
    }
}


// Using enhanced for loop:

static void printArray2(int[] arr) {

    for (int value : arr) {
        System.out.println(value);
    }
}


// ========================================================
// 11. SUM OF ARRAY
// ========================================================

static int sumArray(int[] arr) {

    int sum = 0;

    for (int value : arr) {
        sum += value;
    }

    return sum;
}


// Example:
//
// int[] arr = {10, 20, 30};
// System.out.println(sumArray(arr));
//
// Output:
// 60


// ========================================================
// 12. MAXIMUM ELEMENT
// ========================================================

static int findMax(int[] arr) {

    int max = arr[0];

    for (int i = 1; i < arr.length; i++) {

        if (arr[i] > max) {
            max = arr[i];
        }
    }

    return max;
}


// ========================================================
// 13. MINIMUM ELEMENT
// ========================================================

static int findMin(int[] arr) {

    int min = arr[0];

    for (int value : arr) {

        if (value < min) {
            min = value;
        }
    }

    return min;
}


// ========================================================
// 14. SEARCH ELEMENT IN ARRAY
// ========================================================

static int search(int[] arr, int target) {

    for (int i = 0; i < arr.length; i++) {

        if (arr[i] == target) {
            return i;
        }
    }

    return -1;
}


// If element is found:
// returns its index.
//
// If not found:
// returns -1.


// ========================================================
// 15. COUNT EVEN AND ODD
// ========================================================

static void countEvenOdd(int[] arr) {

    int even = 0;
    int odd = 0;

    for (int value : arr) {

        if (value % 2 == 0)
            even++;
        else
            odd++;
    }

    System.out.println("Even = " + even);
    System.out.println("Odd = " + odd);
}


// ========================================================
// 16. REVERSE ARRAY
// ========================================================

static void reverseArray(int[] arr) {

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }
}


// ========================================================
// 17. STRINGS
// ========================================================

// String is a sequence of characters.

// Example:

String name = "Java";


// Another way:

String name2 = new String("Java");


// IMPORTANT:
// String is IMMUTABLE.
//
// Once a String object is created, its contents cannot
// be changed.
// String operations create a new String.


// ========================================================
// 18. STRING LENGTH
// ========================================================

// String uses:
//
// str.length()
//
// Example:

String s = "Hello";

System.out.println(s.length());

// Output:
// 5


// IMPORTANT:
//
// Array -> arr.length
// String -> str.length()


// ========================================================
// 19. charAt()
// ========================================================

// Used to access a character at a particular index.

String word = "Java";

System.out.println(word.charAt(0));  // J
System.out.println(word.charAt(2));  // v


// ========================================================
// 20. STRING CONCATENATION
// ========================================================

String first = "Hello";
String second = "World";

String result = first + " " + second;

System.out.println(result);

// Output:
// Hello World


// Can also use concat():

String a1 = "Hello";
String a2 = "World";

System.out.println(a1.concat(a2));

// Output:
// HelloWorld


// ========================================================
// 21. equals()
// ========================================================

// equals() compares String CONTENT.

String x = "Java";
String y = "Java";

System.out.println(x.equals(y));

// true


// ========================================================
// 22. == VS equals()
// ========================================================

// == compares references.
// equals() compares content.

String p = new String("Java");
String q = new String("Java");

System.out.println(p == q);       // false
System.out.println(p.equals(q));  // true


// VERY IMPORTANT FOR EXAM:
//
// String -> use equals() for content comparison.
// == -> reference comparison.


// ========================================================
// 23. equalsIgnoreCase()
// ========================================================

String str1 = "Java";
String str2 = "JAVA";

System.out.println(str1.equalsIgnoreCase(str2));

// Output:
// true


// ========================================================
// 24. toUpperCase() / toLowerCase()
// ========================================================

String text = "Java";

System.out.println(text.toUpperCase());
// JAVA

System.out.println(text.toLowerCase());
// java


// ========================================================
// 25. contains()
// ========================================================

String sentence = "I love Java";

System.out.println(sentence.contains("Java"));

// true


// ========================================================
// 26. startsWith() / endsWith()
// ========================================================

String word2 = "Programming";

System.out.println(word2.startsWith("Pro"));
// true

System.out.println(word2.endsWith("ing"));
// true


// ========================================================
// 27. indexOf()
// ========================================================

// Returns index of first occurrence.

String fruit = "banana";

System.out.println(fruit.indexOf('a'));

// Output:
// 1


// If not found:
//
// indexOf() returns -1.


// ========================================================
// 28. lastIndexOf()
// ========================================================

String fruit2 = "banana";

System.out.println(fruit2.lastIndexOf('a'));

// Output:
// 5


// ========================================================
// 29. substring()
// ========================================================

// substring(start, end)
//
// start -> included
// end   -> excluded

String str = "Hello";

System.out.println(str.substring(1, 4));

// Output:
// ell


// substring(start):

System.out.println(str.substring(2));

// Output:
// llo


// ========================================================
// 30. replace()
// ========================================================

String word3 = "banana";

System.out.println(word3.replace('a', 'o'));

// Output:
// bonono


// ========================================================
// 31. trim()
// ========================================================

// Removes leading and trailing spaces.

String name3 = "   Java   ";

System.out.println(name3.trim());

// Output:
// Java


// ========================================================
// 32. BASIC STRING PROGRAMS
// ========================================================


// COUNT VOWELS

static int countVowels(String s) {

    int count = 0;

    for (int i = 0; i < s.length(); i++) {

        char ch = s.charAt(i);

        if (ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' ||
            ch == 'O' || ch == 'U') {

            count++;
        }
    }

    return count;
}


// REVERSE STRING

static String reverseString(String s) {

    String reversed = "";

    for (int i = s.length() - 1; i >= 0; i--) {

        reversed += s.charAt(i);
    }

    return reversed;
}


// PALINDROME

static boolean isPalindrome(String s) {

    int left = 0;
    int right = s.length() - 1;

    while (left < right) {

        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }

        left++;
        right--;
    }

    return true;
}


// COUNT A CHARACTER

static int countCharacter(String s, char target) {

    int count = 0;

    for (int i = 0; i < s.length(); i++) {

        if (s.charAt(i) == target) {
            count++;
        }
    }

    return count;
}


// ========================================================
// QUESTIONS
// ========================================================


// Q1. Write a method to add two numbers.
//
// SOLUTION:

static int addNumbers(int a, int b) {
    return a + b;
}


// Q2. Write a method to check whether a number is even.
//
// SOLUTION:

static boolean checkEven(int n) {
    return n % 2 == 0;
}


// Q3. Write a method to calculate factorial.
//
// SOLUTION:

static int factorial(int n) {

    int fact = 1;

    for (int i = 1; i <= n; i++) {
        fact *= i;
    }

    return fact;
}


// Q4. Write a method to find the largest of three numbers.
//
// SOLUTION:

static int largest(int a, int b, int c) {

    int max = a;

    if (b > max)
        max = b;

    if (c > max)
        max = c;

    return max;
}


// Q5. Write a method to find the sum of an array.
//
// SOLUTION:

static int arraySum(int[] arr) {

    int sum = 0;

    for (int value : arr) {
        sum += value;
    }

    return sum;
}


// Q6. Write a method to find the maximum element in an array.
//
// SOLUTION:

static int maximum(int[] arr) {

    int max = arr[0];

    for (int i = 1; i < arr.length; i++) {

        if (arr[i] > max) {
            max = arr[i];
        }
    }

    return max;
}


// Q7. Write a method to find the minimum element in an array.
//
// SOLUTION:

static int minimum(int[] arr) {

    int min = arr[0];

    for (int value : arr) {

        if (value < min) {
            min = value;
        }
    }

    return min;
}


// Q8. Search an element in an array and return its index.
// Return -1 if not found.
//
// SOLUTION:

static int searchElement(int[] arr, int target) {

    for (int i = 0; i < arr.length; i++) {

        if (arr[i] == target) {
            return i;
        }
    }

    return -1;
}


// Q9. Count even numbers in an array.
//
// SOLUTION:

static int countEven(int[] arr) {

    int count = 0;

    for (int value : arr) {

        if (value % 2 == 0) {
            count++;
        }
    }

    return count;
}


// Q10. Reverse an array.
//
// SOLUTION:

static void reverse(int[] arr) {

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }
}


// Q11. Count vowels in a String.
//
// SOLUTION:

static int vowels(String s) {

    int count = 0;

    for (int i = 0; i < s.length(); i++) {

        char ch = s.charAt(i);

        if (ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' ||
            ch == 'O' || ch == 'U') {

            count++;
        }
    }

    return count;
}


// Q12. Reverse a String.
//
// SOLUTION:

static String reverseWord(String s) {

    String result = "";

    for (int i = s.length() - 1; i >= 0; i--) {
        result += s.charAt(i);
    }

    return result;
}


// Q13. Check whether a String is palindrome.
//
// SOLUTION:

static boolean palindrome(String s) {

    int left = 0;
    int right = s.length() - 1;

    while (left < right) {

        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }

        left++;
        right--;
    }

    return true;
}


// Q14. Count occurrences of a particular character.
//
// SOLUTION:

static int characterCount(String s, char target) {

    int count = 0;

    for (int i = 0; i < s.length(); i++) {

        if (s.charAt(i) == target) {
            count++;
        }
    }

    return count;
}


// Q15. What is the output?

static void changeValue(int x) {
    x = 50;
}

// main:
//
// int x = 10;
// changeValue(x);
// System.out.println(x);
//
// ANSWER:
// 10
//
// REASON:
// Primitive value is passed by value.


// Q16. What is the output?

static void changeFirst(int[] arr) {
    arr[0] = 99;
}

// main:
//
// int[] arr = {10, 20, 30};
// changeFirst(arr);
// System.out.println(arr[0]);
//
// ANSWER:
// 99


// Q17. What is the output?
//
// String s = "Hello";
// System.out.println(s.length());
//
// ANSWER:
// 5


// Q18. What is the output?
//
// String s = "Java";
// System.out.println(s.charAt(2));
//
// ANSWER:
// v


// Q19. What is the output?
//
// String s = "Programming";
// System.out.println(s.substring(0, 4));
//
// ANSWER:
// Prog


// Q20. What is the output?
//
// String a = new String("Java");
// String b = new String("Java");
//
// System.out.println(a == b);
// System.out.println(a.equals(b));
//
// ANSWER:
// false
// true


// ========================================================
// IMPORTANT EXAM POINTS
// ========================================================

// 1. Java is ALWAYS pass-by-value.
// 2. Parameter = variable in method declaration.
// 3. Argument = actual value passed.
// 4. return sends a value back to caller.
// 5. void means no return value.
// 6. Method overloading = same name, different parameters.
// 7. Return type alone cannot overload a method.
// 8. Array index starts from 0.
// 9. Last array index = arr.length - 1.
// 10. Array size is fixed.
// 11. Array uses .length.
// 12. String uses .length().
// 13. String uses charAt(index) to access characters.
// 14. String is immutable.
// 15. Use equals() to compare String contents.
// 16. == compares references for Strings.
// 17. substring(start, end) -> end is excluded.
// 18. indexOf() returns -1 if not found.
// 19. Arrays can be passed to methods.
// 20. Array contents can be modified inside a method.
// 21. Enhanced for loop: for(int x : arr)
// 22. Invalid array index causes ArrayIndexOutOfBoundsException.
// 23. String methods generally return a new String.
// 24. Use methods to make programs modular and reusable.


/*
===========================================================
🔥 MOST IMPORTANT FOR EXAM
===========================================================

METHODS:
    return type
    parameters vs arguments
    return
    void
    method overloading
    pass-by-value

ARRAYS:
    declaration + initialization
    indexing
    arr.length
    traversal
    sum
    max/min
    searching
    reverse
    even/odd

STRINGS:
    length()
    charAt()
    equals()
    == vs equals()
    substring()
    indexOf()
    lastIndexOf()
    contains()
    replace()
    reverse
    palindrome
    vowel counting

===========================================================
QUICK MEMORY TRICK:

ARRAY  -> arr.length
STRING -> str.length()

ARRAY:
for(int x : arr)

STRING:
for(int i = 0; i < str.length(); i++)
    str.charAt(i);

===========================================================
*/  