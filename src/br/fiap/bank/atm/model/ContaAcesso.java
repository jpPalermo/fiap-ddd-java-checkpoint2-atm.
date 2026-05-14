package br.fiap.bank.atm.model;

public class ContaAcesso {

    private static final Integer MAXIMO_TENTATIVAS = Integer.valueOf(3);

    private String senha;
    private Integer tentativas;
    private Boolean bloqueado;

    public ContaAcesso(String senha) {
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("A senha de acesso é obrigatória.");
        }

        this.senha = senha;
        this.tentativas = Integer.valueOf(0);
        this.bloqueado = Boolean.FALSE;
    }

    public Boolean autenticar(String senhaInformada) {
        if (Boolean.TRUE.equals(bloqueado)) {
            return Boolean.FALSE;
        }

        if (this.senha.equals(senhaInformada)) {
            resetarTentativas();
            return Boolean.TRUE;
        }

        this.tentativas = Integer.valueOf(this.tentativas + Integer.valueOf(1));

        if (this.tentativas.compareTo(MAXIMO_TENTATIVAS) >= Integer.valueOf(0)) {
            this.bloqueado = Boolean.TRUE;
        }

        return Boolean.FALSE;
    }

    public Boolean validarSenha(String senhaInformada) {
        return autenticar(senhaInformada);
    }

    public Boolean isBloqueado() {
        return bloqueado;
    }

    public void resetarTentativas() {
        this.tentativas = Integer.valueOf(0);
    }

    public Integer getTentativas() {
        return tentativas;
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

        ContaAcesso outroAcesso = (ContaAcesso) obj;

        return this.senha.equals(outroAcesso.senha)
                && this.tentativas.equals(outroAcesso.tentativas)
                && this.bloqueado.equals(outroAcesso.bloqueado);
    }
}