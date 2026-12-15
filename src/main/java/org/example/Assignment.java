package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Random;

@EqualsAndHashCode
@ToString
@Getter
public class Assignment {
    private String assignmentId;
    @Setter private String assignmentName;
    @Setter private double weight;
    @Setter private ArrayList<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%04d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = null;
    }

    /**
     * calculates the average score for the assignment
     * @return the avg score
     */
    public double calcAssignmentAvg() {
        int total = 0;

        for (int score : scores) {
            total += score;
        }

        return (double) total / (scores.size() - 1);
    }

    /**
     * generates random score for the assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        int firstRand = random.nextInt(0, 11);
        int grade = switch (firstRand) {
            case 0 -> random.nextInt(0, 60);
            case 1, 2 -> random.nextInt(60, 70);
            case 3, 4 -> random.nextInt(70, 80);
            case 5, 6, 7, 8 -> random.nextInt(80, 90);
            default ->  random.nextInt(90, 100);
        };
        for (int i = 0; i < scores.size(); i++) {
            scores.add(i, grade);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
