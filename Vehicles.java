public class Vehicles
{
	// instance fields
	private String make;
	private char type;

	// static fields
	private static int cars = 0;
	private static int trucks = 0;
	private static int bikes = 0;
	private static int other = 0;

	// constructor
	public Vehicles(String make, char type)
	{
		this.make = make;
		this.type = type;

		switch(type)
		{
			case 'c': cars++; break;
			case 't': trucks++; break;
			case 'b': bikes++; break;
			default: other++;
		}
	}

	// toString method
	public String toString()
	{
		return "Vehicle: " + make + ", " + type;
	}

	// static getters for totals
	public static int getCars()
	{
		return cars;
	}

	public static int getTrucks()
	{
		return trucks;
	}

	public static int getBikes()
	{
		return bikes;
	}

	public static int getOther()
	{
		return other;
	}
}