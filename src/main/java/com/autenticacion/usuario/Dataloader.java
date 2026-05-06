package com.autenticacion.usuario;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.autenticacion.usuario.model.Usuario;
import com.autenticacion.usuario.repository.UsuarioRepository;

@Configuration
public class Dataloader {

    @Bean
    CommandLineRunner init(UsuarioRepository repository){
        return args -> {
            if (repository.count() == 0){

                repository.save(new Usuario(null,"Felipe","correofelipe@correo.com","punta del cerro, 6767","transantiagoesclave"));
                repository.save(new Usuario(null,"Gerardo","correosoto@correo.com","lejos","12345"));
            }
        };
    }
}
