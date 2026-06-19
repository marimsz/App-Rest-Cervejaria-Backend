package com.api_rest_cerveja.service;

import com.api_rest_cerveja.dto.ItemPedidoDTO;
import com.api_rest_cerveja.dto.PedidoDTO;
import com.api_rest_cerveja.model.Beer;
import com.api_rest_cerveja.model.ItemPedido;
import com.api_rest_cerveja.model.Pedido;
import com.api_rest_cerveja.repository.BeerRepository;
import com.api_rest_cerveja.repository.PedidoRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private BeerRepository beerRepository;

    public Pedido salvar(PedidoDTO dto){
        Pedido pedido = new Pedido();

        pedido.setMesa(dto.getMesa());

        List<ItemPedido> itens = new ArrayList<>();

        for(ItemPedidoDTO itemDTO: dto.getItens()){

            Beer beer = beerRepository.findById(itemDTO.getBeerId())
                    .orElseThrow();

            ItemPedido item = new ItemPedido();

            item.setBeer(beer);
            item.setQuantidade(itemDTO.getQuantidade());
            item.setPedido(pedido);

            itens.add(item);
        }

        pedido.setItens(itens);

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarTodos(){
        return pedidoRepository.findAll();
    }


    public Pedido atualizarStatus(Long id, String status) {
        Pedido pedido = pedidoRepository.findById(id).
                orElseThrow(()-> new RuntimeException("Pedido não encontrado"));

        pedido.setStatus(status);

        return pedidoRepository.save(pedido);
    }
}
