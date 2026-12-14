package CalgradeV;

public  class CalgradeV1 {
    private String stdId;
    private String stdName;
    private double stdScore;
    private String stdGrade;

    public CalgradeV1() {
        stdId = "";
        stdName = "";
        stdScore = 0.0;
        stdGrade = "";
    }

    public CalgradeV1(String Id, String Name) {
        stdId = Id;
        stdName = Name;
    }

    public CalgradeV1(String Id, String Name, double Score) {
        stdId = Id;
        stdName = Name;
        stdScore = Score;
    }

    public void setStdId(String stdId){
        this.stdId = stdId;
    }

    public void setStdName(String stdName){
        this.stdName = stdName;
    }

    public void setStdScore(double stdScore){
        this.stdScore = stdScore;
    }

    public String getStdId(){
        return stdId;
    }

    public String getStdName(){
        return stdName;
    }

    public double getStdScore(){
        return stdScore;
    }

    public String getStdGrade(){
        return stdGrade;
    }

    public void calculateGrade5() {
        if (stdScore >= 80) {
            stdGrade = "A" ;
        }else if (stdScore >= 70){
            stdGrade = "B" ;
        }else if (stdScore >= 60){
            stdGrade = "C" ;
        }else if (stdScore >= 50){
            stdGrade = "D" ;
        }else{
            stdGrade = "F" ;
        }
    }

    public void calculateGrade8(double stdScore) {
        if (stdScore >= 80) {
            stdGrade = "A" ;
        }else if (stdScore >= 75){
            stdGrade = "B+" ;
        }else if (stdScore >= 70){
            stdGrade = "B" ;
        }else if (stdScore >= 65){
            stdGrade = "C+" ;
        }else if (stdScore >= 60){
            stdGrade = "C" ;
        }else if (stdScore >= 55){
            stdGrade = "D+" ;
        }else if (stdScore >= 50){
            stdGrade = "D" ;
        }else{
            stdGrade = "F" ;
        }
    }

    public String calculateGrade(double Score) {
        String Grade;
        if (Score >= 80) {
            Grade = "A" ;
        }else if (Score >= 75){
            Grade = "B+" ;
        }else if (Score >= 70){
            Grade = "B" ;
        }else if (Score >= 65){
            Grade = "C+" ;
        }else if (Score >= 60){
            Grade = "C" ;
        }else if (Score >= 55){
            Grade = "D+" ;
        }else if (Score >= 50){
            Grade = "D" ;
        }else{
            Grade = "F" ;
        }
        return Grade;
    }

    public void printGrade(){
        System.out.println("Student ID : " + stdId);
        System.out.println("Student Name : " + stdName);
        System.out.println("Student Score : " + stdScore);
        System.out.println("Student Grade : " + stdGrade);

    }
}