public class Exercise4
{
	public static void main(String[] args)
	{
		Person a = new Person("Grace", "Hopper");
		Person b = new Person("Bill", "Gates");
		Person c = new Person("Anne","Jefferson");
		Person d = new Person("Jessica","Fahey");

		System.out.println("Number of Person objects: " + Person.getInstanceCount());
	}
}