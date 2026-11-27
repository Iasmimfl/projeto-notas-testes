package br.edu.ifpi;

/** Exemplo didático: o chamador deve fornecer uma nota finita entre 0 e 10. */
public class ResultadoAluno {
    public String classificar(double nota) {
        if (nota >= 7.0) {
            return "Aprovado";
        }
        return "Reprovado";
    }
    public double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2.0;
    }

    public String classificarDesempenho(double media) {
        if (media < 5.0) {
            return "Insuficiente";
        } else if (media < 7.0) {
            return "Regular";
        } else if (media < 9.0) {
            return "Bom";
        } else {
            return "Excelente";
        }
    }

    public boolean verificarAprovacao(double media, double frequencia, boolean atividadesEntregues) {
        return media >= 7.0 && frequencia >= 75.0 && atividadesEntregues;
    }
}
