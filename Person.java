public class Person
{
	private String firstName;
	private String lastName;
	private static int instanceCount = 0;

	public Person(String firstName, String lastName)
	{
		this.firstName = firstName;
		this.lastName = lastName;

		instanceCount++; // increases every time an object is created
	}

	public static int getInstanceCount()
	{
		return instanceCount;
	}
}