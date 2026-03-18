import anotacoes.Coluna;
import anotacoes.Descricao;

import java.lang.reflect.Field;

public class TabelaFuncionario {

    public static String gerarSelect(Class<?> clazz) {
        if (clazz.isAnnotationPresent(Descricao.class)) {
            Descricao tabela = clazz.getAnnotation(Descricao.class);

            StringBuilder sql = new StringBuilder("SELECT ");

            Field[] campos = clazz.getDeclaredFields();

            for (int i = 0; i < campos.length; i++) {
                if (campos[i].isAnnotationPresent(Coluna.class)) {
                    Coluna coluna = campos[i].getAnnotation(Coluna.class);
                    sql.append(coluna.nome());

                    if (i < campos.length - 1) {
                        sql.append(", ");
                    }
                }
            }

            sql.append(" FROM ").append(tabela.descricao());

            return sql.toString();
        }

        return null;
    }
}