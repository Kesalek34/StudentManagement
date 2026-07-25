
package studentmanagement;

import java.util.Scanner;


public class StudentManagement {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        String studentName = "";
         int StudentAge = 0;
         double studentMark = 0;
          boolean studentAdded = false;
          int choice;
     
     //loggin Details
     
     String correctUsername = "admin";
     String correctPassword = "1234";
     
     
        System.out.println("=====================LOGIN=================");
     
        System.out.println("Enter the username");
        String username = sc.nextLine();
        
        System.out.println("Enter the password");
        String password = sc.nextLine();
        
        if(username.equals(correctUsername) && password.equals(correctPassword)){
            
            System.out.println("Login Successfulll");
            
           do{
               
               System.out.println("=========Student Management System=========");
               System.out.println("1. Add Student");
               System.out.println("2. View Student ");
               System.out.println("3. Update Mark");
               System.out.println("4. Exit");
               
               System.out.println("Choose an an option");
               choice = sc.nextInt();
               
               
               switch(choice){
                   case 1:
                   
                       System.out.println("Enter student name:");
                        studentName = sc.nextLine();

                        System.out.println("Enter student age");
                        StudentAge = sc.nextInt();
                        
                        System.out.println("Enter student Mark");
                        studentMark = sc.nextDouble();
                        
                        sc.nextLine();
                        
                        studentAdded = true;
                        
                        System.out.println("Student added successfully!");
                        
                        
                        break;
                        
                   case 2:
                        if(studentAdded){
                            
                            System.out.println("Name: " + studentName );
                            System.out.println("Age: " + StudentAge);
                            System.out.println("Mark: " + studentMark);
                            
                        }
                        else{
                            System.out.println("No student has been added");
                            
                        }
                        break;
                        
                   case 3:
                       if(studentAdded){
                           System.out.println("Enter new mark");
                           studentMark = sc.nextDouble();
                           
                           System.out.println("Mark updated successfully");
                           
                       }
                       else{
                           System.out.println("No studentfound");
                       }
                       break;
                       
                   case 4:
                        System.out.println("Thank yor using the Student Management System ");
                        break;
                        
                   default:
                        System.out.println("Invalid option Please try again ");
                   
               }
           }
               while(choice != 4);
     
        }
        else{
            System.out.println("Invalid username or Password");
        }
        
        
    }}
