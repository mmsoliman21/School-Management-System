package school.management.system;

/*
* This class is responsible for keeping the track of students
* fees, id, name, grade and fees paid
* */

public class student {
    private int id;
    private String name;
    private int grade;
    private int feesPaid; // will be updated
    private int feesTotal; //has not being changed

    public student(int id, String name, int grade){
        feesPaid=0;
        this.feesTotal=30000;
        this.id = id;
        this.name=name;
        this.grade=grade;
    }

    public void setGrade(int grade){
        this.grade=grade;
    }

    public void payFees(int fees){
        feesPaid += fees;
        school.updateTotalMoneyEarned(feesPaid);
    }

    // Get
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getGrade(){
        return grade;
    }

    public int getFeesPaid(){
        return feesPaid;
    }

    public int getFeesTotal(){
        return feesTotal;
    }

    public int getRemainingFees(){
       return feesTotal - feesPaid;
    }

    public String toString(){
        return "Student's name: " +name+ " Total fees paid so far " +feesPaid+ "€.";
    }


}
