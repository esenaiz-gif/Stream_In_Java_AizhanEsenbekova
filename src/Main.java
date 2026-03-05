import java.util.*;
import java.util.stream.Collectors;


public class Main {

    public static void main(String[] args) {

        // task1
        List<Integer> task1 = new ArrayList(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        List<Integer> result1 = task1.stream()

                .filter(n -> n%2 == 0)

                .collect(Collectors.toList());

        System.out.println("TASK 1: \n" + "Even numbers stream: " + result1 + "\n");


        // task 2
        List<String> task2 = Arrays.asList( "Jibek", "Linara", "Kymbat", "Aisuluu");

        List<String> namesUpperCase2 = task2.stream()

                .map( s-> s.toUpperCase() )

                .collect(Collectors.toList());

        System.out.println("TASK 2: \n" + "Uppercase names stream: " + namesUpperCase2 + "\n");


        // task 3
        List<String> task3 = Arrays.asList("Akylai", "Akinai", "Bermet", "Aizhan");

        List<String> namesA = task3.stream()

                .filter( name -> name.startsWith("A")) //names starting with A
                .collect(Collectors.toList());


        long numbr= task3.stream()
                .filter( name -> name.startsWith("A"))
                .count();


        System.out.println("TASK 3:");
        System.out.println("Number of students with the name starting with A:" + numbr + "\n");


        // task 4
        List<Integer> nui = Arrays.asList(10, 12, 3, 14, 5, 2);

        List<Integer> sorted = nui.stream()

                .sorted(Comparator.reverseOrder())

                .collect(Collectors.toList());

        System.out.println("TASK 4: \n" + "Descending order of numbers stream " + sorted + "\n");


        // task 5
        List<Integer> numbers0 = new ArrayList(Arrays.asList(1, 2, 3, 4, 5, 6));
        int maxValue = numbers0.stream()
                .max(Integer::compare).get();
        int minValue = numbers0.stream()
                .min(Integer::compare).get();

        System.out.println("TASK 5:");
        System.out.println("Maximum value: " + maxValue);
        System.out.println("Minimum value: " + minValue);
        System.out.println("\n");

        // task 6
        List<Integer> nums = new ArrayList(Arrays.asList(28, 9, 3, 3, 4, 4));
        List<Integer> uniqueVal = nums.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("TASK 6: \n" + "Unique values stream: " + uniqueVal + "\n");

        // task 7
        List<String> task7 = Arrays.asList("Linara", "Akinai", "Farizat", "Farida");

        String combined = task7.stream()
                .collect(Collectors.joining(", "));

        System.out.println("TASK 7: \n" + "Single comma-separated string: " + combined + "\n");


        List<Student> students = Arrays.asList(
                new Student("Karina", "COMFCI-24", 3.8),
                new Student("Rania", "COMFCI-24", 3.8),
                new Student("Aigul", "MATDAIS-25", 3.9),
                new Student("Elvira", "MATDAIS-25", 3.4),
                new Student("Aisuluu", "COMCEH-25", 3.7)
        );


        // task 8 - Group students by GROUP
        Map <String, List<Student>> groupedStudents = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));

        System.out.println("TASK 8: \n" + groupedStudents + "\n");


        // task 9 - (average GPA)
        double averageGpa = students.stream()
                .collect(Collectors.averagingDouble(Student::getGpa));

        System.out.println("TASK 9:");
        System.out.println("Average GPA: " + averageGpa + "\n");


        // task 10 (TOP 3 students with GPA > 3.5)
        List<Student> firstThree =
                students.stream()
                        .filter(s -> s.getGpa() > 3.5)
                        .limit(3)
                        .collect(Collectors.toList());

        System.out.println("TASK 10:");
        System.out.println("Top 3 students with GPA > 3.5 " + firstThree + "\n");


        // task 11 (students with GPA > 3.5)
        long countStudents =
                students.stream()
                        .filter(s -> s.getGpa() > 3.5)
                        .count();

        System.out.println("TASK 11:");
        System.out.println("Number of students with GPA > 3.5: " + countStudents);
    }
}