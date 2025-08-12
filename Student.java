import java.util.*;

public class Student {
    private int rollNo;
    private String name;
    private double[] marks;
    private double total;
    private double average;
    private char grade;

    public Student(int rollNo, String name, double[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        calculateResults();
    }

    private void calculateResults() {
        total = 0;
        for (double m : marks) total += m;
        average = marks.length > 0 ? total / marks.length : 0;
        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 40) grade = 'D';
        else grade = 'F';
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public double[] getMarks() { return marks; }
    public double getTotal() { return total; }
    public double getAverage() { return average; }
    public char getGrade() { return grade; }

    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append(rollNo).append("|");
        sb.append(name.replace("|"," ")).append("|");
        for (int i = 0; i < marks.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(marks[i]);
        }
        return sb.toString();
    }

    public static Student fromCSV(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 3) return null;
        try {
            int roll = Integer.parseInt(parts[0]);
            String name = parts[1];
            String[] ms = parts[2].split(",");
            double[] marks = new double[ms.length];
            for (int i = 0; i < ms.length; i++) marks[i] = Double.parseDouble(ms[i]);
            return new Student(roll, name, marks);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Roll: ").append(rollNo).append(", Name: ").append(name).append(", Marks: ");
        for (int i = 0; i < marks.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(marks[i]);
        }
        sb.append(", Total: ").append(total)
          .append(", Avg: ").append(String.format("%.2f", average))
          .append(", Grade: ").append(grade);
        return sb.toString();
    }
}
