## Personal Expense Tracker



### Overview

Personal Expense tracker is a console-based app that lets you keep track of your expenses, so you can get an overview of your spending habits. It lets you record your expenses, and produces the accumulated cost so that you can have a track history as well as how much you've spent for a given time period. It is straightforward and easy to use and saves you the hassle of having to keep track of your spending habits in this fast-paced economy.



### Features

Has a menu that lets you:


1. Add expenses
2. View your expenses and the accumulated cost



### Technologies Used

1. Java
2. Eclipse IDE



### Project Structure

Project1A\_Personal\_Expense\_Tracker\_Console\_Version/

├── src/

│   ├── Expense.java

│   ├── ExpensesManager.java

│   └── Main.java 

│ 

├── README.md

└── .gitignore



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
1. Ran into loop bugs, such as an infinity loop when trying to give the user a second chance because input was invalid.
2. Had a hardtime using the scanner due to buffer clearence issues, which lead to exceptions or program crashing

##### Lessons Learned
1. The scanner clears the buffer when you use nextLine(). It does this by taking characters up to \n, as well as the \n, while others
   such as nextInt(), nextFloat(), etc, just capture characters up to \n, and exlude it. The nextLine() is a neat trick to ensure the buffer is empty.

2. If the buffer is not empty, then user input will not be invoked


##### Limitations

1. Still basic, console-based and has few options.
2. Does not yet have a time period specifications
3. Does not yet have category funtionality
4. Does not yet validate the expense name inputted


