package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;

    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("%04d", nextId++);
        this.studentName = studentName;
        this.gender = gender;
        this.address = address;
        this.department = department;
    }

    /**
     * Checks if student is in course and if not, adds the course
     * @param course the course to be registered to
     * @return whether the student has been registered or not
     */
    public boolean registerCourse(Course course) {
            if (this.registeredCourses.contains(course)) {
                return false;
            }

            registeredCourses.add(course);
            course.getRegisteredStudents().add(this);

            ArrayList<Integer> scores = new ArrayList<>();
            for (int i = 0; i < course.getAssignments().size(); i++) {
                scores.add(null);
            }

            return true;

    }

    /**
     * Checks if student is in course and if so, drops the course
     * @param course the course to be dropped
     * @return whether the student was registered or not
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", department=" + department +
                '}';
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses= [";
        for (Course registeredCourse : registeredCourses) {
            message += registeredCourse.toSimplifiedString() + ", ";
        }

        message += ']';

        return message;
    }
}
