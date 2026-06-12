public class App {
    public static void main(String[] args) throws Exception {
        SelfEmployedWorker antonio = new SelfEmployedWorker("Antonio", "Verdi", 12356789);
        antonio.info();

        Employee luca = new Employee("Luca", "Rossi", 1400);
        luca.info();

        Worker paolo = new Worker("Paolo", "Rossi");
        Worker paolo2 = new Worker("Paolo", "Rossi");
        System.out.println(paolo.equals(paolo2));
    }
}