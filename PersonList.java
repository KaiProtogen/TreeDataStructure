// Provides the base methods for adding and getting Person objects from the database.
interface PersonList{
	public void add(Person p);
	public Person get(int index);
}