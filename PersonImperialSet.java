import java.util.ArrayList;

class PersonImperialSet extends PersonSet{
	// Converts the height and weight of each Person object to imperial measurements
	// and compares all of the values with the base add method in PersonSet afterwards.
	@Override
	public void add(Person p){
		p.setHeight(p.getHeight() / 2.54);
		p.setWeight(p.getWeight() * 2.205);
		super.add(p);
	}
}