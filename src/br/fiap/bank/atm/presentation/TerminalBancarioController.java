package br.fiap.bank.atm.presentation;

import br.fiap.bank.atm.application.AutorizacaoService;
import br.fiap.bank.atm.application.ContaService;
import br.fiap.bank.atm.model.Dinheiro;
import br.fiap.bank.atm.model.Movimentacao;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class TerminalBancarioController {

    private ContaService contaService;
    private AutorizacaoService autorizacaoService;
    private Scanner scanner;

    public TerminalBancarioController(ContaService contaService, AutorizacaoService autorizacaoService) {
        if (contaService == null) {
            throw new IllegalArgumentException("O serviço de conta é obrigatório.");
        }

        if (autorizacaoService == null) {
            throw new IllegalArgumentException("O serviço de autorização é obrigatório.");
        }

        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        exibirCabecalho();

        if (Boolean.TRUE.equals(realizarAutenticacao())) {
            exibirMenuPrincipal();
        } else {
            System.out.println("Acesso encerrado.");
        }
    }

    private Boolean realizarAutenticacao() {
        while (!Boolean.TRUE.equals(autorizacaoService.contaBloqueada())) {
            System.out.print("Digite sua senha: ");
            String senha = scanner.nextLine();

            Boolean autorizado = autorizacaoService.autorizar(senha);

            if (Boolean.TRUE.equals(autorizado)) {
                System.out.println("Acesso autorizado com sucesso!");
                return Boolean.TRUE;
            }

            System.out.println("Senha inválida. Tente novamente.");
        }

        System.out.println("Conta bloqueada por excesso de tentativas.");
        return Boolean.FALSE;
    }

    public void exibirMenuPrincipal() {
        Boolean continuar = Boolean.TRUE;

        while (Boolean.TRUE.equals(continuar)) {
            System.out.println();
            System.out.println("========== MENU PRINCIPAL ==========");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Fazer Saque");
            System.out.println("[4] Histórico de Movimentações");
            System.out.println("[5] Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    exibirSaldo();
                    break;

                case "2":
                    realizarDeposito();
                    break;

                case "3":
                    realizarSaque();
                    break;

                case "4":
                    exibirMovimentacoes();
                    break;

                case "5":
                    continuar = Boolean.FALSE;
                    System.out.println("Obrigado por utilizar o FIAP Bank ATM.");
                    break;

                default:
                    System.out.println("Opção inválida. Escolha uma opção de 1 a 5.");
                    break;
            }
        }
    }

    public void exibirSaldo() {
        System.out.println();
        System.out.println("========== CONSULTA DE SALDO ==========");
        System.out.println("Cliente: " + contaService.getConta().getCliente().getNomeCompleto());
        System.out.println("Saldo atual: " + contaService.obterSaldo());
    }

    public void realizarDeposito() {
        try {
            System.out.println();
            System.out.println("========== DEPÓSITO ==========");
            System.out.print("Digite o valor do depósito: R$ ");

            String valorDigitado = scanner.nextLine();
            Dinheiro valor = Dinheiro.of(valorDigitado.replace(",", "."));

            contaService.realizarDeposito(valor);

            System.out.println("Depósito realizado com sucesso.");
            System.out.println("Novo saldo: " + contaService.obterSaldo());

        } catch (RuntimeException erro) {
            System.out.println("Erro ao realizar depósito: " + erro.getMessage());
        }
    }

    public void realizarSaque() {
        try {
            System.out.println();
            System.out.println("========== SAQUE ==========");
            System.out.print("Digite o valor do saque: R$ ");

            String valorDigitado = scanner.nextLine();
            Dinheiro valor = Dinheiro.of(valorDigitado.replace(",", "."));

            contaService.realizarSaque(valor);

            System.out.println("Saque realizado com sucesso.");
            System.out.println("Novo saldo: " + contaService.obterSaldo());

        } catch (RuntimeException erro) {
            System.out.println("Erro ao realizar saque: " + erro.getMessage());
        }
    }

    public void exibirMovimentacoes() {
        System.out.println();
        System.out.println("========== HISTÓRICO DE MOVIMENTAÇÕES ==========");

        List<Movimentacao> movimentacoes = contaService.obterMovimentacoes();

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada até o momento.");
            return;
        }

        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        for (Movimentacao movimentacao : movimentacoes) {
            System.out.println("----------------------------------------");
            System.out.println("Data/Hora: " + movimentacao.getDataHora().format(formatador));
            System.out.println("Tipo: " + movimentacao.getTipoMovimentacao());
            System.out.println("Valor: " + movimentacao.getValor());
        }

        System.out.println("----------------------------------------");
    }

    private void exibirCabecalho() {
        System.out.println("========================================");
        System.out.println("          FIAP BANK ATM - BETA          ");
        System.out.println("========================================");
    }
}