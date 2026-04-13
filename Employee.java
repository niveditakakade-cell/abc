class  Employee {
double salary;
String name;
    Employee(string name,double salary){
      this.name=namel;
      this.salary=salary;
}
   double calculatesalary(){
    return salary; 
   } 
}
class permanentEmployee extends  Employee{
    double bonous;

    permanentEmployee(string name,double salary,double bonous) {
        super(name);
        this.bonous=bonous;
        }

    double calculatesalary(){
     return bonous;
    }
    
}

class contractEmployee extract Employee{
    int hourswork;
    double hoursrate;

  contractEmployee(string name,double salary,hours rate,int hourswork) {
    super(name);
    this.hoursrate;
    this.hourswork;
  }
    double calculatesalary(){
       salary= hoursrate*hourswork;
       return salary;
    }
        
}
public class Main{
 public static void main(String[] arg){
    
   Employee e1:new permanentEmployee(ram,10000,500);
   Employee e2:new Employee.contractEmployee(sham,15000,150,20);

    System.out.println("permanentEmployee salary:"+ e1.calculatesalary());
    System.out.println("contractEmployee salary:"+ e2.calculatesalary());
    
 }
}
  