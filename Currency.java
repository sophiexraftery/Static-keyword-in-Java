public class Currency
{
	public static double euroToDollars(double euro)
	{
		return euro * 1.1914447;
	}

	public static double dollarsToEuros(double dollar)
	{
		return dollar / 1.1914447;
	}

	public static double eurosToSterling(double euro)
	{
		return euro * 0.8660;
	}

	public static double sterlingToEuros(double sterling)
	{
		return sterling / 0.8660;
	}

	public static double sterlingToDollars(double sterling)
	{
		return sterling / 0.7274;
	}

	public static double dollarsToSterling(double dollar)
	{
		return dollar * 0.7274;
	}
}