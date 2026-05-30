import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        try {

            File file = new File("students.txt");

            Scanner fileReader = new Scanner(file);

             while(fileReader.hasNextLine()) {

                 String line = fileReader.nextLine();

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0].split(":")[1].trim());

                String name = data[1].split(":")[1].trim();

                double marks = Double.parseDouble(data[2].split(":")[1].trim());

                students.add(new Student(id, name, marks));
            }

            fileReader.close();

        } catch(Exception e) {

             System.out.println("No previous data found.");
        }

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new Student(id, name, marks));
                    try {

                        FileWriter writer = new FileWriter("students.txt", true);

                        writer.write("ID: " + id +
                            ", Name: " + name +
                            ", Marks: " + marks + "\n");

                        writer.close();

                    } catch(IOException e) {

                        System.out.println("Error saving file.");
                }

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    if(students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {

                        System.out.println("\nStudent Details:\n");

                        for(Student s : students) {
                            s.display();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for(Student s : students) {

                         if(s.id == searchId) {

                            System.out.println("\nStudent Found:\n");
                            s.display();

                            found = true;
                            break;
                        }
                    }

                    if(!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    if(students.isEmpty()) {

                        System.out.println("No students available.");

                    } else {

                        double total = 0;

                        for(Student s : students) {
                            total += s.marks;
                    }

                    double average = total / students.size();

                    System.out.println("Average Marks: " + average); 
                }
                break;

            case 5:
                System.out.println("Exiting Program...");
                break;

            }

        } while(choice != 5);

        sc.close();
    }
}