import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import service.AuditoriaService;

import javax.swing.*;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AuditoriaServiceTest {

    @Test
    @DisplayName("Deve lançar exceção quando a carteira tiver menos de 10 caracteres")
    void deveLancarExcecaoParaCarteiraInvalida(){
        //classe que gerencia a auditoria
        AuditoriaService service = new AuditoriaService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.validarCarteira("123abc")
        );

    }
    @Test
    @DisplayName("Deve retornar true quando a carteira começar com 0XBAD")
    void deveIdentificarCarteiraSuspeita(){
        AuditoriaService service = new AuditoriaService();
        //carteira que começa com 0xBAD
        boolean resultado = service.isCarteiraSuspeita("0xBAD123456789");

        assertTrue(resultado);
    }
    @Test
    @DisplayName("Deve retornar false para uma carteira comum que nao começa com 0xBAD")
    void deveRetornarFalseParaCarteiraNormal(){
        AuditoriaService service = new AuditoriaService();

        boolean resultado = service.isCarteiraSuspeita("0xOK9876543210");

        assertFalse(resultado);
    }
    @Test
    @DisplayName("Deve cobrar taxa fixa de 10.00 para transações de até 1000.00")
    void deveCobrarTaxaFixaParaValoresAteMil(){
        AuditoriaService service = new AuditoriaService();

        // trasação de 500,00
        BigDecimal valorTransacao = new BigDecimal("500.00");
        BigDecimal taxaEsperada = new BigDecimal("10.00");

        //executa metodo do sistema
        BigDecimal taxaCalculada = service.calcularTaxaAuditoria(valorTransacao);

        // assert > taxa de R$10.00
        assertEquals(taxaEsperada,taxaCalculada);

    }
    @Test
    @DisplayName("Deve cobrar taxa de 2% para transações acima de  1000.00")
    void deveCobrarTaxaPercentualParaValoresAcimaDeMil(){
        AuditoriaService service = new AuditoriaService();

        //transaçao de 5000.00 -> 2% = 100.00
        BigDecimal valorTransacao = new BigDecimal("5000.00");
        BigDecimal taxaEsperada = new BigDecimal("100.00");

        //act
        BigDecimal taxaCalculada = service.calcularTaxaAuditoria(valorTransacao);

        // assert
        assertEquals(taxaEsperada,taxaCalculada);


    }
}
