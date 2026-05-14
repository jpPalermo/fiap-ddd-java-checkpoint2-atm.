package br.fiap.bank.atm.application;

import br.fiap.bank.atm.infrastructure.ContaRepository;
import br.fiap.bank.atm.model.Cliente;
import br.fiap.bank.atm.model.Conta;
import br.fiap.bank.atm.model.ContaAcesso;
import br.fiap.bank.atm.model.Dinheiro;
import br.fiap.bank.atm.presentation.TerminalBancarioController;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("General Divino Mahoraga");
        ContaAcesso contaAcesso = new ContaAcesso("1234");

        ContaFactory contaFactory = ContaFactory.getInstance();
        ContaRepository contaRepository = ContaRepository.getInstance();

        Conta conta = contaFactory.criarContaCorrente(
                cliente,
                contaAcesso,
                Dinheiro.of("0")
        );

        ContaService contaService = new ContaService(conta, contaRepository);
        AutorizacaoService autorizacaoService = new AutorizacaoService(conta);

        TerminalBancarioController terminalBancarioController =
                new TerminalBancarioController(contaService, autorizacaoService);

        terminalBancarioController.iniciar();
    }
}