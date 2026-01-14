public class Student {
    
    String studentName;
    int studentId;
    Node head;
    class Node {
        Course course;
        Node Next;
        Node(Course course){
            this.course=course;
            this.Next=null;
        }
    }
    Student(String studentName, int studentId){
         this.studentName = studentName;
        this.studentId = studentId;
        this.head = null;
    }
    public void addCourse(Course c){
        Node newNode= new  Node(c);
        if(head==null){
             head=newNode;           
        }else{
            Node currNode= head;
            while(currNode.Next!= null){
                    currNode=currNode.Next;
            }
            currNode.Next=newNode;
        }
    }
    public void displayCourses() {
    if (head == null) {
        System.out.println(studentName + " has not enrolled in any courses.");
    } else {
        System.out.println(studentName + " enrolled courses:");
        Node temp = head;
        while (temp != null) {
            System.out.println(
                temp.course.getCourseId() + " - " +
                temp.course.getCourseName() +
                " | Credits: " + temp.course.getCreditHours() +
                " | Seats: " + temp.course.getEnrolledSeats() + "/" +
                temp.course.getTotalSeats()
            );
            temp = temp.Next;
        }
    }
}
public boolean removeCourse(Course c) {
    if (head == null) {
        return false;
    }
    if (head.course == c) {
        head = head.Next;
        return true;
    }
    Node prev = head;
    Node curr = head.Next;
    while (curr != null) {
        if (curr.course == c) {
            prev.Next = curr.Next;
            return true;
        }
        prev = curr;
        curr = curr.Next;
    }
    return false;
}

}
