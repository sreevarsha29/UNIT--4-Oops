import java.util.*;

public class CourseSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> courseList = new ArrayList<>();
        HashMap<Integer, String> studentList = new HashMap<>();

        int choice;

        while (true) {

            System.out.println("\nCourse Registration System");
            System.out.println("1 Add Course");
            System.out.println("2 View Courses");
            System.out.println("3 Register Student");
            System.out.println("4 Drop Course");
            System.out.println("5 Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Course Name: ");
                String course = sc.nextLine();

                courseList.add(course);

                System.out.println("Course Added");
            }

            else if (choice == 2) {

                System.out.println("\nCourses:");

                for (String c : courseList) {

                    System.out.println(c);
                }
            }

            else if (choice == 3) {

                try {

                    System.out.print("Enter Course ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    studentList.put(id, name);

                    System.out.println("Student Registered");

                } catch (Exception e) {

                    System.out.println("Registration Error");
                    sc.nextLine();
                }
            }

            else if (choice == 4) {

                System.out.print("Enter Course ID: ");
                int id = sc.nextInt();

                if (studentList.containsKey(id)) {

                    studentList.remove(id);
                    System.out.println("Course Dropped");

                } else {

                    System.out.println("Student not found");
                }
            }

            else if (choice == 5) {

                System.out.println("Exit");
                break;
            }

            else {

                System.out.println("Invalid Choice");
            }
        }
    }
}