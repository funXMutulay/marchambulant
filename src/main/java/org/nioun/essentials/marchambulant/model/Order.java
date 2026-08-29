package org.nioun.essentials.marchambulant.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedSubgraph;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.*;
import java.util.Set;
import java.util.HashSet;

@Data
@NoArgsConstructor
@AllArgsConstructor 
@Entity
@Table(name="purchase_order")

/* @NamedEntityGraph(name="graph.Order.items",
                    attributeNodes = @NamedAttributeNode("items")) */

@NamedEntityGraph(name="graph.Order.items",
                    attributeNodes = @NamedAttributeNode(value="items" , subgraph = "items") ,
                    subgraphs= @NamedSubgraph(name="items" , attributeNodes=@NamedAttributeNode("product")))
public class Order{
    
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private Integer prixTotal;
	private Integer quantite;	

    @OneToMany(mappedBy="order" , fetch = FetchType.LAZY)
    private Set<OrderItem> items = new HashSet<OrderItem>();

   

    public Integer getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }

    

    public Integer getPrixTotal(){
        return prixTotal;
    }
    public void setPrixTotal(int prixTotal){
        this.prixTotal=prixTotal;
    }

    public Integer getQuantite(){
        return quantite;
    }
    public void setQuantite(int quantite){
        this.quantite=quantite;
    }
    
    

}
