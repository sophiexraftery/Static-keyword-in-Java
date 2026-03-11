public class Exercise2
{
	public static void main(String[] args)
	{
		System.out.printf("100 Euros to Dollars: %.2f\n", Currency.euroToDollars(100));
		System.out.printf("100 Dollars to Euros: %.2f\n", Currency.dollarsToEuros(100));
		System.out.printf("100 Euros to Sterling: %.2f\n", Currency.eurosToSterling(100));
		System.out.printf("100 Sterling to Euros: %.2f\n", Currency.sterlingToEuros(100));
		System.out.printf("100 Sterling to Dollars: %.2f\n", Currency.sterlingToDollars(100));
		System.out.printf("100 Dollars to Sterling: %.2f\n", Currency.dollarsToSterling(100));
	}
}