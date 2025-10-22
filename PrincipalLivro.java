package RelacoesEntreClasses;

public class PrincipalLivro {
	public static void main(String[] args) {
		Autor autor1 = new Autor("Machado de Assis");
		Livro livro1 = new Livro("Dom Casmurro", autor1);

		livro1.mostrarInfo();
	}
}
