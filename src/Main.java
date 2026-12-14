public class Main {
    public static void main(String[] args) {
        System.out.println("=== Part 1: Student Objects & Course Management ===");

        Student s1 = new Student("Alice Johnson", "S1001", "Big Data Analysis");
        Student s2 = new Student("Bob Smith", "S1002", "Computer Science");
        Student s3 = new Student("Charlie Brown", "S1003", "Software Engineering");
        Student s4 = new Student("Diana Prince", "S1004", "Cybersecurity");
        Student s5 = new Student("Ethan Hunt", "S1005", "Artificial Intelligence");

        s1.updateGPA(3.85);
        s1.addCredits(45);

        s2.updateGPA(3.20);
        s2.addCredits(38);

        s3.updateGPA(3.65);
        s3.addCredits(52);

        s4.updateGPA(3.95);
        s4.addCredits(60);

        s5.updateGPA(2.90);
        s5.addCredits(30);

        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());
        System.out.println(s4.toString());
        System.out.println(s5.toString());

        Course oopCourse = new Course("Object-Oriented Programming", "Dr. Alan Turing", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);

        System.out.println("\nCourse Summary:");
        System.out.println(oopCourse.toString());
        System.out.println("Course Average GPA: " + String.format("%.2f", oopCourse.courseAverageGPA()));
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== Part 2: Student Array Processing ===");
        Student[] studentArray = {s1, s2, s3, s4, s5};

        Student topStudent = getTopStudent(studentArray);
        int honorsCount = countHonors(studentArray);
        int totalEarnedCredits = totalCredits(studentArray);

        System.out.println("Top GPA Student: " + (topStudent != null ? topStudent.toString() : "None"));
        System.out.println("Total Honors Students (GPA >= 3.5): " + honorsCount);
        System.out.println("Total Credits Earned by All Students: " + totalEarnedCredits);
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }
}