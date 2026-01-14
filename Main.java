import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EnrollmentSystem system = new EnrollmentSystem();
        Scanner sc = new Scanner(System.in);

        Student currentStudent = null;
        int choice;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Display all students");
            System.out.println("2. Select a student by ID");
            System.out.println("3. Display all courses");
            System.out.println("4. Enroll student in a course (by course ID)");
            System.out.println("5. Drop student from a course (by course ID)");
            System.out.println("6. Display selected student's courses");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    system.displayStudents();
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    int sid = sc.nextInt();
                    currentStudent = system.findStudentById(sid);
                    if (currentStudent != null) {
                        System.out.println("Selected student: " + currentStudent.studentName);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    system.displayCourses();
                    break;

                case 4:
                    if (currentStudent == null) {
                        System.out.println("Please select a student first!");
                    } else {
                        System.out.print("Enter course ID: ");
                        String cid = sc.next();
                        Course selectedCourse = system.findCourseById(cid);
                        if (selectedCourse != null) {
                            if (selectedCourse.seatsAvailable()) {
                                selectedCourse.enrollStudent();
                                currentStudent.addCourse(selectedCourse);
                                System.out.println(currentStudent.studentName + " enrolled in " + selectedCourse.getCourseName());
                            } else {
                                System.out.println("No seats available in " + selectedCourse.getCourseName());
                            }
                        } else {
                            System.out.println("Course not found!");
                        }
                    }
                    break;

                case 5:
                    if (currentStudent == null) {
                        System.out.println("Please select a student first!");
                    } else {
                        System.out.print("Enter course ID: ");
                        String cid = sc.next();
                        Course selectedCourse = system.findCourseById(cid);
                        if (selectedCourse != null) {
                            boolean removed = currentStudent.removeCourse(selectedCourse);
                            if (removed) {
                                selectedCourse.dropStudent();
                                System.out.println(currentStudent.studentName + " dropped " + selectedCourse.getCourseName());
                            } else {
                                System.out.println(currentStudent.studentName + " is not enrolled in " + selectedCourse.getCourseName());
                            }
                        } else {
                            System.out.println("Course not found!");
                        }
                    }
                    break;

                case 6:
                    if (currentStudent == null) {
                        System.out.println("Please select a student first!");
                    } else {
                        currentStudent.displayCourses();
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 7);

        sc.close();
    }
}