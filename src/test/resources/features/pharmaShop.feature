
Feature: Pharma-Shop E-commerce tests

  Scenario: Connexion utilisateur
    Given j'ouvre la page d'accueil
    When je vais sur la page de connexion
    And je me connecte avec email "mecherguiislem2@gmail.com" et motdepasse "islemislem"
    Then je suis connecté ou je vois une erreur de connexion

#  Scenario: Recherche simple + voir liste
#    Given j'ouvre la page d'accueil
#    When je cherche le produit "vitamine"
#    Then je vois une liste de produits
#
#  Scenario: Recherche avec filtre et ouverture d'un produit
#    Given j'ouvre la page d'accueil
#    When je cherche le produit "omega"
#    And j'applique le filtre "Promotions"
#    And j'ouvre le premier produit de la liste
#    Then la page du produit s'ouvre
#
#  Scenario: Ajouter au panier et voir panier
#    Given j'ouvre la page d'accueil
#    When je cherche le produit "omega"
#    And j'ouvre le premier produit
#    And je l'ajoute au panier
#    Then le panier contient au moins 1 produit
#
#  Scenario: Procéder au checkout (simulation)
#    Given j'ai un produit dans le panier
#    When j'ouvre le panier et je clique sur checkout
#    Then je vois la page de checkout (ou le formulaire de livraison)
