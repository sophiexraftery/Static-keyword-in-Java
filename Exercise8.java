import java.util.Scanner;

public class Exercise8
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);

		System.out.println("Enter details for candidate 1:");
		System.out.print("Enter Name: ");
		String name1 = keyboard.nextLine();
		System.out.print("Enter Party: ");
		String party1 = keyboard.nextLine();
		System.out.print("Enter Votes: ");
		int votes1 = keyboard.nextInt();
		keyboard.nextLine();

		Candidate c1 = new Candidate(name1, party1, votes1);

		System.out.println("\nEnter details for candidate 2:");
		System.out.print("Enter Name: ");
		String name2 = keyboard.nextLine();
		System.out.print("Enter Party: ");
		String party2 = keyboard.nextLine();
		System.out.print("Enter Votes: ");
		int votes2 = keyboard.nextInt();
		keyboard.nextLine();

		Candidate c2 = new Candidate(name2, party2, votes2);

		System.out.println("\nEnter details for candidate 3:");
		System.out.print("Enter Name: ");
		String name3 = keyboard.nextLine();
		System.out.print("Enter Party: ");
		String party3 = keyboard.nextLine();
		System.out.print("Enter Votes: ");
		int votes3 = keyboard.nextInt();
		keyboard.nextLine();

		Candidate c3 = new Candidate(name3, party3, votes3);

		int choice = -1;

		while(choice != 0)
		{
			System.out.print("\nEnter additional votes? Enter 1, 2, or 3 for candidate or 0 to end: ");
			choice = keyboard.nextInt();

			if(choice == 1)
			{
				System.out.print("Enter votes for candidate 1: ");
				int extra = keyboard.nextInt();
				c1.addVotes(extra);
				System.out.println(c1);
			}
			else if(choice == 2)
			{
				System.out.print("Enter votes for candidate 2: ");
				int extra = keyboard.nextInt();
				c2.addVotes(extra);
				System.out.println(c2);
			}
			else if(choice == 3)
			{
				System.out.print("Enter votes for candidate 3: ");
				int extra = keyboard.nextInt();
				c3.addVotes(extra);
				System.out.println(c3);
			}
		}

		System.out.println("\nTotal Votes cast: " + Candidate.getTotalVotes());

		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);

		Candidate winner = c1;

		if(c2.getVotes() > winner.getVotes())
			winner = c2;

		if(c3.getVotes() > winner.getVotes())
			winner = c3;

		System.out.println(winner.getName() + " has been deemed to be elected!");
	}
}