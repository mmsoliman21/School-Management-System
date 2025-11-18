package school.management.system;


import java.util.List;


public class school {

    private List<teacher> Teachers;
    private List<student> Students;
    private static  int  totalMoneyEarned;
    private int totalMoneySpent;



    public school(List<student> students, List<teacher> teachers) {
        this.Students = students;
        this.Teachers = teachers;
        totalMoneyEarned=0;
        totalMoneySpent=0;
    }

    public List<teacher> getTeachers() {
        return Teachers;
    }

    public void addTeacher(teacher teachers) {
        Teachers.add(teachers);
    }

    public List<student> getStudents() {
        return Students;
    }

    public void addStudents(student student) {
        Students.add(student);
    }


    public int getTotalMoneyEarned() {
        return totalMoneyEarned;
    }

    public static void updateTotalMoneyEarned(int MoneyEarned) {
        totalMoneyEarned += MoneyEarned;
    }

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    // Moneyspent is only teachers Salary!!
    public static void updateTotalMoneySpent(int MoneySpent) {
        totalMoneyEarned -= MoneySpent;
    }


}

