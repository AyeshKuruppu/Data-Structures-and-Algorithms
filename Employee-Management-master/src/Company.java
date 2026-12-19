public class Company {

    Employee[] empList;
    int empNum;

    Company(int maxSize){
        this.empList = new Employee[maxSize];
        this.empNum = 0;
    }


    public void insert(String employeeName, int age, double salary){
        Employee employee1 = new Employee(employeeName,age,salary);
        empList[empNum] = employee1;
        empNum++;
    }


    public void search(String employeeName){
        int i;
        for(i=0; i<empList.length; i++){
            if(empList[i].employeeName.equals(employeeName)){
                System.out.println(employeeName + " is found");
                break;
            }
        }
        if(i == empNum){
            System.out.println(employeeName + " not found");
        }
    }


    public void remove(String removeEmployeeName) {
        int i;
        for (i = 0; i < empList.length; i++) {
            if (empList[i].employeeName.equals(removeEmployeeName)) {
                System.out.println(removeEmployeeName + " is found");
                break;
            }
        }
        if (i == empNum) {
            System.out.println(removeEmployeeName + " not found");
        } else {
            int j;
            for (j = i; j < empList.length - 1; j++) {
                empList[j] = empList[j + 1];
            }
            empNum--;
        }
    }


    public void display(){
        for(int i=0; i<empNum; i++){
            System.out.println(empList[i].employeeName + " | " + empList[i].age  + " | " + empList[i].salary);

        }
    }
}
