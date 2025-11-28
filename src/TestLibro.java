//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestLibro {
    public static void main(String[] args){
        Libro libro1 = new Libro();
        libro1.setTitulo("Titulo 1");
        libro1.setAutor("Autor 1");
        libro1.setAnio(2001);

        libro1.mostrarInformacion();
        System.out.println("-----------------------------");

        System.out.println("Información objeto libro1");
        System.out.println("Titulo " + libro1.getTitulo());
        System.out.println("Autor " + libro1.getAutor());
        System.out.println("Año " + libro1.getAnio());
    }
}