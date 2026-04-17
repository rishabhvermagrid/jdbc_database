package com.rishabh.studentmanagement;

import com.rishabh.studentmanagement.DAO.StudentDAO;
import com.rishabh.studentmanagement.Entity.Student;

public class StudentManagementApplication {

    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // CREATE
        dao.addStudent(new Student("Rishabh", "rishabh@gmail.com", 23));

        // READ
        dao.getAllStudents();

        // UPDATE
        dao.updateStudent(1, "Rishabh Verma");

        // DELETE
        dao.deleteStudent(1);
    }
}
