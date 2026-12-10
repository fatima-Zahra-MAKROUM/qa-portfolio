# \# OrangeHRM : portfolio QA (tests manuels et automatisés)

# 

# Projet de test sur la démo publique

# \[OrangeHRM](https://opensource-demo.orangehrmlive.com).

# 

# \## Périmètre

# \- 13 scénarios de test : Authentication, PIM, Leave, Buzz

# \- 51 test cases détaillés : Login (14) et PIM (37)

# \- 24 test cases automatisés

# 

# \## Résultats des tests manuels

# 50 Passed, 1 Failed : TC-LOGIN-12 (réinitialisation du mot de passe,

# erreur HTTP 504).

# 

# \## Stack

# Java 17, Selenium 4.42.0, TestNG, Maven, Page Object Model, Chrome

# 

# \## Ce que couvre l'automatisation

# \- Connexion valide, invalide et champs vides

# \- Recherche d'employés

# \- Ajout d'un employé, champs obligatoires, upload de photo

# \- Valeurs limites (username) et règles du mot de passe (DataProvider)

# \- Suppression et annulation via une fenêtre modale

# \- Capture d'écran automatique en cas d'échec

# 

# \## Lancer les tests

# Prérequis : JDK 17, Maven, Google Chrome.

# 

# ```

# cd automation-selenium/automation-selenium

# mvn test

# ```

# 

# \## Limites connues

# La démo est publique et partagée : les données changent et certains

# résultats peuvent varier.

