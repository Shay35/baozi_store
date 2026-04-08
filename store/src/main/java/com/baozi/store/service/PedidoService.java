package com.baozi.store.service;

import com.baozi.store.model.Cliente;
import com.baozi.store.model.Pedido;
import com.baozi.store.model.Produto;
import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.repository.PedidoRepository;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido cadastrarPedido(Pedido pedido) {
        Cliente cliente = clienteRepository.findById(pedido.getClienteId()).orElse(null);
        if (cliente == null) {
            return null;
        }

        Produto produto = produtoRepository.findById(pedido.getProdutoId()).orElse(null);
        if (produto == null) {
            return null;
        }

        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPedidoPorId(Long id) {
        Optional<Pedido> pedido = pedidoRepository.findById(id);
        return pedido.orElse(null);
    }

    public List<Pedido> listarPedidos(){
        return pedidoRepository.findAll();
    }

    public Pedido atualizarPedido(Pedido pedidoNovo) {
        Pedido pedidoExistente = pedidoRepository.findById(pedidoNovo.getId()).orElse(null);
        if (pedidoExistente == null) {
            return null;
        }

        pedidoExistente.setClienteId(pedidoNovo.getClienteId());
        pedidoExistente.setProdutoId(pedidoNovo.getProdutoId());
        pedidoExistente.setQuantidade(pedidoNovo.getQuantidade());

        return pedidoRepository.save(pedidoExistente);
    }

    public Boolean deletarPedidoPorId(Long id) {
        Optional<Pedido> pedido = pedidoRepository.findById(id);
        if (pedido.isPresent()) {
            pedidoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
