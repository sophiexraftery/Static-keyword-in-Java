public class Student
{
	private String firstName;
	private String surname;
	private int id;
	private double grade;

	// Static fields
	private static String examTime = "12noon";
	private static String examDate = "December 25th";
	private static double passGrade = 40;
	private static double allScores = 0;

	// Constructor with full details
	public Student(String firstName, String surname, int id, double grade)
	{
		this.firstName = firstName;
		this.surname = surname;
		this.id = id;
		this.grade = grade;

		allScores += grade;
	}

	// Constructor with name only
	public Student(String firstName, String surname)
	{
		this.firstName = firstName;
		this.surname = surname;
	}

	// Constructor with grade only
	public Student(String firstName, String surname, double grade)
	{
		this.firstName = firstName;
		this.surname = surname;
		this.grade = grade;

		allScores += grade;
	}

	// Setter for ID
	public void setId(int id)
	{
		this.id = id;
	}

	// Setter for grade (keeps allScores correct)
	public void setGrade(double newGrade)
	{
		allScores -= grade;     // remove old grade
		grade = newGrade;
		allScores += grade;     // add new grade
	}

	// Static method to get total
	public static double getTotal()
	{
		return allScores;
	}

	// Static method for exam details
	public static void examDetails()
	{
		System.out.println("Exam Date: " + examDate);
		System.out.println("Exam Time: " + examTime);
		System.out.println("Pass Grade: " + passGrade);
	}

	// Report method
	public void report()
	{
		if(grade >= passGrade)
			System.out.println(firstName + " " + surname + " has passed the exam!");
		else
			System.out.println(firstName + " " + surname + " didnt pass the exam!");
	}

	// toString method
	public String toString()
	{
		return "STUDENT DETAILS:\n" +
		       "Name: " + firstName + " " + surname + "\n" +
		       "ID: " + id + "\n" +
		       "Grade: " + grade + "\n";
	}
}