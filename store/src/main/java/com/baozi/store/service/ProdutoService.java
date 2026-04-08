package com.baozi.store.service;

import com.baozi.store.model.Produto;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository  produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto cadastrarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public Produto buscarProdutoPorId(Long id){
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.orElse(null);
    }

    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    public Produto atualizarProduto(Produto produtoNovo){
        Produto produtoExistente = produtoRepository.findById(produtoNovo.getId()).orElse(null);

        if(produtoExistente == null){
            return null;
        }
        produtoExistente.setNome(produtoNovo.getNome());
        produtoExistente.setPreco(produtoNovo.getPreco());
        produtoExistente.setEstoque(produtoNovo.getEstoque());

        return produtoRepository.save(produtoExistente);
    }

    public Boolean deletarProdutoPorId(Long id){
        Optional<Produto> produto = produtoRepository.findById(id);
        if(produto.isPresent()){
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
