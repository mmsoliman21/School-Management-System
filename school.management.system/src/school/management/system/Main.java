package school.management.system;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args){

        teacher Marc = new teacher(1,"Marc",500);
        teacher Mueller = new teacher(2, "Mueller", 600);
        teacher Kathrin = new teacher(3,"Kathrin",575);
        teacher Steffi = new teacher(4,"Steffi",625);

        List<teacher> teacherList =new ArrayList<>();
        teacherList.add(Marc);
        teacherList.add(Mueller);
        teacherList.add(Kathrin);
        teacherList.add(Steffi);

        student Max = new student(1000,"Max Scholz",10);
        student Nile = new student(1002,"Nile Buchner",4);
        student Matheo = new student(1003, "Matheo Juste", 7);
        student Paolo = new student(1004, "Paolo Jens", 9);

        List<student> studentList = new ArrayList<>();
        studentList.add(Max);
        studentList.add(Nile);
        studentList.add(Matheo);
        studentList.add(Paolo);

        school EMS = new school(studentList, teacherList);
        Max.payFees(5000);
        Nile.payFees(5000);
        Matheo.payFees(5000);
        Paolo.payFees(3000);
        System.out.println("EMS has earned: "+ EMS.getTotalMoneyEarned()+"€");
        System.out.println("--SALARY--");
        Marc.receiveSalary(Marc.getSalary());
        Mueller.receiveSalary(Mueller.getSalary());
        Kathrin.receiveSalary(Kathrin.getSalary());
        Steffi.receiveSalary(Steffi.getSalary());
        System.out.println("EMS spent salary to " + Marc.getName() + ", "+Mueller.getName()+", "+Kathrin.getName()+
                "and "+Steffi.getName()+ ". Ems has right now " + EMS.getTotalMoneyEarned()+"€");


        System.out.println(Paolo);
        System.out.println(Kathrin);

    }
}
