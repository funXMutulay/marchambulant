package org.nioun.essentials.marchambulant.model;

import java.util.Collection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String username;
	
	private String firstName;
	

	private String lastName ;
	

	private String email ;
	
	
	private String password ;
	
	private boolean enabled ;
	
	private boolean tokenExpired ; 

	private String image;
    
    @Transient
    private String imagesPath;
	
	@ManyToMany(fetch=FetchType.LAZY ) 
	@JoinTable(name="users_roles" ,
	joinColumns=@JoinColumn(name="userId" , referencedColumnName="id"),
	inverseJoinColumns = @JoinColumn(name="roleId" , referencedColumnName="id") )
	private Collection<Role> roles ;
	
	
	
	
	/**
	 * 
	 */
	public User() {
		
	}
	
	public User(String username , String firstName, String lastName, String email, String password, boolean enabled, boolean tokenExpired,
			Collection<Role> roles) {
		this.username=username;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.enabled = enabled;
		this.tokenExpired = tokenExpired;
		this.roles = roles;
	}
	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername (){
		return username;
	}

	public void setUsername(String username){
		this.username = username;
	}
	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}
	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}
	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}
	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}
	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}
	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}
	
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public boolean isTokenExpired() {
		return tokenExpired;
	}
	public void setTokenExpired(boolean tokenExpired) {
		this.tokenExpired = tokenExpired;
	}
	
	public void setImage(String image){
        this.image=image;
    }
    
    public String getImagesPath(){

        if (id == null || image == null){
            return "assets/img/apachChach.png"; 
        }
        return "product-photos/"+this.id+"/"+this.image ;
    }
	
	public Collection<Role> getRoles() {
		return roles;
	}
	public void setRoles(Collection<Role> roles) {
		this.roles = roles;
	}
	
	
	

	

}
