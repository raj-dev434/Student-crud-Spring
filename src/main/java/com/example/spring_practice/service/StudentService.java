package com.example.spring_practice.service;

import com.example.spring_practice.model.StudentModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService{

    public List<StudentModel> getStudents() {
        List<StudentModel> students = new ArrayList<>(
                Arrays.asList(
                        new StudentModel(1, "Student1", "ai"),
                        new StudentModel(2, "Student2", "Spring"),
                        new StudentModel(3, "Student3", "React")
                )
        );
        return students;
    }

    public StudentModel getStudentById(int roll) {
//        if(roll<=0 || roll> getStudents().size()){
//            return getStudents().get(0);
//        }
//        return getStudents().get(roll-1);
        int index = 0;
        for(int i=0;i<getStudents().size();i++){
            if(getStudents().get(i).getRoll()==roll) {
                index = i;
            }
        }
        return getStudents().get(index);
    }

    public void addstudent( StudentModel studentModel) {
        getStudents().add(studentModel);
    }

    public String updatestudent(StudentModel studentModel) {
        boolean found = false;
        int index = 0;
        for (int i = 0; i < getStudents().size(); i++) {
            if (getStudents().get(i).getRoll() == studentModel.getRoll()) {
                index = i;
                found = true;
            }
        }
        if (!found) {
            return "not exists";
        } else {
            getStudents().set(index, studentModel);
            return "Updated succesfully";
        }
    }

    public String deleteStudent(StudentModel studentModel) {
        int index = 0;
        boolean found = false;
        for(int i=0;i<getStudents().size();i++) {
            if(getStudents().get(i).getRoll() == studentModel.getRoll() ){
                index=i;
                found = true;
                break;
            }
        }
        if(found){
            getStudents().remove(index);
            return "Student removed succesfully";
        }
        else{
            return "Student not found";
        }
    }
}