import java.util.List;
import java.util.ArrayList;

public class ExpensesManager {
	private List<Expense> expenses;

	public ExpensesManager(List<Expense> expenses) {
		this.expenses = new ArrayList<>();
	}

	// function to add a new expense to the expenses list of a manager instance
	public void addExpense() {
		System.out.println("Type 'Done' in the input when you are done adding expenses");
		boolean isDone = false; // Allow the user to keep adding expenses until they are done
		while(!isDone) {

			System.out.println("Enter the expense name: ");
			try {
				String name = Main.scanner.nextLine(); // name of the expense
				if (name.equals("Done")) {
					System.out.println("Returning to menu...");
					System.out.println(" ");
					break;
				}
				
				if (name.isBlank()) {
					System.out.println("Input cannot be empty, please enter a valid expense name");
					continue;
				}
				String amount = null; // temporary variable to get the input as a String
				Float cost = null; // actual variable for the cost 
				boolean invalid = true; // assume invalid input from the user

				System.out.println("Enter the amount(No need to write R, amount is assumed to be in Rands): ");

				while(invalid) {

					try {
						amount = Main.scanner.nextLine();
						cost = Float.parseFloat(amount);

						if (cost > 0) {
							invalid = false; // end the loop after a successful input	
						}
						else {
							System.out.println("Please enter a valid amount(must be a positive number): ");
						}

					}

					catch (NumberFormatException ex) {
						System.out.println("Please enter a valid amount(must be a number): ");
						continue;
					} 

				}

				Expense currentExpense = new Expense(name, cost); // create expense
				expenses.add(currentExpense); // add expense to the list
				System.out.println("Expense successfully added!");
				System.out.println(" ");
			}

			catch (Exception ex) {
				System.err.println("Something went wrong...");
				ex.printStackTrace();
			}
		}


	}

	public void displayExpenses() {
		if (this.expenses.size() == 0) {
			System.out.println("List is currently, please enter expenses first");
			System.out.println("Returning to menu...");
			System.out.println(" ");
		} 
		else {
			System.out.println("Expenses List: ");
			float total = 0;
			for (int i = 0; i < this.expenses.size(); i++) {
				Expense currentExpense = expenses.get(i);
				System.out.println((i + 1) + ". " + currentExpense.getName() + " - R" + currentExpense.getAmount());
				total += currentExpense.getAmount();
			}
			System.out.println(" "); // Leave space for neatness
			System.out.println("Total: R" + total);
			System.out.println(" ");
			
			System.out.println("Press Enter to continue...");
			Main.scanner.nextLine();
		}

	}
}
