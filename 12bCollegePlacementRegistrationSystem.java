import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

class Student {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn.toUpperCase();
        this.name = name;
        this.branch = branch.toUpperCase();
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    @Override
    public String toString() {
        return String.format("USN: %-12s | Name: %-18s | Branch: %-6s | CGPA: %.2f",
                usn, name, branch, cgpa);
    }
}

class PlacementPortal {
    private ArrayList<Student> studentList;
    private HashMap<String, Student> studentMap;

    public PlacementPortal() {
        studentList = new ArrayList<>();
        studentMap = new HashMap<>();
    }

    public void registerStudent(String usn, String name, String branch, double cgpa) {
        String normalizedUsn = usn.toUpperCase();
        if (studentMap.containsKey(normalizedUsn)) {
            System.out.println("Registration failed: Duplicate USN " + normalizedUsn);
            return;
        }
        Student student = new Student(normalizedUsn, name, branch, cgpa);
        studentList.add(student);
        studentMap.put(normalizedUsn, student);
        System.out.println("Registered: " + student.getName() + " (" + normalizedUsn + ")");
    }

    public void searchByUsn(String usn) {
        Student student = studentMap.get(usn.toUpperCase());
        if (student != null) {
            System.out.println("Search Result -> " + student);
        } else {
            System.out.println("Search Result -> No student found with USN " + usn.toUpperCase());
        }
    }

    public void removeStudent(String usn) {
        String normalizedUsn = usn.toUpperCase();
        Student removed = studentMap.remove(normalizedUsn);
        if (removed != null) {
            studentList.remove(removed);
            System.out.println("Removed record for USN: " + normalizedUsn);
        } else {
            System.out.println("Remove failed: USN " + normalizedUsn + " not found");
        }
    }

    public void displayAllStudents() {
        System.out.println("\n--- All Registered Students ---");
        if (studentList.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("-------------------------------\n");
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        PlacementPortal portal = new PlacementPortal();

        portal.registerStudent("1RV21CS001", "Aarav Sharma", "CSE", 8.95);
        portal.registerStudent("1RV21IS014", "Diya Nair", "ISE", 9.20);
        portal.registerStudent("1RV21EC042", "Rohan Kulkarni", "ECE", 8.10);
        portal.registerStudent("1RV21CS001", "Duplicate Entry", "CSE", 7.50); 

   
        portal.displayAllStudents();
        portal.searchByUsn("1RV21IS014");
        portal.searchByUsn("1RV21ME099"); 

        System.out.println();
        portal.removeStudent("1RV21EC042");

    
        portal.displayAllStudents();
        System.out.println("Name:Ananya J Bhat");
        System.out.println("USN:1WA25CS034");
    }
}
