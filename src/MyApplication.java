import models.Employee;
import models.Person;
import models.Student;
import java.util.ArrayList;
import java.util.Collections;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MyApplication {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        // Load employees from file
        loadEmployees("src/source/employes_data", people);

        // Load students from file
        loadStudents("src/source/students_data", people);

        System.out.println("Before sorting:");
        printData(people);

        // Sort the list based on payment amount (using Comparable)
        Collections.sort(people);

        System.out.println("\nAfter sorting (by payment amount):");
        printData(people);
    }

    // Method to load employees from file
    public static void loadEmployees(String filename, ArrayList<Person> people) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String name = data[0].trim();
                    String surname = data[1].trim();
                    String position = data[2].trim();
                    double salary = Double.parseDouble(data[3].trim());

                    Employee emp = new Employee(name, surname, position, salary);
                    people.add(emp);
                }
            }
            System.out.println("Successfully loaded employees from " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + filename);
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number in file: " + filename);
        }
    }

    // Method to load students from file
    public static void loadStudents(String filename, ArrayList<Person> people) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    String name = data[0].trim();
                    String surname = data[1].trim();
                    double gpa = Double.parseDouble(data[2].trim());

                    Student student = new Student(name, surname, gpa);
                    people.add(student);
                }
            }
            System.out.println("Successfully loaded students from " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + filename);
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number in file: " + filename);
        }
    }

    // printData method
    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf("%s earns %.2f tenge\n",
                    person.toString(),
                    person.getPaymentAmount());
        }
    }
}