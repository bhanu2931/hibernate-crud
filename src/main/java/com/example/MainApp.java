package com.example;

import com.example.dao.StudentDAO;
import com.example.entity.Student;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // CREATE
        Student s1 = new Student("Bhanu", "Vijayawada");
        dao.saveStudent(s1);
        System.out.println("Student saved with ID: " + s1.getId());

        // READ
        Student fetched = dao.getStudent(s1.getId());
        System.out.println("Fetched Student: "
                + fetched.getId() + " "
                + fetched.getName() + " "
                + fetched.getCity());

        // UPDATE
        fetched.setCity("Hyderabad");
        dao.updateStudent(fetched);
        System.out.println("Student updated");

        // READ ALL (SHOW RECORDS)
        System.out.println("All students in database:");
        dao.getAllStudents().forEach(s ->
                System.out.println(
                        s.getId() + " | " +
                        s.getName() + " | " +
                        s.getCity()
                )
        );

        System.out.println("Program completed successfully!");
    }
}
