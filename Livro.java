package RelacoesEntreClasses;

public class Livro {
	private String titulo;
	private Autor autor;

	public Livro(String titulo, Autor autor) {
		this.titulo = titulo;
		this.autor = autor;
	}

	public String getTitulo() {
		return titulo;
	}

	public Autor getAutor() {
		return autor;
	}

	public void mostrarInfo() {
		System.out.println("Título: " + titulo);
		System.out.println("Autor: " + autor.getNome());
	}
}
