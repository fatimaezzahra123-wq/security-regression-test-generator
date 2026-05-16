# security-regression-test-generator
# 🛡️ Security Regression Test Generator
### Projet 13 — DevSecOps | Application Android Native

---

## 📌 Description

Application Android qui génère automatiquement des tests de sécurité JUnit à partir d'une description de vulnérabilité, intégrés dans un pipeline CI/CD GitHub Actions avec Security Gate.

> **Objectif** : Empêcher le retour de vulnérabilités corrigées dans le code Android.

---

## 🎯 Problème résolu

Sans cet outil :
- Un dev corrige une faille ✅
- 2 semaines après, la faille revient ❌
- Personne ne le détecte 😱

Avec cet outil :
- La faille est décrite → test généré automatiquement ✅
- Le test surveille la faille pour toujours ✅
- Si la faille revient → **BUILD BLOQUÉ** ✅

---

## 📱 Fonctionnalités

| Écran | Fonctionnalité |
|---|---|
| 🏠 **Accueil** | Point d'entrée de l'application |
| ⚡ **Nouveau Finding** | Décris une faille → test JUnit généré automatiquement |
| 🚦 **Pipeline CI/CD** | Simulation du Security Gate avec build bloqué |
| 📊 **Security Score** | Score de sécurité 0-100 selon les vulnérabilités |

---

## 🔍 Vulnérabilités détectées

| Catégorie | Description | Sévérité |
|---|---|---|
| **Permissions** | Permissions dangereuses non contrôlées | 🔴 CRITICAL |
| **Cleartext / Secrets** | Tokens stockés en clair | 🔴 CRITICAL |
| **Logs** | Données sensibles dans les logs Android | 🟠 HIGH |
| **Exported Components** | Activities sans permission requise | 🟠 HIGH |
| **SQL Injection** | Requêtes SQL non paramétrées | 🔴 CRITICAL |
| **Insecure Storage** | Stockage sans chiffrement | 🟠 HIGH |

---

---

## ⚙️ Pipeline GitHub Actions

Le pipeline se déclenche automatiquement à chaque **push** sur `main` :
📥 Checkout code
↓
🔍 Scan hardcoded secrets
↓
🔒 Scan cleartext HTTP
↓
🔑 Scan exposed API keys
↓
📋 Scan SQL Injection patterns
↓
🛡️ Security Gate
↓
✅ Build APK (si tout passe)

### Security Gate
- ✅ **BUILD AUTORISÉ** → Aucune vulnérabilité critique
- ❌ **BUILD BLOQUÉ** → Vulnérabilité détectée

---

## 📊 Score de sécurité

| Score | Statut | Signification |
|---|---|---|
| 80-100 | ✅ BON | Application bien sécurisée |
| 50-79 | ⚠️ MOYEN | Vulnérabilités moyennes détectées |
| 0-49 | ❌ CRITIQUE | Vulnérabilités critiques — build bloqué |

**Formule** :
score = 100 - (CRITICAL×25) - (HIGH×10) - (MEDIUM×5) - (LOW×2)
