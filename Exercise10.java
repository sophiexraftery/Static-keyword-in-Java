public class Exercise10
{
	public static void main(String[] args)
	{
		Vehicles a = new Vehicles("Honda", 'c');
		Vehicles b = new Vehicles("Merc", 't');
		Vehicles c = new Vehicles("Nissan", 'c');
		Vehicles d = new Vehicles("Trek", 'b');
		Vehicles e = new Vehicles("Ford", 'c');
		Vehicles f = new Vehicles("Nissan", 'c');
		Vehicles g = new Vehicles("Honda", 't');
		Vehicles h = new Vehicles("Skoda", 'c');
		Vehicles i = new Vehicles("abc", 'a');
		Vehicles j = new Vehicles("Colnago", 'b');

		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		System.out.println(f);
		System.out.println(g);
		System.out.println(h);
		System.out.println(i);
		System.out.println(j);

		System.out.println("Number of cars: " + Vehicles.getCars());
		System.out.println("Number of trucks: " + Vehicles.getTrucks());
		System.out.println("Number of bikes: " + Vehicles.getBikes());
		System.out.println("Number of other types: " + Vehicles.getOther());
	}
}