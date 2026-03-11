public class Account
{
	private String firstName;
	private String surname;
	private double deposit;

	private static double vault = 0;

	public Account(String firstName, String surname, double deposit)
	{
		this.firstName = firstName;
		this.surname = surname;
		this.deposit = deposit;

		vault += deposit; // add deposit to vault
	}

	public static double getVault()
	{
		return vault;
	}

	public void withdraw(double amount)
	{
		if(amount <= vault)
		{
			System.out.printf("%s %s has requested to withdraw %.2f from the vault.\n",
				firstName, surname, amount);

			System.out.printf("%s %s's current balance is %.2f\n",
				firstName, surname, deposit);

			System.out.println("TRANSACTION COMPLETE");

			deposit -= amount;
			vault -= amount;

			System.out.printf("%s %s's balance is now %.2f\n",
				firstName, surname, deposit);

			System.out.printf("There is now %.2f in the vault.\n\n", vault);
		}
		else
		{
			System.out.printf("%s %s has requested to withdraw %.2f from the vault,\n",
				firstName, surname, amount);

			System.out.printf("but there is only %.2f in the vault.\n", vault);

			System.out.println("NO TRANSACTION\n");
		}
	}
}