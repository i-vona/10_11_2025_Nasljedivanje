public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Ivan", "Ivic", 23, "Musko", 5);
        Student student2 = new Student("Petra", "Petrovic", 22, "Zensko", 4);

        Profesor profesor1 = new Profesor("Mia", "Maric", 35, "Zensko", "Marketing ");
        Profesor profesor2 = new Profesor("Luka", "Lukic", 39, "Musko", "Algoritmi ");


        System.out.println(student1.predstavljanje());
        student1.dohvatiOpisUloge();

        System.out.println(student2.predstavljanje());
        student2.dohvatiOpisUloge();

        System.out.println(profesor1.predstavljanje());
        profesor1.dohvatiOpisUloge();

        System.out.println(profesor2.predstavljanje());
        profesor2.dohvatiOpisUloge();
    }
}