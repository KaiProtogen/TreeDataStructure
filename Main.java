/*
Steven Stack
3/14/2026
Purpose: Reading a list of people from a file and then writing the list to a new file.

This code is provided to give you a
starting place. It should be modified.
No further imports are needed.
To earn full credit, you must also
answer the following questions:

Q1: Car and Engine are related
by which, Inheritance or Composition?
Composition

Q2: Color and Red are related
by which, Inheritance or Composition?
Inheritance

Q3: Shirt and Clothing are related
by which, Inheritance or Composition?
Inheritance

Q4: Furniture and Desk are related
by which, Inheritance or Composition?
Inheritance

Q5: CellPhone and Battery are related
by which, Inheritance or Composition?
Composition

*/
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main{
	public static void main(String[] args) throws IOException{
		// fileReader is intialized to the file inputted by the user.
		// FileWriter is also used to set up writing to both required files.
		try{
			File readFile = new File(args[0]);
			Scanner fileReader = null;
			fileReader = new Scanner(readFile);
			fileReader.nextLine();
			File listOrdered = new File("hr_ordered_set_output.txt");
			File listImperial = new File("hr_imperial_set_output.txt");
			FileWriter writeFileOrdered = new FileWriter(listOrdered);
			FileWriter writeFileImperial = new FileWriter(listImperial);
			
			// fileReader reads through each line and separates it into three variables.
			// The variables are then added into a Person object which is then copied
			// to be put in both Imperial and Ordered separately without conflicting.
			PersonOrderedSet fullListOrdered = new PersonOrderedSet();
			PersonImperialSet fullListImperial = new PersonImperialSet();
			while(fileReader.hasNextLine()){
				String personName = fileReader.next();
				double personHeight = fileReader.nextDouble();
				double personWeight = fileReader.nextDouble();
				
				Person personStorage = new Person(personName, personHeight, personWeight);
				fullListOrdered.add(personStorage);
				Person personStorageCopy = new Person(personStorage);
				fullListImperial.add(personStorageCopy);
			}
			
			// Both files are written to with their specified headers and values.
			String orderedHeader = String.format("%-7s %-15s %s", "Name", "Height (cm)", "Weight (kg)\n");
			writeFileOrdered.write(orderedHeader);
			writeFileOrdered.write(fullListOrdered.toString());
			String imperialHeader = String.format("%-7s %-15s %s", "Name", "Height (in)", "Weight (lb)\n");
			writeFileImperial.write(imperialHeader);
			writeFileImperial.write(fullListImperial.toString());
			
			// Both lists are printed in the console after being written to their files.
			System.out.printf("%-7s %-15s %s", "Name", "Height (cm)", "Weight (kg)\n");
			System.out.println(fullListOrdered);
			
			System.out.printf("%-7s %-15s %s", "Name", "Height (in)", "Weight (lb)\n");
			System.out.println(fullListImperial);
			
			fileReader.close();
			writeFileOrdered.close();
			writeFileImperial.close();
		}
		catch(IOException e){
			System.out.println("error IO exception: "+e.getMessage());
			System.exit(1);
		}
	}
}