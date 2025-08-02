package org.example.registroestudiante.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import org.openxava.annotations.Hidden;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
@Getter
@Setter
public class Perro {

    @Id
    @Hidden
    @GeneratedValue(generator="system-uuid")
    @GenericGenerator(name ="system-uuid", strategy ="uuid")
    private String id;

    @Column(length = 30, nullable = false, name ="nombre")
    private String nombre;

    @Column(length = 30, nullable = false, name ="raza")
    private String raza;

    @Column(length = 30, nullable = false, name ="dueno")
    private String dueno;


    //private StringTime fechaNac;


}
