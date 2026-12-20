import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	public static Scanner scanner =  new Scanner(System.in);

	public static void main(String[] args) {
		ExpensesManager manager = new ExpensesManager(new ArrayList<>());
		boolean quit = false;
		int userOption = 0;
		while(!quit) {
			boolean invalid = true;
			System.out.println("------------------------------------------------------------\n                      "
					+ "Expense Tracker Menu\n"
					+ "------------------------------------------------------------\n");

			System.out.println("1. Add an expense\n2. View expenses and the total amount\n3. Exit\n");

			System.out.println("Choose option 1,2 or 3 to continue: ");


			do {
				try {
					userOption = scanner.nextInt();
					scanner.nextLine();


					if (userOption <= 0 || userOption > 3) {
						System.out.println("Please enter 1, 2 or 3: ");
					}
					else {
						invalid = false;
					}


				}

				catch (InputMismatchException ex) {
					System.out.println("Please enter a valid option(Choose between 1, 2 and 3): ");
					scanner.nextLine();
					continue;
				}
				catch (NumberFormatException ex) {
					System.out.println("Please enter a valid option(Choose between 1, 2 and 3): ");
					scanner.nextLine();
					continue;
				}  

			} while (invalid);

			switch(userOption) {
			case 1:
				manager.addExpense();
				break;

			case 2:
				manager.displayExpenses();
				break;

			case 3:
				System.out.println("Exiting...");
				System.out.println("Session terminated.");
				System.exit(0);
				break;

			}
		}

		scanner.close();
	}
}
