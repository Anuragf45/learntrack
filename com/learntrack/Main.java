package com.learntrack;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();

        //main
        while (true) {
            System.out.println("\n--- LearnTrack Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. View Students");
            System.out.println("4. View Courses");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();
                    studentService.addStudent(new Student(sid, sname));
                    break;

                case 2:
                    System.out.print("Enter Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();
                    courseService.addCourse(new Course(cid, cname));
                    break;

                case 3:
                    studentService.viewStudents();
                    break;

                case 4:
                    courseService.viewCourses();
                    break;

                case 5:
                    System.out.println("Exiting LearnTrack...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}