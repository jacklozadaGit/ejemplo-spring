package com.experimentalcutie.ejemploSpring.services;

import com.experimentalcutie.ejemploSpring.domain.User;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
// "Bean Service"
// contiene el bussines logic:
//validar reglas
//decidir qué se puede hacer y qué no
//coordinar operaciones
//aplicar reglas del dominio

// 📦 Qué NO debe hacer un @Service
//❌ NO maneja HTTP
//❌ NO sabe de URLs
//❌ NO sabe de JSON
//❌ NO devuelve ResponseEntity
//❌ NO conoce al navegador
//Eso es trabajo del controller.

//@Component; es una anotacion general, que sirve
@Service // es una anotacion mucho mas especifica para Bussiness logic
public class UserService {

    public String sayHello() {
        return "Hello world";
    }

    public User getUserById(int id) {
        return new User("Jack", "2324");
    }
}
