package com.experimentalcutie.ejemploSpring.rest;

import com.experimentalcutie.ejemploSpring.domain.User;
import com.experimentalcutie.ejemploSpring.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// "Bean controller"
@RestController
public class helloRestController {
//Creo los estados de mi clase HelloRestController (instancio)
    private UserService userService;


    //ahora el constructor
    //public helloRestController(){ ¶ N0 es necesari0, p0rque ah0ra UserService es un un bean
    //    userService = new UserService(); ¶y pued0 hacer I0C mediante dependency injecti0n

    @Autowired // no es necesario si tengo un solo constructor
    //Le instruye a Spring boot: encuenta las clases(beans) de los parametros de los contructores
    //crea una instancia de ellos, e inyectalos en los parametros correspondientes
    //Autowired funciona como un mapa/guia para deendency injection
    public helloRestController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/")
    public String inicio() {
        return "Bienvenido";
    }


    @GetMapping("/hello")
    public String sayHello() {
        //return "Hello World"; (esta linea ahora se encarga de hacerlo con los metodos de la clase userService
        return userService.sayHello();
    }

    @GetMapping("/users")
    public User sayGoodbye() {
        //return new User("Jack", "2324"); (idem con la anterior)
        return userService.getUserById(0);
    }
}
