import java.util.*;
class Employee{
    private int id;
    private String name;
    private int salary;
    Employee(int id,String name,int salary){
    this.id=id;
    this.name=name;
    this.salary=salary;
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
        if(salary>125000){
            this.salary=salary;
        }else{
            System.out.println("Invalid salary");
        }
    }
    /*void display(){
        System.out.println(name+" "+salary);
    }*/
}
public class Main{
    public static void main(String args[]){
        List <Employee> list=new ArrayList<>();
        list.add(new Employee(1,"surya",125000));
        list.add(new Employee(2,"moon",97000));
        list.add(new Employee(3,"star",96000));
int max=0;
int minSal=list.stream()
.mapToInt(e->e.getSalary())
.min()
.getAsInt();
System.out.println(minSal);
//condition use filter() value extraction use map()/mapToInt()
long grt=list.stream()
.filter(e->e.getSalary()>96500)
.count();
System.out.println(grt);

list.stream()
.filter(e->e.getSalary()>96500)
.forEach(e->System.out.println(e.getName()));

       /* for(Employee e:list){
            if(e.getSalary()>max)
            max=e.getSalary();
            System.out.println(e.getName()+" "+e.getSalary());
        }
         System.out.println(max);*/

         /*int maxsal=list.stream()
         .mapToInt(e->e.getSalary())
         .max()
         .getAsInt();
          System.out.println(maxsal);*/
    //Employee e1=new Employee(1,"Raman",175000);
   // Employee e2=new Employee(2,"Shark",125000);
  //  e1.display();
  //e1.setSalary(145000);
  //e1.setSalary(95000);
   // System.out.println(e1.getSalary());
    // System.out.println(e2.salary);
    }
}