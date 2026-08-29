package org.nioun.essentials.marchambulant.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


public enum Categorie{
    
    HABIT("Habit"),
    PARFUM("Parfum"),
    ELECTROMENAGER("Electromenager"),
    CORPS("Corps"),
    ORDINATEUR("Ordinateur"),
    ELECTRONIQUE("Electronique"),
    TELEPHONE("Telephone"),
    CHAUSSURE("Chaussure"),
    MOBILIER("Makeup");
    

    public final String label;

    Categorie(String label) {
        this.label = label;
    }
}
