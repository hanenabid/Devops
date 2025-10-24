package com.example.projetmpisi2;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.projetmpisi2.entity.User;
import com.example.projetmpisi2.repository.UserRepository;
import com.example.projetmpisi2.service.UserService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ProjetMpisi2ApplicationTests {

  private UserRepository userRepository;
  private UserService userService;

  @BeforeEach
  void setUp() {
    userRepository = Mockito.mock(UserRepository.class);
    userService = new UserService();
    userService.setUserRepository(userRepository); // ajoute un setter si nécessaire
  }

  @Test
  void testSaveUser() {
    User user = new User(null, "hanen", "hanen@example.com", "123456");
    when(userRepository.save(user))
      .thenReturn(new User(1L, "hanen", "hanen@example.com", "123456"));

    User savedUser = userService.saveUser(user);

    assertNotNull(savedUser.getId());
    assertEquals("hanen", savedUser.getUsername());
  }

  @Test
  void testGetAllUsers() {
    List<User> users = new ArrayList<>();
    users.add(new User(1L, "hanen", "hanen@example.com", "123456"));
    when(userRepository.findAll()).thenReturn(users);

    List<User> result = userService.getAllUsers();

    assertEquals(1, result.size());
    assertEquals("hanen", result.get(0).getUsername());
  }
}
