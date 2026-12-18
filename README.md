# QA Portfolio

Portfolio de tests QA : tests manuels, automatisation UI avec Selenium WebDriver et automatisation d'API avec REST Assured.

## Structure du repo

```
qa-portfolio/
├── orangehrm/
│   ├── manual-testing/        # Scénarios et test cases
│   └── automation-selenium/   # Tests UI (Java, Selenium WebDriver, TestNG)
├── api-testing/
│   └── restful-booker/        # Tests API (Java, REST Assured, TestNG)
└── README.md
```

---

## OrangeHRM

Tests manuels et automatisés sur la [démo publique OrangeHRM](https://opensource-demo.orangehrmlive.com).

### Périmètre

- 13 scénarios de test : Authentication, PIM, Leave, Buzz
- 51 test cases détaillés : Login (14) et PIM (37)
- 24 test cases automatisés

### Résultats des tests manuels

50 Passed, 1 Failed : TC-LOGIN-12 (réinitialisation du mot de passe, erreur HTTP 504).

### Stack

Java 17, Selenium WebDriver 4.42.0, TestNG 7.12.0, Maven, Page Object Model, Chrome

### Ce que couvre l'automatisation

- Connexion valide, invalide et champs vides
- Recherche d'employés
- Ajout d'un employé, champs obligatoires, upload de photo
- Valeurs limites (username) et règles du mot de passe (DataProvider)
- Suppression et annulation via une fenêtre modale
- Capture d'écran automatique en cas d'échec

### Lancer les tests

Prérequis : JDK 17, Maven, Google Chrome.

```
cd orangehrm/automation-selenium
mvn test
```

### Limites connues

La démo est publique et partagée : les données changent et certains résultats peuvent varier.

---

## API Testing : Restful Booker

Automatisation des tests de l'API [Restful Booker](https://restful-booker.herokuapp.com) (gestion de réservations), après des tests exploratoires avec Postman.

### Stack

Java 17, REST Assured, TestNG, Maven

### Ce que couvre l'automatisation

- Opérations CRUD : création, lecture, modification complète (PUT), modification partielle (PATCH) et suppression (DELETE) d'une réservation
- Authentification par token, centralisée dans une classe utilitaire
- Sérialisation et désérialisation JSON avec des POJO
- Request et Response Specifications réutilisables
- Enchaînement des tests (création, puis lecture, modification et suppression avec l'id obtenu)
- Tests paramétrés avec DataProvider
- Vérification des codes HTTP et du contenu des réponses JSON

### Lancer les tests

Prérequis : JDK 17, Maven.

```
cd api-testing/restful-booker
mvn test
```

### En cours

- Tests négatifs (données invalides, token absent ou invalide)
- Configuration externalisée (`config.properties`)
- Validation de schéma JSON
- Rapports Allure et exécution automatique avec GitHub Actions

### Limites connues

L'API Restful Booker est publique et partagée : les données sont réinitialisées régulièrement et les temps de réponse peuvent varier.

---

## Auteure

Fatima-Zahra Makroum
[GitHub](https://github.com/fatima-Zahra-MAKROUM)
