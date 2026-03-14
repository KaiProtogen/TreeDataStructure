import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

class MainAlso{
	public static void main(String[] args) throws IOException{
		try{
			File readFile = new File(args[0]);
			Scanner fileReader = null;
			fileReader = new Scanner(readFile);
			fileReader.nextLine();
			
			// fileReader reads through each line and separates it into three variables.
			// The variables are then added into a Person object which is then copied
			// to be put in both Imperial and Ordered separately without conflicting.
			SortedTreeSet fullListOrdered = new SortedTreeSet();
			while(fileReader.hasNextLine()){
				String personName = fileReader.next();
				double personHeight = fileReader.nextDouble();
				double personWeight = fileReader.nextDouble();
				
				Person personStorage = new Person(personName, personHeight, personWeight);
				fullListOrdered.add(personStorage);
			}
			System.out.println(fullListOrdered.toString());
		}
		catch(IOException e){
			System.out.println("error IO exception: "+e.getMessage());
			System.exit(1);
		}
	}
}