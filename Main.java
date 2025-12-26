import dao.StudentDAO;
import model.Student;

import java.util.*;

public class Main{
    public static void main(String []args){

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("=====STUDENT MANAGEMENT SYSTEM=====");
            System.out.println("Option 1 : Add a student");
            System.out.println("Option 2 : Update a student");
            System.out.println("Option 3 : Delete a student");
            System.out.println("Option 4 : Search a student");
            System.out.println("Option 5 : Display all students");
            System.out.println("Option 6 : Exit");
            System.out.println("Enter your choice");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1 :
                    System.out.println("Enter name : ");
                    String name = sc.nextLine();

                    System.out.println("Enter age : ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter email : ");
                    String email = sc.nextLine();

                    Student s1 = new Student(name,age,email);
                    dao.addStudent(s1);
                    break;  

                case 2 :
                    System.out.println("Enter uname : ");
                    String uname = sc.nextLine();

                    System.out.println("Enter uage : ");
                    int uage = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter uemail : ");
                    String uemail = sc.nextLine();

                    System.out.println("Enter id to update : ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    Student s2 = new Student(uid,uname,uage,uemail);
                    dao.updateStudent(s2);
                    break;

                case 3 :
                    System.out.println("Enter id to delete : ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    dao.deleteStudent(did);
                    break;    

                case 4 :
                    System.out.println("Enter name to search : ");
                    String sname = sc.nextLine();

                    Student s = dao.searchStudent(sname);

                    if(s!=null){
                        System.out.println(s);
                    }
                    else{
                        System.out.println("Student not found");
                    }
                    break;

                case 5 :
                    System.out.println("Display all students");
                    List<Student> list = dao.getAllStudent();
                    for(Student st :list){
                        System.out.println(st);
                    }      
                    break;

                case 6 :
                    System.out.println("Exiting");
                    break;

        }
        }while(choice!=6);
    }
}