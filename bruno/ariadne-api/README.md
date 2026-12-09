# Ariadne API — Bruno

Cette collection contient les requêtes HTTP de développement pour l'API Ariadne.

## Utilisation

1. Démarrer PostgreSQL avec Docker Compose.
2. Démarrer le backend avec la configuration IntelliJ `Ariadne Spring Boot`.
3. Ouvrir le dossier `bruno/ariadne-api` dans Bruno.
4. Sélectionner l'environnement `local`.

La variable `baseUrl` pointe vers `http://localhost:8080`.

Les requêtes seront classées par fonctionnalité, par exemple :

```text
projects/
  create-project.bru
  get-project.bru
```
