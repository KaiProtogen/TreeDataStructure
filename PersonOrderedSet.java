import java.util.ArrayList;
import java.util.Collections;

class PersonOrderedSet extends PersonSet{
	// Compares all of the Person objects for duplicates and sorts the remaining objects.
	@Override
	public void add(Person p){
		super.add(p);
		Collections.sort(people);
	}
}