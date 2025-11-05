
class Student {
    String name;
    int rollNo;

    // Constructor
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

// Derived class: BcaStudent inherits from Student
class BcaStudent extends Student {
    int semester;

    // Constructor
    BcaStudent(String name, int rollNo, int semester) {
        super(name, rollNo);
        this.semester = semester;
    }

    // Display details method
    void displayDetails() {
        System.out.println("Name: " + name + " | Roll No: " + rollNo + " | Semester: " + semester);
    }
}

// Main class
public class Q1_CoreJava {
    public static void main(String[] args) {


        
        BcaStudent[] student = new BcaStudent[3];

        // Step 2: Initialize objects
        student[0] = new BcaStudent("Vishal", 101, 1);
        student[1] = new BcaStudent("Kartik", 102, 2);
        student[2] = new BcaStudent("Vijay", 103, 3);

        // Step 3: Print all student details using a for loop
        System.out.println("---- Student Details ----");
        for (int i = 0; i < student.length; i++) {
            student[i].displayDetails();
            }

        // Step 4: Exception Handling Example
        System.out.println("\n---- Exception Handling Demonstration ----");

        try {
            // Intentionally accessing invalid index to trigger exception
            System.out.println("Trying to access an invalid student record...");
            System.out.println(student[3].name); // invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("⚠️ Exception caught: Tried to access an invalid array index!");
        }

        // Optional: NumberFormatException demo
        try {
            System.out.println("\nTrying to convert invalid number format...");
            String invalidNumber = "ABC123";
            int number = Integer.parseInt(invalidNumber); // throws NumberFormatException
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Exception caught: Invalid number format!");
        }

        // Step 5: End
        System.out.println("\n✅ Program executed successfully without crashing!");
        
    }
}
