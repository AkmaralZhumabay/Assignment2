public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Aruna Bekbolat", "252101", "CS");
        students[1] = new Student("Zhandos Symat", "252102", "IT");
        students[2] = new Student("Erkenaz Maratkyzy", "252103", "CS");
        students[3] = new Student("Zeine Kaibarbek", "252104", "SE");
        students[4] = new Student("Sanzhar Baktiyar", "252105", "CS");

        students[0].updateGPA(3.8);
        students[0].addCredits(30);

        students[1].updateGPA(3.2);
        students[1].addCredits(25);

        students[2].updateGPA(3.9);
        students[2].addCredits(40);

        students[3].updateGPA(2.9);
        students[3].addCredits(20);

        students[4].updateGPA(3.6);
        students[4].addCredits(35);

        for (Student s : students) {
            System.out.println(s);
        }

        Course course = new Course("OOP Java", "Pr. Smagul", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nAverage GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        System.out.println("\nTop GPA student: " + getTopStudent(students));
        System.out.println("Honors students count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (Student s : arr) {
            if (s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (Student s : arr) {
            sum += s.getCredits();
        }
        return sum;
    }
}
