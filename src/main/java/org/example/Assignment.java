package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%04d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = null;
    }

    public double calcAssignmentAvg() {
        int total = 0;

        for (int score : scores) {
            total += score;
        }

        return (double) total / (scores.size() - 1);
    }

    public void generateRandomScore() {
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

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
