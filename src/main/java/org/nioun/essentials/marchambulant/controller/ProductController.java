package org.nioun.essentials.marchambulant.controller;


import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import io.github.wimdeblauwe.htmx.spring.boot.mvc.HtmxResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.nioun.essentials.marchambulant.model.User;
import org.nioun.essentials.marchambulant.model.Product;
import org.nioun.essentials.marchambulant.model.Categorie;
import org.nioun.essentials.marchambulant.repository.ProductRepository;
import org.nioun.essentials.marchambulant.service.UserService;
import org.nioun.essentials.marchambulant.service.ProductService;
import org.nioun.essentials.marchambulant.service.FileUploadService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;



 @Controller
//@CrossOrigin(origins="https://zesty-reverence-production-f083.up.railway.app:8443" , maxAge=3600)
@CrossOrigin(origins="https://localhost:8080" , maxAge=3600)
 //@RestController
@Tag(name = "Product", description = "Product management APIs")
public class ProductController {

    @Autowired
    public ProductService service;

    @Autowired
    public ProductRepository repository;

    @Autowired
    public UserService uservice;

    public ProductController(ProductService service , ProductRepository repository ,UserService uservice){
        this.service=service;
        this.repository=repository;
        this.uservice = uservice;
    }


    
    @GetMapping(value="/")
    public  String welcome (Model model){

    
     model.addAttribute("products", service.findAll()); 
    return "index";
 }

  
    @GetMapping(value="/parfum")
    public  String getParfumProducts (Model model){
    //List<Product> productsParfum = repository.getByCategorie(Categorie.Parfum);
     List<Product> productsParfum = repository.findByCategorie("parfum");
     model.addAttribute("productsParfum", productsParfum); 
    return "parfum";
 }

    
    @GetMapping(value="/corps")
    public  String getCorpsProducts (Model model){
    List<Product> productsCorps = repository.findByCategorie("corps");
     model.addAttribute("productsCorps", productsCorps); 
    return "corps";
    }

    
    @GetMapping(value="/ordinateur")
    public  String getOrdinateurProducts (Model model){
    List<Product> productsOrdinateur = repository.findByCategorie("ordinateur");
     model.addAttribute("productsOrdinateur", productsOrdinateur); 
    return "ordinateur";
    }

    @GetMapping(value="/telephone")
    public  String getTelephoneProducts (Model model){
    List<Product> productsTelephone = repository.findByCategorie("telephone");
     model.addAttribute("productsTelephone", productsTelephone); 
    return "telephone";
    }

    
    @GetMapping(value="/habit")
    public  String getHabitProducts (Model model){
    List<Product> productsHabit = repository.findByCategorie("habit");
     model.addAttribute("productsHabit", productsHabit); 
    return "habit";
    }

     @GetMapping(value="/electromenager")
    public  String getElectromenagerProducts (Model model){
    List<Product> productsElectromenager = repository.findByCategorie("electromenager");
     model.addAttribute("productsElectromenager", productsElectromenager); 
    return "electromenager";
 }

  @GetMapping(value="/electronik")
    public  String getElectroniqueProducts (Model model){
    List<Product> productsElectronique = repository.findByCategorie("electronique");
     model.addAttribute("productsElectronique", productsElectronique); 
    return "electronik";
 }

    @Operation(
      summary = "Retrieve all LOcations by name",
      description = "Get a Product object by specifying its id. The response is Product object with name.",
      tags = { "tutorials", "get" }
    )
    @GetMapping(value="/products")
    public String getAllProducts(Model model) {
        List<Product>  productsRand = this.repository.findRandomProducts();
        model.addAttribute("productsRand", productsRand);     
           model.addAttribute("products", service.findAll());
        return "products";
    }
    @GetMapping(value="/products1")
    public String getAllProductsAdmin(Model model) {
        List<Product>  productsRand = this.repository.findRandomProducts();
        model.addAttribute("productsRand", productsRand);     
           model.addAttribute("products", service.findAll());
        return "products-admin";
    }

    @ModelAttribute("products")
    public List <Product> populateProducts(){
        return this.repository.findAll();
    }

    @ModelAttribute("productsRand")
    public List<Product> populateProductsRandom(){
        List<Product>  productsRand = this.repository.findRandomProducts();
        return productsRand ;
    }
    @ModelAttribute("users")
    public List <User> populateUsers(){
        List<User> users = new ArrayList<>();
        users = this.uservice.getAllUsers();
        return  users;
    }


     @ModelAttribute("productsElectronique")
    public List <Product> populateProductsElectronique(){
        return this.repository.findByCategorie("electronique");
    }

     @ModelAttribute("productsParfum")
    public List <Product> populateProductsParfum(){
        return this.repository.findByCategorie("parfum");
    }

     @ModelAttribute("productsHabit")
    public List <Product> populateProductsHabit(){
        return this.repository.findByCategorie("habit");
    }

     @ModelAttribute("productsCorps")
    public List <Product> populateProductsCorps(){
        return this.repository.findByCategorie("corps");
    }

     @ModelAttribute("productsOrdinateur")
    public List <Product> populateProductsOrdinateur(){
        return this.repository.findByCategorie("ordinateur");
    }

     @ModelAttribute("productsTelephone")
    public List <Product> populateProductsTelephone(){
        return this.repository.findByCategorie("telephone");
    }

     @ModelAttribute("productsElectromenager")
    public List <Product> populateProductsElectromenager(){
        return this.repository.findByCategorie("electromenager");
    }

   
	 //Add Product
	@PostMapping(value="/products/addNew")
	public String addNewProduct (@ModelAttribute ("product") Product product , 
                                      BindingResult bindingResult ,
                                      RedirectAttributes redirectAttributes,
                                      @RequestParam("file") MultipartFile file ,
                                      Model model ) throws IOException {

            if(!file.isEmpty()){
                         
                String  fileName = StringUtils.cleanPath(file.getOriginalFilename());
                product.setImage(fileName);
                Product savedProduct = service.saveProduct(product);

                //customer-photos/{customerId}/fileName
                String uploadDir1="product-photos/"+savedProduct.getId();
                FileUploadService.uploadFile(uploadDir1,fileName,file);
                         
            }               
            
                return  "products"  ;
	}	

    @PostMapping("/edit/{id}")
    public String editProduct(Product product, Model model, @PathVariable String id) {
        model.addAttribute("product", product);
        model.addAttribute("id", id);
        return "products";
    }
    


   @ResponseBody
   @DeleteMapping(value="/products/{id}" )
   String delete(@PathVariable Integer id){

    System.out.println("Going to delete product #" + id);
    repository.deleteById(id);
    return "redirect:/ " ;
   }

   
   @PostMapping("/products/reset")
   HtmxResponse reset(Model model){
    
    model.addAttribute("products", this.repository.findAll());
    return new HtmxResponse()
               .addTemplate("products :: products-list ")
               .addTemplate("products :: products-form") ;
   }





}
