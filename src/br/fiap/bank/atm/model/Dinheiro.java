package br.fiap.bank.atm.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Dinheiro {

    public static final Dinheiro ZERO = new Dinheiro(BigDecimal.ZERO);

    private BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor monetário não pode ser nulo.");
        }

        this.valor = valor.setScale(Integer.valueOf(2), RoundingMode.HALF_UP);
    }

    public static Dinheiro of(String valor) {
        return new Dinheiro(new BigDecimal(valor));
    }

    public static Dinheiro of(Double valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor monetário não pode ser nulo.");
        }

        return new Dinheiro(BigDecimal.valueOf(valor));
    }

    public Dinheiro somar(Dinheiro outroValor) {
        validarOutroValor(outroValor);
        return new Dinheiro(this.valor.add(outroValor.valor));
    }

    public Dinheiro subtrair(Dinheiro outroValor) {
        validarOutroValor(outroValor);
        return new Dinheiro(this.valor.subtract(outroValor.valor));
    }

    public Boolean maiorQue(Dinheiro outroValor) {
        validarOutroValor(outroValor);
        return Boolean.valueOf(this.valor.compareTo(outroValor.valor) > Integer.valueOf(0));
    }

    public Boolean maiorOuIgual(Dinheiro outroValor) {
        validarOutroValor(outroValor);
        return Boolean.valueOf(this.valor.compareTo(outroValor.valor) >= Integer.valueOf(0));
    }

    public Boolean menorQue(Dinheiro outroValor) {
        validarOutroValor(outroValor);
        return Boolean.valueOf(this.valor.compareTo(outroValor.valor) < Integer.valueOf(0));
    }

    public Boolean ehPositivo() {
        return Boolean.valueOf(this.valor.compareTo(BigDecimal.ZERO) > Integer.valueOf(0));
    }

    public BigDecimal getValor() {
        return valor;
    }

    private void validarOutroValor(Dinheiro outroValor) {
        if (outroValor == null) {
            throw new IllegalArgumentException("O valor monetário informado é inválido.");
        }
    }

    @Override
    public String toString() {
        return "R$ " + valor.toString().replace(".", ",");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        if (getClass() != obj.getClass()) {
            return false;
        }

        Dinheiro outroDinheiro = (Dinheiro) obj;

        return this.valor.equals(outroDinheiro.valor);
    }
}