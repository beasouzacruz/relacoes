package RelacoesEntreClasses;

public class Empresa {
	private String nome;
	private Departamento departamento;

	public Empresa(String nome, Departamento departamento) {
		this.nome = nome;
		this.departamento = departamento;
	}

	public String getNome() {
		return nome;
	}

	public Departamento getDepartamento() {
		return departamento;
	}

	public void mostrarInfo() {
		System.out.println("Empresa: " + nome);
		System.out.println("Departamento: " + departamento.getNome());
	}
}
