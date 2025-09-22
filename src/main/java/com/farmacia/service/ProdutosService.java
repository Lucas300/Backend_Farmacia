package com.farmacia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmacia.configuration.RabbitMQConfig;
import com.farmacia.model.Produtos;
import com.farmacia.repository.ProdutosRepository;

@Service
public class ProdutosService {

    @Autowired
    private ProdutosRepository produtoRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public List<Produtos> buscarTodos() {
        return produtoRepository.findAll();
    }

    public Optional<Produtos> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    public List<Produtos> buscarPorNome(String nome) {
        return produtoRepository.findAllByNomeContainingIgnoreCase(nome);
    }

    public Produtos salvar(Produtos produto) {
        Produtos salvo = produtoRepository.save(produto);

        // Publica mensagem no RabbitMQ
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.PRODUTO_QUEUE,
                "Novo produto criado: " + salvo.getNome()
        );

        return salvo;
    }

    public Optional<Produtos> atualizar(Produtos produto) {
        if (produtoRepository.existsById(produto.getId())) {
            Produtos atualizado = produtoRepository.save(produto);
            return Optional.of(atualizado);
        }
        return Optional.empty();
    }

    public boolean deletar(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);

            // Publica mensagem no RabbitMQ
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.PRODUTO_QUEUE,
                    "Produto deletado com ID: " + id
            );

            return true;
        }
        return false;
    }
}
