public class Course{
    private String courseId;
    private String courseName;
    private int creditHours;
    private int totalSeats;
    private int enrolledSeats;
    Course(String courseId, String courseName, int creditHours, int totalSeats) {
    this.courseId = courseId;
    this.courseName = courseName;
    this.creditHours = creditHours;
    this.totalSeats = totalSeats;
    this.enrolledSeats = 0;
}
public String getCourseId(){
    return courseId;
}
public String getCourseName(){
    return courseName;
}

public int getCreditHours(){
    return creditHours;
}
public int getTotalSeats(){
    return totalSeats;
}
public int getEnrolledSeats(){
    return enrolledSeats;
}
public void setCourseName(String courseName){
    this.courseName=courseName;
}
public void setCreditHours(int creditHours){
    this.creditHours=creditHours;
}
public void settotalSeats(int totalSeats){
    this.totalSeats=totalSeats;
}
public boolean enrollStudent(){
    if(getEnrolledSeats()<getTotalSeats()){
        enrolledSeats++;
        return true;
    }
    return false;
}
public boolean dropStudent() {
    if (enrolledSeats > 0) {
        enrolledSeats--;
        return true;
    }
    return false;
}
public boolean seatsAvailable() {
    return enrolledSeats < totalSeats;
}


}