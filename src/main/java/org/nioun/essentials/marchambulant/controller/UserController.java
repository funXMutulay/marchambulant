package org.nioun.essentials.marchambulant.controller;

import io.github.wimdeblauwe.htmx.spring.boot.mvc.HtmxResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.util.List;
import org.nioun.essentials.marchambulant.model.Product;
import org.nioun.essentials.marchambulant.model.User;
import org.nioun.essentials.marchambulant.repository.UserRepository;
import org.nioun.essentials.marchambulant.service.FileUploadService;
import org.nioun.essentials.marchambulant.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@CrossOrigin(
   origins = {"*"},
   maxAge = 3600L
)
@Controller
@Tag(
   name = "User",
   description = "User management APIs"
)
public class UserController {
   @Autowired
   public UserService service;
   @Autowired
   public UserRepository repository;

   public UserController(UserService service, UserRepository repository) {
      this.service = service;
      this.repository = repository;
   }

   @GetMapping({"/users"})
   public String getAllUsers(Model model) {
      model.addAttribute("users", this.service.getAllUsers());
      return "users";
   }

   @GetMapping({"/users/{id}"})
   public String getUser(@PathVariable Long id, Model model) {
      User user = service.getUserById(id);
      model.addAttribute("user", user);
      return "userprofile";
   }

   @GetMapping({"/users/{id}/posts"})
   public String getUserPosts(@PathVariable Long id, Model model) {
      User user = service.getUserById(id);
      List<Product> userProducts = user.getProductsusr();
      model.addAttribute("userProducts", userProducts);
      return "userproducts";
   }

   @ModelAttribute("users")
   public List<User> populateUsers() {
      return this.repository.findAll();
   }

   @PostMapping({"/users/addNewUser"})
   public String addNewUser(@ModelAttribute("user") User user, BindingResult bindingResult, RedirectAttributes redirectAttributes, @RequestParam("file") MultipartFile file, Model model) throws IOException {
      if (!file.isEmpty()) {
         String fileName = StringUtils.cleanPath(file.getOriginalFilename());
         user.setImage(fileName);
         User savedUser = this.service.saveUser(user);
         String uploadDir9 = "user-photos/" + savedUser.getId();
         FileUploadService.uploadFile(uploadDir9, fileName, file);
      }

      return "users";
   }

   @GetMapping({"/users/edit/{id}"})
   public String editUser(Model model, @PathVariable Long id) {
      User user = service.getUserById(id);
      model.addAttribute("user", user);
      return "redirect:/users";
   }

   @PutMapping({"/users/update"})
   public String updateUser(@ModelAttribute User updatedUser, Model model) {
      this.service.updateUser(updatedUser);
      return "redirect:/users";
   }

   @ResponseBody
   @DeleteMapping({"/users/{id}"})
   String delete(@PathVariable Long id) {
      System.out.println("Going to delete user #" + id);
      User delUser = repository.findById(id).get();
      // this.repository.deleteById(id);
      this.service.deleteUser(delUser);
      return "redirect:/users ";
   }

   @PostMapping({"/users/reset"})
   HtmxResponse reset(Model model) {
      model.addAttribute("users", this.repository.findAll());
      return (new HtmxResponse()).addTemplate("users :: users-list ").addTemplate("users :: users-form");
   }
}
