package br.com.yannick.spring_boot_essentials.service;

import br.com.yannick.spring_boot_essentials.database.model.ProdutoEntity;
import br.com.yannick.spring_boot_essentials.dto.ProdutoDto;
import br.com.yannick.spring_boot_essentials.exception.NotFoundException;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    private static final List<ProdutoEntity> PRODUTO_SALVO = new ArrayList<>();

    static {

        PRODUTO_SALVO.add(ProdutoEntity.builder()
                .id(1)
                .nome("Notebook")
                .preco(new BigDecimal(5000))
                .quantidade(15)
                .build());


        PRODUTO_SALVO.add(ProdutoEntity.builder()
                .id(2)
                .nome("Iphone")
                .preco(new BigDecimal(7000))
                .quantidade(10)
                .build());

        PRODUTO_SALVO.add(ProdutoEntity.builder()
                .id(3)
                .nome("Mouse")
                .preco(new BigDecimal(500))
                .quantidade(10)
                .build());

    }


    public List<ProdutoEntity> findAll(){
        return new ArrayList<>(PRODUTO_SALVO);
    }

    public ProdutoEntity createProduct(ProdutoDto produtoDto){

        Integer indentificador = PRODUTO_SALVO.stream()
                .mapToInt(ProdutoEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutoEntity novoProduto = ProdutoEntity.builder()
                .id(indentificador)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build();

        PRODUTO_SALVO.add(novoProduto);


        return novoProduto;
    }


    public ProdutoEntity atualizarProduto(ProdutoDto produtoDto, Integer id) throws NotFoundException {

       ProdutoEntity produto = PRODUTO_SALVO.stream()
                .filter(p -> p.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new NotFoundException("Produto nao encontrado"));

       produto.setNome(produtoDto.getNome());
       produto.setPreco(produtoDto.getPreco());
       produto.setQuantidade(produtoDto.getQuantidade());

       return produto;
    }


    public void removerProduct(Integer id){
        PRODUTO_SALVO.removeIf(p -> p.getId().equals(id));
    }




}
