/*

3/14/2026
Purpose: Reading a list of people from a file and then writing the list to a new file.
*/

public class SortedTreeSet implements SortedTreeSetInterface{
	private Person value;
	private SortedTreeSet parent;
	private SortedTreeSet left;
	private SortedTreeSet right;
	
	public SortedTreeSet(Person p){
		value = p;
	}
	
	public SortedTreeSet(){}
	
	public Person getPerson(){
		return value;
	}
	
	public boolean hasParent(){
		if(parent != null)return true;
		return false;
	}
	
	public SortedTreeSet getParent(){
		return parent;
	}
	
	public boolean hasLeft(){
		if(left != null)return true;
		return false;
	}
	
	public void setLeft(SortedTreeSet left){
		left = this.left;
	}
	
	public SortedTreeSet getLeft(){
		return left;
	}

	public boolean hasRight(){
		if(right != null)return true;
		return false;
	}
	
	public void setRight(SortedTreeSet right){
		right = this.right;
	}
	
	public SortedTreeSet getRight(){
		return right;
	}

	public void add(Person p){
		if(value == null)value = p;
		else{insert(this, p);}
	}
	
	private SortedTreeSet insert(SortedTreeSet current, Person p){
		if (current == null) {
			current = new SortedTreeSet(p);
			return current;
		}

		if(p.compareTo(current.value) < 0)current.left = insert(current.left, p);
		else if(p.compareTo(current.value) > 0)current.right = insert(current.right, p);
		return current;
	}
	
	private String printBranch(SortedTreeSet current) {
		String result = "";
		if (current != null){
			result += printBranch(current.left);
			result += current.value;
			result += printBranch(current.right);
		}
		return result;
	}
	
	public String toString(){
		return printBranch(this);
	}
}