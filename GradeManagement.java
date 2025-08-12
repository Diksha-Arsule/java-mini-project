import java.io.*;
import java.util.*;

public class GradeManagement {
    private static final String DATA_FILE = "students.txt";
    private ArrayList<Student> students;
    private Scanner sc;

    public GradeManagement() {
        students = new ArrayList<>();
        sc = new Scanner(System.in);
        loadFromFile();
    }

    public void start() {
        System.out.println("=== Student Grade Management System ===");
        while (true) {
            System.out.println("\n1. Add Student\n2. View Students\n3. Search by Roll\n4. Delete by Roll\n5. Exit");
            System.out.print("Choose: ");
            String line = sc.nextLine().trim();
            int choice;
            try { choice = Integer.parseInt(line); } catch (Exception e) { System.out.println("Invalid input"); continue; }

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchByRoll(); break;
                case 4: deleteByRoll(); break;
                case 5: saveToFile(); System.out.println("Saved. Exiting..."); return;
                default: System.out.println("Invalid choice"); break;
            }
        }
    }

    private void addStudent() {
        try {
            System.out.print("Enter Roll No: ");
            int roll = Integer.parseInt(sc.nextLine().trim());
            if (findByRoll(roll) != null) {
                System.out.print("Roll exists. Overwrite (Y/N)? ");
                String ans = sc.nextLine().trim();
                if (!ans.equalsIgnoreCase("Y")) { System.out.println("Aborted."); return; }
                students.remove(findByRoll(roll));
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter number of subjects: ");
            int n = Integer.parseInt(sc.nextLine().trim());
            double[] marks = new double[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                marks[i] = Double.parseDouble(sc.nextLine().trim());
            }

            Student s = new Student(roll, name, marks);
            students.add(s);
            saveToFile();
            System.out.println("Student added: " + s);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewStudents() {
        if (students.isEmpty()) { System.out.println("No records found."); return; }
        for (Student s : students) System.out.println(s);
    }

    private void searchByRoll() {
        System.out.print("Enter roll to search: ");
        try {
            int roll = Integer.parseInt(sc.nextLine().trim());
            Student s = findByRoll(roll);
            if (s == null) System.out.println("Not found.");
            else System.out.println(s);
        } catch (Exception e) { System.out.println("Invalid roll."); }
    }

    private void deleteByRoll() {
        System.out.print("Enter roll to delete: ");
        try {
            int roll = Integer.parseInt(sc.nextLine().trim());
            Student s = findByRoll(roll);
            if (s == null) { System.out.println("Not found."); return; }
            students.remove(s);
            saveToFile();
            System.out.println("Deleted student with roll " + roll);
        } catch (Exception e) { System.out.println("Invalid roll."); }
    }

    private Student findByRoll(int roll) {
        for (Student s : students) if (s.getRollNo() == roll) return s;
        return null;
    }

    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Student s : students) {
                bw.write(s.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(DATA_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                Student s = Student.fromCSV(line);
                if (s != null) students.add(s);
            }
        } catch (IOException e) {
            System.out.println("Failed to load file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new GradeManagement().start();
    }
}
