package CalgradeV;

public class CalGradeV2 {
    private String stdId;
    private String stdName;
    private double stdScore;
    private String stdGrade;
    private double stdClass;
    private double stdHomework;
    private double stdSubtest;
    private double stdAssign;
    private double stdMidterm;
    private double stdFinal;

    public CalgradeV2() {
        stdId = "";
        stdName = "";
        stdScore = 0.0;
        stdClass = 0.0;
        stdHomework = 0.0;
        stdSubtest = 0.0;
        stdAssign = 0.0;
        stdMidterm = 0.0;
        stdFinal = 0.0;
        stdGrade = "";
    }

    public CalGradeV2(String Id , String Name){
        stdId = "Id";
        stdName = "Name";
        stdScore = 0.0;
        stdClass = 0.0;
        stdHomework = 0.0;
        stdSubtest = 0.0;
        stdAssign = 0.0;
        stdMidterm = 0.0;
        stdFinal = 0.0;
        stdGrade = "";
    }

    // public String calculateGrade(double stdScore){

    // }

    public void printGrade(){
        System.out.print("Student ID : " + stdId);
        System.out.print("Student Name : " + stdName);
        System.out.print("Student Classroom Score : " + stdClass);
        System.out.print("Student Homework Score : " + stdId);
        System.out.print("Student Subtest Score : " + stdId);
        System.out.print("Student Assignment Score : " + stdId);
        System.out.print("Student Midterm Score : " + stdId);
        System.out.print("Student Final Score : " + stdId);
        System.out.print("Student Total Score : " + stdId);
        System.out.print("Student Grade : " + stdId);
    }

    public void totalScore(){
        stdScore = stdClass + stdHomework + stdSubtest + stdAssign + stdMidterm + stdFinal;
    }
}
