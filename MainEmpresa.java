package relacoes;

public class MainEmpresa {
	public static void main(String[] args) {
		Departamento dep = new Departamento("Recursos Humanos");
		Empresa emp = new Empresa("HyperX", dep);
		System.out.println("Departamento : " + dep.getNome() + "\nEmpresa : " + emp.getNome());

	}
}