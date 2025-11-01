package Principal;
import Funcionários.Desenvolvedor;
import Funcionários.Estagiario;
import Funcionários.Funcionario;
import Funcionários.Gerente;

import java.util.ArrayList;

public class Principal4 {
        public static void main(String[] args) {
            ArrayList<Funcionario> funcionarios = new ArrayList<>();

            // Adicionando funcionários
            funcionarios.add(new Gerente("Alice", "G001", 8000, 2000));
            funcionarios.add(new Desenvolvedor("Bob", "D001", 5000, "Java", 3));
            funcionarios.add(new Estagiario("Charlie", "E001", 1500));

            // Iterando sobre o ArrayList
            for (Funcionario f : funcionarios) {
                System.out.println("Nome: " + f.getNome());
                System.out.println("Salário: " + f.calcularSalario());
                f.realizarTarefa();
                System.out.println("---------------------------");
            }
        }
}
