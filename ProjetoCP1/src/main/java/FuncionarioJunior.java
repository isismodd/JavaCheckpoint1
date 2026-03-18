import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Junior")
public class FuncionarioJunior extends Funcionario {

    // Bônus fixo menor que o do Sênior para incentivo
    private Double bonusExperiencia = 50.0;
    private final int HORAS_PADRAO = 8;

    @Override
    public void calculaSalario() {
        // Cálculo base: Horas trabalhadas (padrão 8h) * Valor da Hora
        double salarioBase = HORAS_PADRAO * getValorHora();

        // O Júnior recebe um bônus fixo se completar a jornada do dia
        // Ou você pode manter a lógica de horas totais do mês:
        this.salarioFinal = salarioBase + bonusExperiencia;
    }

    @Override
    public void mostraInfoFuncionario() {
        // Atualiza o cálculo
        calculaSalario();

        System.out.println("--- Dados do Funcionário Júnior ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Carga Horária: " + HORAS_PADRAO + " horas");
        System.out.println("Valor/Hora: R$ " + getValorHora());
        System.out.println("Bônus de Experiência: R$ " + bonusExperiencia);
        System.out.println("Salário Final: R$ " + salarioFinal);
        System.out.println("------------------------------------");
    }
}
