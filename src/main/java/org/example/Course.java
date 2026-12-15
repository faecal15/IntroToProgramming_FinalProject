package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Assignment> assignments;

    private static int nextId = 1;

    /**
     * Checks if the weight of all assignments total to 100
     * @return whether the weights total to 100
     */
    public boolean isAssignmentWeightValid() {
        double weight = 0;

        for (Assignment assignment : assignments) {
            weight += assignment.getWeight();
        }

        return weight == 100;
    }

    /**
     * Registers a student to the course
     * @param student student to be registered
     * @return whether the student has been registered (true) or was already present (false)
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (int i = 0; i < assignments.size(); i++) {
            assignments.add(null);
        }

        return true;
    }

    /**
     * generates random scores for each assignment and student
     */
    public void generateScore() {
        Random random = new Random();

        int firstRand = random.nextInt(0, 11);

        switch (firstRand) {
            case 0 -> random.nextInt(0, 60);
            case 1, 2 -> random.nextInt(60, 70);
            case 3, 4 -> random.nextInt(70, 80);
            case 5, 6, 7, 8 -> random.nextInt(80, 90);
            case 9, 10 -> random.nextInt(90, 100);
        }
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        assignments.add(assignment);
        return true;
    }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department +
                '}';
    }

    @Override
    public String toString() {
        String message = "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department +
                ", assignments=" + assignments +
                ", registeredStudents= [" +
                '}';

        for (Student registeredStudent : registeredStudents) {
            message += registeredStudent.toSimplifiedString() + ", ";
        }

        message += ']';

        return message;
    }
}
