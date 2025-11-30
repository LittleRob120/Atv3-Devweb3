package com.autobots.automanager.validation;

import com.autobots.automanager.entidades.Documento;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class DocumentoValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Documento.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Documento documento = (Documento) target;

        // Example validation logic
        if (documento.getNumero() == null || documento.getNumero().isEmpty()) {
            errors.rejectValue("numero", "field.required", "O número do documento é obrigatório.");
        }

        if (documento.getTipo() == null) {
            errors.rejectValue("tipo", "field.required", "O tipo do documento é obrigatório.");
        }

        // Add more validation rules as needed
    }
}