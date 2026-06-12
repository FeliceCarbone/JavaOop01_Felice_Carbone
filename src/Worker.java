public class Worker {
    // 1. Attributi
    private String name;
    private String surname;

    
    public Worker(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    
    public void info(){
        System.out.println("Ciao a tutti mi chiamo: " + name +" " + surname);
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;
        Worker worker = (Worker) obj;
        return name.equals(worker.name) && surname.equals(worker.surname);
    }
}
