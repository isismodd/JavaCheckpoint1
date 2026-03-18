import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Estagiario")
public class FuncionarioEstagiario extends Funcionario {

    private final int HORAS_ESTAGIO = 6;

    @Override
    public void calculaSalario() {
        // O cálculo do estagiário é simplificado: 
        // Valor da hora multiplicado pela carga fixa de 6h
        this.salarioFinal = HORAS_ESTAGIO * getValorHora();
    }

    @Override
    public void mostraInfoFuncionario() {
        // Garante que o salário está atualizado antes de mostrar
        calculaSalario();

        System.out.println("--- Dados do Estagiário ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Carga Horária Fixa: " + HORAS_ESTAGIO + " horas");
        System.out.println("Valor/Hora: R$ " + getValorHora());
        System.out.println("Bolsa Auxílio Final: R$ " + salarioFinal);
        System.out.println("---------------------------");
    }
}