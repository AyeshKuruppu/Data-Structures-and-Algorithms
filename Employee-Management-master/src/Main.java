//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Company company = new Company(5);
        company.insert("Ann",20,100000);
        company.insert("John",25,200000);
        company.insert("Ravi",30,500000);

        company.search("Ann");
        company.display();

        company.remove("Ravi");
        company.display();
    }
}