package org.nioun.essentials.marchambulant.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor 
@Entity
public class OrderItem{
    
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private int quantite;
    
    //@Version
    //private int version;
	
    @ManyToOne
    private Order order;	

    @ManyToOne( fetch = FetchType.LAZY)
    private Product product;

   

    
    

}
