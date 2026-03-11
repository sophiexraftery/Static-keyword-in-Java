public class Month
{
	private int monthNumber;

	// No-argument constructor
	public Month()
	{
		monthNumber = 1;
	}

	// Constructor with month number
	public Month(int monthNumber)
	{
		if(monthNumber >= 1 && monthNumber <= 12)
			this.monthNumber = monthNumber;
		else
			this.monthNumber = 1;
	}

	// Constructor with month name
	public Month(String monthName)
	{
		switch(monthName.toLowerCase())
		{
			case "january": monthNumber = 1; break;
			case "february": monthNumber = 2; break;
			case "march": monthNumber = 3; break;
			case "april": monthNumber = 4; break;
			case "may": monthNumber = 5; break;
			case "june": monthNumber = 6; break;
			case "july": monthNumber = 7; break;
			case "august": monthNumber = 8; break;
			case "september": monthNumber = 9; break;
			case "october": monthNumber = 10; break;
			case "november": monthNumber = 11; break;
			case "december": monthNumber = 12; break;
			default: monthNumber = 1;
		}
	}

	// Setter
	public void setMonthNumber(int monthNumber)
	{
		if(monthNumber >= 1 && monthNumber <= 12)
			this.monthNumber = monthNumber;
		else
			this.monthNumber = 1;
	}

	// Getter
	public int getMonthNumber()
	{
		return monthNumber;
	}

	// Get month name
	public String getMonthName()
	{
		switch(monthNumber)
		{
			case 1: return "January";
			case 2: return "February";
			case 3: return "March";
			case 4: return "April";
			case 5: return "May";
			case 6: return "June";
			case 7: return "July";
			case 8: return "August";
			case 9: return "September";
			case 10: return "October";
			case 11: return "November";
			case 12: return "December";
			default: return "January";
		}
	}

	// toString method
	public String toString()
	{
		return getMonthName();
	}

	// Static method
	public static void checkMonth(int number)
	{
		if(number >= 1 && number <= 12)
		{
			System.out.println("The month number you entered was " + number);
		}
		else
		{
			System.out.println("That is not a valid month number");
		}
	}
}