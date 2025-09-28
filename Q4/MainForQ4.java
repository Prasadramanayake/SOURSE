package LW03.Q4;

public class MainForQ4 {
    public static void main(String[] args) {

        Course course=new Course();
        Lecturer lecturer=new Lecturer();
        Student student=new Student();

        course.setLecturer(lecturer);
        course.setCourseCode("ET1002");
        course.setCourseName("Automation");

        lecturer.setLecturerName("Dr.shehan");
        lecturer.setCourseTeaching("OOP");

        student.setStudentName("Prasad");
        student.setDegreeName("Engineering Technology");
        student.setCourseFollowing(course.getCourseName());


        System.out.println("Course name: " + course.getCourseName());
        System.out.println("Course code: " + course.getCourseCode());
        System.out.println("Lecturer name: " + course.getLecturer().getLecturerName());
        System.out.println("Student name: " + student.getStudentName());
        System.out.println("Student degree: " + student.getDegreeName());
        System.out.println("Student following: " + student.getCourseFollowing());


    }
}
