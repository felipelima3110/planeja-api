package io.github.olf.planeja_api.dominio.cartao.mapper;

import io.github.olf.planeja_api.dominio.cartao.dto.CartaoDetalhes;
import io.github.olf.planeja_api.dominio.cartao.dto.CartaoForm;
import io.github.olf.planeja_api.dominio.cartao.model.BandeiraCartao;
import io.github.olf.planeja_api.dominio.cartao.model.CartaoEntity;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-28T13:18:32-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Oracle Corporation)"
)
@Component
public class CartaoMapperImpl implements CartaoMapper {

    @Override
    public CartaoEntity toEntity(CartaoForm form) {
        if ( form == null ) {
            return null;
        }

        CartaoEntity cartaoEntity = new CartaoEntity();

        cartaoEntity.setNome( form.nome() );
        cartaoEntity.setBandeira( form.bandeira() );

        return cartaoEntity;
    }

    @Override
    public CartaoDetalhes toDetalhes(CartaoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        String nome = null;
        BandeiraCartao bandeira = null;
        LocalDateTime dataCadastro = null;

        if ( entity.getId() != null ) {
            id = entity.getId().toString();
        }
        nome = entity.getNome();
        bandeira = entity.getBandeira();
        dataCadastro = entity.getDataCadastro();

        CartaoDetalhes cartaoDetalhes = new CartaoDetalhes( id, nome, bandeira, dataCadastro );

        return cartaoDetalhes;
    }

    @Override
    public void update(CartaoEntity entity, CartaoForm dadosAtualizacao) {
        if ( dadosAtualizacao == null ) {
            return;
        }

        entity.setNome( dadosAtualizacao.nome() );
        entity.setBandeira( dadosAtualizacao.bandeira() );
    }
}
