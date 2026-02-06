public class classEmployee {
    String name;
    double salary;
    public classEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setSalary(double salary) {}

    @Override
    public String toString() {
        return "classEmployee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

}