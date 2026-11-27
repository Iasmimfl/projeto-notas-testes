package br.edu.ifpi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAlunoTest {
    @Test
    void deveAprovarNotaOito() {
        // Arrange: preparar o objeto e a entrada.
        ResultadoAluno aluno = new ResultadoAluno();
        double nota = 8.0;

        // Act: executar o comportamento que queremos verificar.
        String resultado = aluno.classificar(nota);

        // Assert: comparar o resultado esperado com o obtido.
        assertEquals("Aprovado", resultado);
    }

    @Test
    void deveReprovarNotaSeis() {
        ResultadoAluno aluno = new ResultadoAluno();
        String resultado = aluno.classificar(6.0);
        assertEquals("Reprovado", resultado);
    }

    @Test
    void deveAprovarNotaSete() {
        ResultadoAluno aluno = new ResultadoAluno();
        String resultado = aluno.classificar(7.0);
        assertEquals("Aprovado", resultado);
    }

    @Test
    void deveCalcularMediaComNotasIguais() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(7.0, aluno.calcularMedia(7.0, 7.0), 0.001);
    }

    @Test
    void deveCalcularMediaComNotasDiferentes() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(7.0, aluno.calcularMedia(6.0, 8.0), 0.001);
    }

    @Test
    void deveCalcularMediaComNotasDecimais() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(7.75, aluno.calcularMedia(7.5, 8.0), 0.001);
    }

    @Test
    void deveCalcularMediaNosExtremos() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(5.0, aluno.calcularMedia(0.0, 10.0), 0.001);
    }

    @Test
    void deveClassificarDesempenhoPorEquivalencia() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Insuficiente", aluno.classificarDesempenho(3.0));
        assertEquals("Regular", aluno.classificarDesempenho(6.0));
        assertEquals("Bom", aluno.classificarDesempenho(8.0));
        assertEquals("Excelente", aluno.classificarDesempenho(9.5));
    }

    @Test
    void deveClassificarDesempenhoNosValoresLimite() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals("Insuficiente", aluno.classificarDesempenho(4.9));
        assertEquals("Regular", aluno.classificarDesempenho(5.0));
        assertEquals("Regular", aluno.classificarDesempenho(6.9));
        assertEquals("Bom", aluno.classificarDesempenho(7.0));
        assertEquals("Bom", aluno.classificarDesempenho(8.9));
        assertEquals("Excelente", aluno.classificarDesempenho(9.0));
    }

    @Test
    void deveVerificarTodasAsRegrasDaTabelaDeDecisao() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertTrue(aluno.verificarAprovacao(8.0, 80.0, true));   // R1
        assertFalse(aluno.verificarAprovacao(8.0, 80.0, false)); // R2
        assertFalse(aluno.verificarAprovacao(8.0, 70.0, true));  // R3
        assertFalse(aluno.verificarAprovacao(8.0, 70.0, false)); // R4
        assertFalse(aluno.verificarAprovacao(6.0, 80.0, true));  // R5
        assertFalse(aluno.verificarAprovacao(6.0, 80.0, false)); // R6
        assertFalse(aluno.verificarAprovacao(6.0, 70.0, true));  // R7
        assertFalse(aluno.verificarAprovacao(6.0, 70.0, false)); // R8
    }
}

