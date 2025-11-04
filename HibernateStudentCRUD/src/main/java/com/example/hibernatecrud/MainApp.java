package com.example.hibernatecrud;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // Create
        Student s1 = new Student("Aayush", "aayush@example.com");
        dao.saveStudent(s1);

        // Read
        List<Student> students = dao.getAllStudents();
        System.out.println("All Students: " + students);

        // Update
        if (!students.isEmpty()) {
            Student first = students.get(0);
            first.setEmail("updated_email@example.com");
            dao.updateStudent(first);
        }

        // Delete (example for ID=1)
        dao.deleteStudent(1);

        HibernateUtil.shutdown();
    }
}
