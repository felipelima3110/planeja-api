package io.github.olf.planeja_api.dominio.cartao.model;

import io.github.olf.planeja_api.common.validation.CampoInvalido;
import io.github.olf.planeja_api.common.validation.ValidationResult;
import io.github.olf.planeja_api.dominio.cartao.CartaoRepository;
import io.github.olf.planeja_api.dominio.cartao.dto.CartaoForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CartaoValidator {

    @Autowired
    private CartaoRepository repository;

    public ValidationResult validar(CartaoForm form, UUID id){
        var result = ValidationResult.novo();

        if(!repository.findByNomeAndNotId(form.nome(), id).isEmpty()){
            result.add(new CampoInvalido("nome", "Já cadastrado."));
        }

        return result;

    }

}
