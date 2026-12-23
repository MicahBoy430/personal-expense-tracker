## Personal Expense Tracker



### Overview

Personal Expense Tracker is a console-based application that allows you to record your expenses, review your spending history and calculate your total expenditure. Its straightforward design makes it easy to monitor your spending habits and gain a better understanding of where your money goes.



### Features

Has a menu that lets you:


1. Add expenses
2. View your expenses and the accumulated cost



### Technologies Used

1. Java
2. Eclipse IDE


### Project Structure

```text
Project1A_Personal_Expense_Tracker_Console_Version/
├── src/
│   ├── Expense.java
│   ├── ExpensesManager.java
│   └── Main.java
│
├── README.md
└── .gitignore
```


### How to Run

Download the source code from the src folder. Place the folder inside a project folder created by Eclipse IDE or any IDE that supports Java. Click run

and the app runs in the console. 


### Example Usage

| Menu Screen | Adding an Expense (Option 1) |
| :--- | :--- |
| <pre>----------------------------------------------------<br>               Expense Tracker Menu<br>----------------------------------------------------<br><br>1. Add an expense<br>2. View expenses and the total amount<br>3. Exit<br><br>Choose option 1,2 or 3 to continue:<br>1 [Enter]</pre> | <pre>Type 'Done' in the input when you are done adding expenses<br>Enter the expense name:<br>Bread [Enter]<br>Enter the amount(No need to write R, amount is assumed to be in Rands):<br>16 [Enter]<br>Expense successfully added!<br>Enter the expense name:<br>Chicken [Enter]<br>Enter the amount(No need to write R, amount is assumed to be in Rands):<br>190 [Enter]<br>Expense successfully added!<br>Enter the expense name:<br>Honey [Enter]<br>Enter the amount(No need to write R, amount is assumed to be in Rands):<br>85 [Enter]<br>Expense successfully added!<br>Enter the expense name:<br>Done [Enter]<br>Returning to menu...</pre> |

| **Viewing Expenses (Option 2)** | **Exiting (Option 3)** |
| :--- | :--- |
| <pre>Choose option 1,2 or 3 to continue:<br>2 [Enter]<br><br>Expenses List:<br>1. Bread R16.0<br>2. Chicken R190.0<br>3. Honey R85.0<br><br>Total: R291</pre> | <pre>Choose option 1,2 or 3 to continue:<br>3 [Enter]<br><br>Exiting...<br>Session terminated.</pre> |


##### Challenges Encountered

1. Encountered an infinite loop while attempting to give users another opportunity to enter valid input.
2. Experienced difficulties handling user input with the Scanner class due to unconsumed input, resulting in unexpected behaviour and exceptions.

##### Lessons Learned

1. `nextLine()` consumes the remainder of the current line, including its line separator, but returns only the characters preceding the line separator.

2. When invalid input is encountered by `nextFloat()`, an `InputMismatchException` is thrown, leaving the invalid token unconsumed. Catching the exception alone does not remove the offending token. Consequently, subsequent calls to `nextFloat()` encounter the same invalid token, resulting in an infinite loop if the input is never consumed.

3. Token-based methods such as `nextInt()` and `nextFloat()` skip leading delimiters before reading the next token but leave trailing delimiters, including line separators, unconsumed. This can cause a subsequent call to `nextLine()` to return an empty string unexpectedly.

4. To resolve the infinite loop, I used `nextLine()` in conjunction with `Float.parseFloat()`. This ensures that the input line is consumed before parsing is attempted. If parsing fails, the `NumberFormatException` is caught, allowing the loop to prompt the user for new input.

##### Limitations

1. Still basic, console-based and has few options.
2. Does not yet have a time period specifications
3. Does not yet have category funtionality
4. Does not yet validate the expense name inputted


