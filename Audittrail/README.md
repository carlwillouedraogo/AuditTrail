# 📚 AuditTrail – Java Spring Boot Application

## 📖 Description

AuditTrail est une application backend développée en Java avec Spring Boot permettant d’enregistrer et de consulter des données liées à un système de journalisation (audit).

L’objectif est de mettre en place un mécanisme simple de traçabilité afin de stocker et récupérer des informations sur des actions effectuées dans une application.

---

## 🚀 Technologies utilisées

* Java
* Spring Boot
* Maven
* REST API
* MySQL

---

## ⚙️ Fonctionnalités

* Création de données (logs / entrées d’audit)
* Consultation des données enregistrées
* API REST pour interagir avec le système

---

## 🏗️ Architecture

Le projet suit une architecture en couches :

* **Controller** : gestion des requêtes HTTP
* **Service** : logique métier
* **Model** : entités

---

## ▶️ Lancer le projet

### 🔧 Prérequis

* Java 17 (ou version compatible)
* Maven
* MySQL

---

### 📥 Installation

```bash
git clone https://github.com/carlwillouedraogo/AuditTrail.git
cd AuditTrail/Audittrail
```

---

## ⚠️ Configuration de la base de données

Avant de lancer l'application, vous devez configurer votre connexion à MySQL.

📍 Ouvrez le fichier :

```bash
src/main/resources/application.properties
```

✏️ Modifiez les propriétés suivantes avec vos identifiants :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/audittrail
spring.datasource.username=VOTRE_USERNAME
spring.datasource.password=VOTRE_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

👉 Assurez-vous que :

* votre serveur MySQL est démarré
* la base de données `audittrail` existe (ou laissez `ddl-auto=update` la créer automatiquement selon la config)

---

## ▶️ Démarrage

```bash
mvn spring-boot:run
```

L'application sera accessible sur :

```bash
http://localhost:8080
```

---

## 📌 Remarques

* Vérifiez que le port 8080 est libre
* Vérifiez votre connexion à la base de données en cas d’erreur au démarrage

---
