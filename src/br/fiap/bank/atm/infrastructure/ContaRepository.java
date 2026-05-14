package br.fiap.bank.atm.infrastructure;

import br.fiap.bank.atm.model.Conta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ContaRepository {

    private static ContaRepository instance;

    private Map<UUID, Conta> contas;

    private ContaRepository() {
        this.contas = new HashMap<UUID, Conta>();
    }

    public static ContaRepository getInstance() {
        if (instance == null) {
            instance = new ContaRepository();
        }

        return instance;
    }

    public void salvar(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("A conta não pode ser nula.");
        }

        this.contas.put(conta.getId(), conta);
    }

    public Conta buscarPorId(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("O ID da conta não pode ser nulo.");
        }

        return this.contas.get(id);
    }

    public List<Conta> listarTodas() {
        return Collections.unmodifiableList(new ArrayList<Conta>(this.contas.values()));
    }

    public void remover(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("O ID da conta não pode ser nulo.");
        }

        this.contas.remove(id);
    }
}