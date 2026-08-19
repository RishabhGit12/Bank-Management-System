class Pgm1{
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.input(1234,"ABC",30000,"ABC@gmail.com");

        e1.display();
    }
}

class Employee{
    int id;
    String name;
    int salary;
    String email;

    void input(int id, String name, int salary, String email){
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.email = email;
    }

    void display(){
        System.out.println(id);
        System.out.println(name);
        System.out.println(salary);
        System.out.println(email);
    }
}