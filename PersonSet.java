import java.util.ArrayList;

class PersonSet implements PersonList{
	protected ArrayList<Person> people = new ArrayList<>();
	
	// Adds the given Person object to the people ArrayList
	// if the same Person object is not already part of the list.
	public void add(Person p){
		if(people.contains(p) == false)people.add(p);
	}
	
	// Returns the Person at the given index.
	public Person get(int index){
		return people.get(index);
	}
	
	// Converts the ArrayList values to String and returns the full result.
	public String toString(){
		String result = "";
		for(Person value : people){
			result += value.toString();
		}
		return result;
	}
}