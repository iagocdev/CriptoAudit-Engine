package service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AuditoriaService {
    /**
     * Valida se o endereço da carteira atende aos requisitos mínimos de segurança.
     *
     * @param carteira Código alfanumérico da carteira
     */
    public void validarCarteira(String carteira) {

        if (carteira == null || carteira.length() < 10) {
            throw new IllegalArgumentException("Endereço de carteira invalido." +
                    "deve conter 10 caracteres ");
        }
    }

    /**
     * Verifica se o endereço da carteira consta na lista de carteiras suspeitas.
     *
     * @param carteira Código da carteira a ser analisado
     * @return true se começar com "0xBAD", false caso contrário
     */
    public boolean isCarteiraSuspeita(String carteira) {
        if (carteira == null) {
            return false;
        }
        return carteira.startsWith("0xBAD");
    }

    /**
     * Calcula a taxa de auditoria com base no valor da transação.
     *
     * @param valorTransacao Valor total da operação financeira
     * @return Valor da taxa a ser cobrada
     */

    public BigDecimal calcularTaxaAuditoria(BigDecimal valorTransacao) {
        //validação
        if (valorTransacao == null || valorTransacao.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
        BigDecimal limiteTaxaFixa = new BigDecimal("1000.00");

        if (valorTransacao.compareTo(limiteTaxaFixa) <= 0) {
            return new BigDecimal("10.00");
        }

        return valorTransacao.multiply(new BigDecimal("0.02")).setScale(2, RoundingMode.UP);

    }
}