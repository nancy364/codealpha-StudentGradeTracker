import java.util.ArrayList;
import java.util.Scanner;

class Student{
    String name;
    double grade;

    Student(String name, double grade){
        this.name = name;
        this.grade= grade;
    }
}

public class StudentGradeChecker{
    public static void main(String[] args){
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        
        for(int i =1; i<=n; i++){
            System.out.println("Enter a student: " +i);
            System.out.print("Student name:");
            String name = sc.nextLine();

            System.out.println("Enter Grade:");
            double grade = sc.nextDouble();
            sc.nextLine();

          students.add(new Student(name, grade));

        }

        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;
        
        for(Student s: students){
            total += s.grade;

            if(s.grade > highest){
                highest = s.grade;
                highestStudent = s.name;
            }

            if(s.grade < lowest){
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();
        System.out.println("\n===== STUDENT SUMMARY REPORT =====");

        System.out.printf("%-20s %-10s\n", "Name", "Grade");
        System.out.println("--------------------------------");

        for(Student s :students){
            System.out.printf("%-20s %-10.2f\n", s.name, s.grade);
        }

        System.out.println("--------------------------------");
        System.out.printf("Average Score : %.2f\n", average);
        System.out.printf("Highest Score : %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Score  : %.2f (%s)\n", lowest, lowestStudent);

        sc.close();

    }
}
