package Default;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ManagementConsole {

	public static void main(String[] args) {
		
		
		//Step 1 is to get data from the text file and safe to a singly linked list (file name shouldn't be hard coded)
		
		System.out.print(false);
		
		
		try {
			File file = new File("src/Default/patient_data");
			Scanner fileReader = new Scanner(file);
			List patientList = new List();
			
			
			while(fileReader.hasNextLine()) {
				String line = fileReader.nextLine();
				Node newNode = new Node(line);
				patientList.add(newNode);
				
				System.out.println(line);
			}
			
		}catch(FileNotFoundException e) {
			System.out.println("File not found");
			e.printStackTrace();
		}
		
		Scanner scanner = new Scanner(System.in);
        String choice;
        
//		1. Display list
//		2. Add a new patient
//		3. Show information for a patient
//		4. Delete a patient
//		5. Show average patient age
//		6. Show information for the youngest patient
//		7. Show notification list
//		8. Quit

        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Display list");
            System.out.println("2. Add new patient");
            System.out.println("3. Show information for a patient");
            System.out.println("4. Delete a patient");
            System.out.println("5. Show average patient age");
            System.out.println("6. Show information for the youngest patient");
            System.out.println("7. Show notification list");
            System.out.println("8. Quit");
            System.out.print("Select an option: ");

            choice = scanner.nextLine().trim();

            switch (choice.toLowerCase()) {
                case "1":
                    System.out.println("Hello! Welcome to the program.");
                    break;

                case "2":
                    System.out.println("Current Year: 2025");
                    break;

                case "3":
                    System.out.print("Enter first number: ");
                    int num1 = Integer.parseInt(scanner.nextLine());

                    System.out.print("Enter second number: ");
                    int num2 = Integer.parseInt(scanner.nextLine());

                    System.out.println("Result: " + (num1 + num2));
                    break;

                case "q":
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
                
                  
            }
            



        } while (!choice.equalsIgnoreCase("q"));

        scanner.close();
    }
		
		
		
		
		
		//Step 2: print the name of the text file to terminla (for debugging)
		
		
		
		
		
		//ste
		
		Scanner scanner = new Scanner(System.in);
		
		
		
//		Your program will create a list of patient objects and provide the user with a menu of
//		choices for accessing and manipulating the data on that list. The list must be an object of
//		the class List that you will define. 
		
//		Internally, the list object must maintain its list as a
//		singly linked list with two references, one for head and one for tail. As usual, your List
//		class will have the methods “find,” “size,” “contains,” “remove,” “add,”, “get,”
//		“getNext,”, “reset,” “toString,”. 
		
		
//		At the start, your program should read in patient data from a text file for an initial set of patients for the list. 
	//  The name of this file should be
//		included on the “command line” when the program is run. (Don’t hard code the file name)
//		Each data item for a patient will appear on a separate line in the file. Your program
//		should be menu-driven, meaning that it will display a menu of options for the user. The
//		user will choose one of these options, and your program will carry out the request. The
//		program will then display the same menu again and get another choice from the user.
//		This interaction will go on until the user chooses QUIT, which should be the last of the
//		menu’s options. The menu should look something like the following:
		

		
		
		
		
		
	}


