public class Exercise9
{
	public static void main(String[] args)
	{
		Student alan = new Student("Alan", "Turing", 123456, 85);
		Student margaret = new Student("Margaret", "Hamilton");
		Student steve = new Student("Steve", "Wozniak", 30.0);

		System.out.println(alan);
		System.out.println(margaret);
		System.out.println(steve);

		System.out.print("Sum of all grades is: " + Student.getTotal() + "\n\n");

		Student.examDetails();

		margaret.setGrade(65);
		margaret.setId(789456);

		steve.setId(456123);

		alan.report();
		margaret.report();
		steve.report();
	}
}