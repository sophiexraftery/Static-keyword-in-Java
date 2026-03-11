class Area
{
	public static double Circle(double r)
	{
		return (3.1415 * (r * r));
	}

	public static double Rectangle(double width, double length)
	{
		return width * length;
	}

	public static double Cylinder(double r, double h)
	{
		return (3.1415 * (h * (r * r)));
	}
}