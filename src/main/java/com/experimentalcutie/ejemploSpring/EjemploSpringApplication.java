package com.experimentalcutie.ejemploSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// inicializa el application context
//El Application Context no es un archivo, es el contenedor de beans que Spring crea cuando arranca la aplicación.
//La clase EjemploSpringApplication solo lo inicializa.
//El application context es el objeto en memoria una vez inicializado justamente por esta seccion de codigo)
//ejemplo:
//Código fuente (.java)
//        ↓
//Compilación (.class)
//        ↓
//main()
//        ↓
//SpringApplication.run(...)
//        ↓
//ApplicationContext CREADO
//        ↓
//Beans creados e inyectados
//        ↓
//App corriendo
@SpringBootApplication
public class EjemploSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(EjemploSpringApplication.class, args);
	}

}
