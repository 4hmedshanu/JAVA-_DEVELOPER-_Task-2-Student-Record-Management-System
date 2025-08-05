package mainfile;

import java.util.ArrayList;
import java.util.Scanner;

import mainfile.studententity.student;

public class app {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		ArrayList<student> st=new ArrayList<>();
		
		while(true) {
			
			System.out.println("\n====== Student Management System ======");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("7. View  Students by rollNumber");
            System.out.println("3.  Update Students");
            System.out.println("4. Delete  Student ");
            System.out.println("5. Delete  ALL Student ");
            System.out.println("6. Exit");
            
            System.out.print("Enter your choice: ");
            int i = sc.nextInt();
            sc.nextLine(); // Consume leftover newline
			
			if(i==1) {
				 System.out.print("Enter Student Name ");
				 String name=sc.nextLine();
				 
				 System.out.print("Enter Student rollnumber ");
				 int rollnumber=sc.nextInt();
				 sc.nextLine();
				 
				 System.out.print("Enter Student Address  ");
				 String address=sc.nextLine();
				 
				 
				 System.out.print("Enter Student Phone number ");
			     int contact=sc.nextInt();
			     sc.nextLine();
			     
			     
			 	 System.out.print("Enter Student Geneder ");
				 String Gender=sc.nextLine();
				 sc.nextLine();
				 
				 student object=new student(name, rollnumber, address, contact, Gender);
				 st.add(object);
			}
			else if(i==2) {
				System.out.println(st);
			}
			
			else if (i == 3) {
			    System.out.print("Enter roll number of student to update: ");
			    int rollToFind = sc.nextInt();
			    sc.nextLine(); // consume newline

			    boolean found = false;

			    for (student s : st) {
			        if (s.getRollnumber() == rollToFind) {
			            found = true;

			            System.out.println("\n====== Update record in Student table ======");
			            System.out.println("3.1. Update name");
			            System.out.println("3.2. Update rollnumber");
			            System.out.println("3.3. Update Address");
			            System.out.println("3.4. Update Phone number");
			            System.out.println("3.5. Update Gender");

			            System.out.print("Enter your choice (e.g., 3.1): ");
			            float u = sc.nextFloat();
			            sc.nextLine(); // consume newline

			            if (u == 3.1f) {
			                System.out.print("Enter new name: ");
			                s.setName(sc.nextLine());
			            } else if (u == 3.2f) {
			                System.out.print("Enter new roll number: ");
			                s.setRollnumber(sc.nextInt());
			                sc.nextLine();
			            } else if (u == 3.3f) {
			                System.out.print("Enter new address: ");
			                s.setAddress(sc.nextLine());
			            } else if (u == 3.4f) {
			                System.out.print("Enter new phone number: ");
			                s.setContact(sc.nextInt());
			                sc.nextLine();
			            } else if (u == 3.5f) {
			                System.out.print("Enter new gender: ");
			                s.setGender(sc.nextLine());
			            } else {
			                System.out.println("Invalid choice.");
			            }

			            System.out.println("Student record updated.");
			            break;
			        }
			    }

			    if (!found) {
			        System.out.println("Student with roll number " + rollToFind + " not found.");
			    }
			}
			
			else if(i==4) {
			    System.out.print("Enter roll number of student to update: ");
			    int rollToFind = sc.nextInt();
			    sc.nextLine(); // consume newline
			    boolean f=true;
			    for(student s:st) {
			    	f=false;
			    	if(rollToFind==s.getRollnumber()) {
			    		st.remove(s);
			    		System.out.println("Student record are deleted");
			    		break;
			    	}
			    	
			    }
			    
			    if(f) {
			    	 System.out.println("Student with roll number " + rollToFind + " not found.");
			    }
				
			
			}

			else if(i==5) {
				st.clear();
				System.out.println("Student All record are deleted");
			}
			else if(i==7) {
				  System.out.print("Enter roll number of student to update: ");
				    int rollToFind = sc.nextInt();
				    sc.nextLine(); // consume newline
				    boolean f=true;
				    for(student s:st) {
				    	f=false;
				    	if(rollToFind==s.getRollnumber()) {
				    		System.out.println(s);
				    		break;
				    	}
				    	
				    	
				    }
				    
				    if(f) {
				    	 System.out.println("Student with roll number " + rollToFind + " not found.");
				    }
					
			}
			
			else if(i==6) {
				break;
			}
			
		}
		
		
		
		
	}

}
