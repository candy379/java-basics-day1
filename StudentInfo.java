public class StudentInfo {

    public static void main(String[] args) {

        String name1 = "Aarav";
        int age1 = 20;
        int marks1 = 85;
        String name2 = "Arnav";
        int age2 = 21;
        int marks2 = 90;

        String name3 = "Aaryan";
        int age3 = 19;
        int marks3 = 78;

        int totalMarks = marks1 + marks2 + marks3;
        double average = totalMarks / 3.0;

        System.out.println("Student Information System");
        System.out.println("--------------------------");
        System.out.println("Name    Age  Marks");

        System.out.println(name1 + "   " + age1 + "   " + marks1);
        System.out.println(name2 + "   " + age2 + "   " + marks2);
        System.out.println(name3 + "   " + age3 + "   " + marks3);

        System.out.println("--------------------------");
        System.out.println("Average Marks: " + average);
    }

}
