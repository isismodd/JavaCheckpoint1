import anotacoes.Coluna;
import anotacoes.Descricao;
import jakarta.persistence.*;

@Descricao(descricao = "TAB_FUNCIONARIO")
@Entity
@Table(name = "Funcionario")

public class Funcionario {
    @Id
    @GeneratedValue
    @Column

    // - O nome, as horas trabalhadas e o valor pago por horas trabalhadas;
    @Coluna(nome = "ID")
    private Long id;

    @Coluna(nome = "NOME")
    String nome;

    @Coluna(nome = "Horas_Trabalho")
    Integer horasDeTrabalho;

    @Coluna(nome = "Valor_Hora")
    Double valorHora;

    @Coluna(nome = "Salario_Final")
    Double salarioFinal;

//- Implementar métodos para:
//- Calcular e retornar o salário final de um funcionário(a);
//- Mostrar as informações detalhadas do(a) funcionário(a).


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getHorasDeTrabalho() {
        return horasDeTrabalho;
    }

    public void setHorasDeTrabalho(Integer horasDeTrabalho) {
        this.horasDeTrabalho = horasDeTrabalho;
    }

    public Double getValorHora() {
        return valorHora;
    }

    public void setValorHora(Double valorHora) {
        this.valorHora = valorHora;
    }

    public void calculaSalario (){
        salarioFinal = (horasDeTrabalho*valorHora);
    }

    public void mostraInfoFuncionario(){
        calculaSalario();
        System.out.println("Nome: " + nome + "\n Horas de trabalho: " + horasDeTrabalho + "\nValor por hora trabalhada: " + valorHora + "\nSalario total: " + salarioFinal);
    }
}
