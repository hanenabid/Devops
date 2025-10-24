Feature: Gestion des utilisateurs

  Scenario: Ajouter un utilisateur
    Given qu'aucun utilisateur avec email "hanen@example.com" n'existe
    When l'utilisateur ajoute un utilisateur avec email "hanen@example.com"
    Then l'utilisateur devrait apparaître dans la liste des utilisateurs
