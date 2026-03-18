import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Senior")


public class FuncionarioSenior extends Funcionario{

    private Double valorBonus = 100.0;

    @Override
    public void calculaSalario() {
        // Cálculo base: horas * valor
        double salarioBase = getHorasDeTrabalho() * getValorHora();

        // Bônus: 1 bônus para cada 15 horas completas
        int quantidadeDeBonus = getHorasDeTrabalho() / 15;
        double totalBonus = quantidadeDeBonus * valorBonus;

        this.salarioFinal = salarioBase + totalBonus;
    }

    @Override
    public void mostraInfoFuncionario() {
        // Chamamos o cálculo atualizado
        calculaSalario();

        System.out.println("--- Dados do Funcionário Sênior ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Horas Trabalhadas: " + getHorasDeTrabalho());
        System.out.println("Valor/Hora: R$ " + getValorHora());
        System.out.println("Bônus Acumulado (15h/ciclo): R$ " + (getHorasDeTrabalho() / 15 * valorBonus));
        System.out.println("Salário Final com Bônus: R$ " + salarioFinal);
        System.out.println("-----------------------------------");
    }
}
