public class Exercise7
{
	public static void main(String[] args)
	{
		Month m1 = new Month();
		Month m2 = new Month(10);
		Month m3 = new Month("March");

		System.out.println("Month 1: " + m1);
		System.out.println("Month 2: " + m2);
		System.out.println("Month 3: " + m3);

		Month.checkMonth(10);
		Month.checkMonth(15);
	}
}