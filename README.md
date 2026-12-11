# Mini-Projet MVC & JEE — Gestion de Pharmacie

Application web de gestion de pharmacie développée en **Java (Servlets, JSP, EL)**, **JDBC** et **MySQL 8** selon une architecture MVC en couches (`web`, `service`, `dao`, `model`), sans framework applicatif.

## Prérequis
- **JDK** : version 17
- **Serveur d'applications** : Apache Tomcat 10.x (`jakarta.*`)
- **Base de données** : MySQL 8
- **IDE** : Eclipse IDE for Enterprise Java and Web Developers ou IntelliJ IDEA

## Installation et création de la base de données
1. Connectez-vous à MySQL 8 et créez un utilisateur dédié à l'application (exemple) :
   ```sql
   CREATE DATABASE pharmacie_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   CREATE USER 'pharmacie_user'@'localhost' IDENTIFIED BY 'CHANGE_ME_PASSWORD';
   GRANT ALL PRIVILEGES ON pharmacie_db.* TO 'pharmacie_user'@'localhost';
   FLUSH PRIVILEGES;
   ```
2. Exécutez les scripts SQL **dans cet ordre** sur la base vide :
   ```bash
   mysql -u pharmacie_user -p pharmacie_db < schema.sql
   mysql -u pharmacie_user -p pharmacie_db < data.sql
   ```

## Configuration de la connexion (`DataSource`)
Configurez la ressource JNDI / pool de connexions `DataSource` dans Tomcat (`context.xml` ou configuration du serveur) en utilisant des valeurs d'exemple :
- **Nom JNDI** : `jdbc/pharmacieDB`
- **URL JDBC** : `jdbc:mysql://localhost:3306/pharmacie_db?useSSL=false&serverTimezone=UTC`
- **Utilisateur** : `pharmacie_user`
- **Mot de passe** : `CHANGE_ME_PASSWORD` *(ne pas committer de vrai mot de passe dans le dépôt)*

## Compilation et déploiement sur Tomcat 10
1. Compilez le projet et générez l'archive `.war` depuis votre IDE ou outil de build.
2. Copiez le fichier `.war` dans le dossier `webapps/` de **Tomcat 10**.
3. Démarrez Tomcat 10 et accédez à l'application via le navigateur (ex. `http://localhost:8080/<nom-du-projet>/`).

## Comptes de démonstration
Les comptes suivants sont insérés dans `data.sql` pour les tests :
- **Administrateur** : `admin@pharmacie.local` / `Admin@123` *(exemple — à adapter selon `data.sql`)*
- **Pharmacien / Utilisateur** : `pharmacien@pharmacie.local` / `Pharma@123` *(exemple — à adapter selon `data.sql`)*

## Membres du binôme
- Membre 1 : `<Nom Prénom 1>`
- Membre 2 : `<Nom Prénom 2>`