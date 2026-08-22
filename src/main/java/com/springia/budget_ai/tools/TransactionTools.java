package com.springia.budget_ai.tools;

import com.springia.budget_ai.entity.Transaction;
import com.springia.budget_ai.service.TransactionService;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component("salvarTransacao")
public class TransactionTools implements Function<TransactionTools.Request, String> {

    private final TransactionService service;

    public TransactionTools(TransactionService service) {
        this.service = service;
    }

    public record Request(String descricao, Double valor) {}

    @Override
    public String apply(Request request) {
        Transaction t = new Transaction();
        t.setDescricao(request.descricao());
        t.setValor(request.valor());
        service.salvar(t);
        return "Transação de '" + request.descricao() + "' no valor de R$ " + request.valor() + " foi salva com sucesso no banco de dados.";
    }
}