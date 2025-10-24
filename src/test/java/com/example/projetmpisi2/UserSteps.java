package com.example.projetmpisi2;

import static org.junit.jupiter.api.Assertions.*;

import com.example.projetmpisi2.entity.User;
import com.example.projetmpisi2.service.IUserService;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserSteps {

  @Autowired
  private IUserService userService;

  private User user;

  @Given("qu'aucun utilisateur avec email {string} n'existe")
  public void aucun_utilisateur_n_existe(String email) {
    user =
      userService
        .getAllUsers()
        .stream()
        .filter(u -> u.getEmail().equals(email))
        .findFirst()
        .orElse(null);
    assertNull(user);
  }

  @When("l'utilisateur ajoute un utilisateur avec email {string}")
  public void ajoute_utilisateur(String email) {
    user = new User(null, "hanen", email, "123456");
    user = userService.saveUser(user);
  }

  @Then("l'utilisateur devrait apparaître dans la liste des utilisateurs")
  public void utilisateur_dans_liste() {
    User found = userService.getUserById(user.getId());
    assertNotNull(found);
    assertEquals("hanen", found.getUsername());
  }
}
