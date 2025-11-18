package school.management.system;


public class teacher {
    private int id;
    private String name;
    private int salary;
    private int salaryEarned;


    public teacher(int id, String name, int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.salaryEarned=0;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getSalary(){
        return salary;
    }


    public void setSalary(int salary){
        this.salary=salary;
    }

    public void receiveSalary(int salary){
        salaryEarned+=salary;
        school.updateTotalMoneySpent(salary);

    }

    public String toString(){
        return "Name of the Teacher: " + name + ". Total Salary: " + salaryEarned +"€.";
    }

}
