/*
Steven Stack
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
	
	public void setParent(SortedTreeSet parent){
		this.parent = parent;
	}
	
	public SortedTreeSet getParent(){
		return parent;
	}
	
	public boolean hasLeft(){
		if(left != null)return true;
		return false;
	}
	
	public void setLeft(SortedTreeSet left){
		this.left = left;
	}
	
	public SortedTreeSet getLeft(){
		return left;
	}

	public boolean hasRight(){
		if(right != null)return true;
		return false;
	}
	
	public void setRight(SortedTreeSet right){
		this.right = right;
	}
	
	public SortedTreeSet getRight(){
		return right;
	}

	// Checks if value is null and sets it equal to p.
	// Otherwise, it passes the current SortedTreeSet, p, and null to the insert method.
	public void add(Person p){
		if(value == null)value = p;
		else{insert(this, p, null);}
	}
	
	// Inserts the current SortedTreeSet object into the tree.
	private SortedTreeSet insert(SortedTreeSet current, Person p, SortedTreeSet parent){
		// If current is null, p is added to a SortedTreeSet and then it is set to be the root.
		if (current == null) {
			current = new SortedTreeSet(p);
			current.setParent(parent);
			return current;
		}

		// p is compared to current's value.
		// If it is less than 0, the method is called again with current's left node being set.
		// If it is greater than 0, the method is called again with current's right node being set.
		if(p.compareTo(current.value) < 0)current.setLeft(insert(current.getLeft(), p, current));
		else if(p.compareTo(current.value) > 0)current.setRight(insert(current.getRight(), p, current));
		return current;
	}
	
	// The current node is added to a string with both its left and right nodes.
	private String printBranch(SortedTreeSet current) {
		String result = "";
		if (current != null){
			result += printBranch(current.getLeft());
			result += current.value;
			result += printBranch(current.getRight());
		}
		return result;
	}
	
	public String toString(){
		return printBranch(this);
	}
}