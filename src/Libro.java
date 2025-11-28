public class Libro {
    private String titulo;
    private String autor;
    private int anio;

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void mostrarInformacion(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Autort: " + autor);
        System.out.println("Año: " + anio);
    }
}
