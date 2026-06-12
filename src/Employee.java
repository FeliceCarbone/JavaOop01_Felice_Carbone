public class Employee extends Worker {
    
    private int salary;

    
    public Employee(String name, String surname, int salary) {
        super(name, surname);
        this.salary = salary;
    }

    
    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    
    
    public void info(){
        System.out.println("Ciao a tutti sono: " + getName() + ' ' + getSurname() + " sono un dipendente e il mio stipendio è di: " + salary + " euro al mese");
    }
}