// Stores the name, height, and weight of a person into an object.
class Person implements Comparable<Person>{
	private String name;
	private double height;
	private double weight;
	
	// Constructor for a Person object.
	public Person(String name, double height, double weight){
		this.name = name;
		this.height = height;
		this.weight = weight;
	}
	
	public Person(Person p){
		this.name = p.name;
		this.height = p.height;
		this.weight = p.weight;
	}
	
	public String getName(){
		return name;
	}
	
	public double getHeight(){
		return height;
	}
	
	public double getWeight(){
		return weight;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public void setHeight(double height){
		this.height = height;
	}
	
	public void setWeight(double weight){
		this.weight = weight;
	}
	
	public String toString(){
		return String.format("%-7s %-15.2f %.2f\n", name, height, weight);
	}
	
	// Compares the given object in several ways to check if it's equal to other Person objects.
	@Override
	public boolean equals(Object o){
		if(o == null)return false;
		
		if(o == this)return true;
		
		if(o.getClass() != this.getClass())return false;
		
		Person p = (Person)o;
		if(p.name.equals(this.name) && p.getHeight() == this.height && p.getWeight() == this.weight)return true;
		else{return false;}
	}
	
	// The name variable in the Person object passed to the method is compared and returned.
	@Override
	public int compareTo(Person p){
		return this.name.compareTo(p.getName());
	}
}