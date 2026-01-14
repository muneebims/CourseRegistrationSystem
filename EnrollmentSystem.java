public class EnrollmentSystem {
    Course course [];
    int courseCount;
    Student[] students;
    int studentCount;
    EnrollmentSystem(){
        course=new Course[10];
        courseCount=0;
        course[courseCount++] = new Course("CS101", "Data Structures", 3, 50);
        course[courseCount++] = new Course("CS102", "DataBase Management Systems", 2, 20);
        course[courseCount++] = new Course("CS103", "Linear Algebra", 2, 40);
    
        students = new Student[10];
        studentCount = 0;
        students[studentCount++] = new Student("Ali", 101);
        students[studentCount++] = new Student("Sara", 102);
        students[studentCount++] = new Student("Ahmed", 103);

    }
    public void displayCourses(){
        System.out.println("Available Courses :");
        for(int i=0;i<courseCount;i++){
             System.out.println(
            course[i].getCourseId() + " - " +
            course[i].getCourseName() +
            " | Credits: " + course[i].getCreditHours() +
            " | Seats: " + course[i].getEnrolledSeats() + "/" +
            course[i].getTotalSeats()
            );
        }
    }
    boolean seatsAvailable(int index) {
    return course[index].seatsAvailable();
    }
    public boolean enrollStudentInCourse(Student s, int courseIndex) {
    if (course[courseIndex].seatsAvailable()) {
        course[courseIndex].enrollStudent();
        s.addCourse(course[courseIndex]);
        System.out.println(s.studentName + " enrolled in " + course[courseIndex].getCourseName());
        return true;
    } else {
        System.out.println("No seats available in " + course[courseIndex].getCourseName());
        return false;
    }
}
    public boolean dropStudentFromCourse(Student s, int courseIndex){
        Student.Node temp = s.head;
    Student.Node prev = null;
    while (temp != null) {
        if (temp.course == course[courseIndex]) {
            if (prev == null) {
                s.head = temp.Next;
            } else {
                prev.Next = temp.Next;
            }

            course[courseIndex].dropStudent();
            System.out.println(s.studentName + " dropped " + course[courseIndex].getCourseName());
            return true;
        }
            prev = temp;
            temp = temp.Next;
    }
            System.out.println(s.studentName + " is not enrolled in " + course[courseIndex].getCourseName());
            return false;

    }
    public void displayStudents() {
    System.out.println("Available Students:");
    for (int i = 0; i < studentCount; i++) {
        System.out.println(students[i].studentId + " - " + students[i].studentName);
    }
}
public Student findStudentById(int id) {
    for (int i = 0; i < studentCount; i++) {
        if (students[i].studentId == id) {
            return students[i];
        }
    }
    return null; 
}
//
public Course findCourseById(String id) {
    for (int i = 0; i < courseCount; i++) {
        if (course[i].getCourseId().equals(id)) {
            return course[i];
        }
    }
    return null; 
}
    


}
