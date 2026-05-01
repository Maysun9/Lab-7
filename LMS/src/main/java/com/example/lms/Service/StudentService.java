package com.example.lms.Service;

import com.example.lms.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {
    ArrayList<Student> students = new ArrayList<>();

    //get - done
    public ArrayList<Student> getStudents() {
        return students;
    }

    //add- done
    public void addStudent(Student student) {
        students.add(student);
    }

    //update -done
    public boolean updateStudent(String id, Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(id)) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    //delete -done
    public boolean deletedStudent(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(id)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    //get students by age -done
    public ArrayList<Student> byAge(int age) {
        ArrayList<Student> byAge = new ArrayList<>();
        for (Student student : students) {
            if (student.getAge() >= age) {
                byAge.add(student);
                //return students;--inside loop and this wrong
            }
        }
        return byAge;
    }

    //get students by hours -done
    public ArrayList<Student> byHours(int hours) {
        ArrayList<Student> byHours = new ArrayList<>();
        for (Student student : students) {
            if (student.getHours() == hours) {
                byHours.add(student);
            }
        }
        return byHours;
    }


}
