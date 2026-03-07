import java.util.*;

public class Main{
     static HashMap<String, HashSet<String>> prereqs = new HashMap<>();
     static HashMap<String, HashSet<String>> completed = new HashMap<>();
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Course enrollment");
        while (true){
            String function = scan.nextLine();
            String[] commandSplit = function.split("\\s+");
            String commandFunction = commandSplit[0].toUpperCase();
            int times = 0;
            long sum =0;
            switch (commandFunction) {
                case "HELP":
                    help();
                    break;

                case "ADD_COURSE":
                    if (commandSplit.length != 2) {
                        System.out.println("Invalid arguments for command, try again");
                        continue;
                    }
                    addCourse(commandSplit[1]);
                    break;

                case "ADD_PREREQ":
                    if (commandSplit.length != 3) {
                        System.out.println("Invalid arguments for command, try again");
                        continue;
                    }
                    addPrereq(commandSplit[1], commandSplit[2]);
                    break;

                case "PREREQS":
                    if (commandSplit.length != 2) {
                        System.out.println("Invalid arguments for command, try again");
                        continue;
                    }
                    displayPrereqs(commandSplit[1]);
                    System.out.println();
                    break;

                case "COMPLETE":
                    if (commandSplit.length != 3) {
                        System.out.println("Invalid arguments for command, try again");
                        continue;
                    }
                    completeCourse(commandSplit[1], commandSplit[2]);
                    break;

                case "DONE":
                    if (commandSplit.length != 2) {
                        System.out.println("Invalid arguments for command, try again");
                        continue;
                    }
                    displayCompleted(commandSplit[1]);
                    break;

                case "CAN_TAKE":
                    times+=1;
                    long start = System.nanoTime();
                    if (commandSplit.length != 3) {
                        System.out.println("Invalid arguments for command, try again");
                        continue;
                    }
                    canTake(commandSplit[1], commandSplit[2]);
                    long end = System.nanoTime();
                    sum += (end-start);
                    long average = sum/times;
                    System.out.println("Command took (average time): " + average +" nanoseconds");
                    break;

                case "EXIT":
                    System.out.println("Goodbye");
                    return;

                default:
                    System.out.println("Wrong command");
                    break;
            }
        }
    }

    //1. Help command
    static void help(){
        System.out.println("""
                1.\tHELP
                2.\tADD_COURSE <C>
                3.\tADD_PREREQ <C> <P>
                4.\tPREREQS <C>
                5.\tCOMPLETE <student> <C>
                6.\tDONE <student>
                7.\tCAN_TAKE <student> <C>
                8.\tEXIT
                """);
    }

    //2. adding course
    static void addCourse(String course){
        prereqs.putIfAbsent(course, new HashSet<>());
        System.out.println("Added course " + course);
    }

    //3. Adding prereqs
    private static void addPrereq(String course, String prereqCourse) {

        //if the course name and prereq name are same
        if (course.equals(prereqCourse)) {
            System.out.println("A course cannot be its own prerequisite");
            return;
        }

        prereqs.putIfAbsent(course, new HashSet<>());
        prereqs.putIfAbsent(prereqCourse, new HashSet<>());
        prereqs.get(course).add(prereqCourse);
        System.out.printf("Added prereq: %s -> %s", course, prereqCourse+"\n");

        //Optional cycle warning
        if (prereqs.get(prereqCourse).contains(course)) {
            System.out.println("Warning: Potential cycle");
        }
    }

    //4. prereq displaying
    private static void displayPrereqs(String course) {
        if (!prereqs.containsKey(course)) {
            System.out.println("Course not found");
            return;
        }

        System.out.printf("Prereqs for %s: %s",course , prereqs.get(course)+"\n");
    }

    //5. Adding course to a new hash map with completed courses
    private static void completeCourse(String student, String course) {
        completed.putIfAbsent(student, new HashSet<>());
        completed.get(student).add(course);
        System.out.println(student+ " completed "+course);
    }

    //6. displaying all completed courses
    private static void displayCompleted(String student) {
        if (!completed.containsKey(student)) {
            System.out.println("No record");
            return;
        }

        System.out.println(completed.get(student));
    }

    //7. Checking can student take the course
    private static void canTake(String student, String course) {
        //If course has no prereqs or unknown
        if (!prereqs.containsKey(course) || prereqs.get(course).isEmpty()) {
            System.out.println("YES");
            return;
        }

        HashSet<String> studentCourses = completed.getOrDefault(student, new HashSet<>());
        HashSet<String> needed = prereqs.get(course);

        for (String p : needed) {
            if (!studentCourses.contains(p)) {
                System.out.println("NO");
                return;
            }
        }

        System.out.println("YES");
    }
}