mport models.Employee;
import models.Person;
import models.Student;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Person> list = new ArrayList<>();
        File file1 = new File("src/employees");
        File file2 = new File("src/students");
        Scanner sc1 = new Scanner(file1);
        Scanner sc2 = new Scanner(file2);

        while(sc1.hasNext()) {
            list.add(new Employee(sc1.next(), sc1.next(), sc1.next(), sc1.nextDouble()));
        }
        while(sc2.hasNext()) {
            list.add(new Student(sc2.next(), sc2.next(), sc2.nextDouble()));
        }

        Collections.sort(list);

        printData(list);
    }
    public static void printData(Iterable<Person> p){
        for(Person person : p){
            System.out.println(person);
        }
    }
}