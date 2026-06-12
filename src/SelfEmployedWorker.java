public class SelfEmployedWorker extends Worker {
   
    private int pIva;

    public SelfEmployedWorker(String name, String surname, int pIva) {
        super(name, surname);
        this.pIva = pIva;
    }

    public int getpIva() {
        return pIva;
    }

    public void setpIva(int pIva) {
        this.pIva = pIva;
    }

    
    public void info(){
        System.out.println("Ciao a tutti mi chiamo " + getName() + " " + getSurname() + " sono un lavoratore autonomo e la mia p.Iva è: " + pIva);
    }
}
