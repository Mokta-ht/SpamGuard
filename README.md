# SpamGuard

## Équipe

- **Moktar haman tchiouto** — ITT3-IR
- **Doukna israel salem** — ITT3-RC

SpamGuard est une application de détection de SMS frauduleux basée sur TF-IDF et scikit-learn. Elle comprend un modèle de machine learning, une API FastAPI et une application Android Java.

## Installation Python

```powershell
python -m venv .venv
.venv\Scripts\activate
pip install -r requirements.txt
```

## Entraîner le modèle

```powershell
python ml/train.py
```

Le script génère :

- `ml/modele/spam_model.joblib`
- `ml/modele/metrics.json`

## Lancer l'API

Depuis la racine du projet :

```powershell
python -m uvicorn api.main:app --reload --host 0.0.0.0 --port 8000
```

Documentation Swagger : http://localhost:8000/docs

L'émulateur Android utilise `http://10.0.2.2:8000/`. Sur un appareil physique, remplacez l'adresse dans `app/src/main/java/com/spamguard/network/RetrofitClient.java` par l'adresse réseau de l'ordinateur exécutant l'API.

## Résultats obtenus

Répartition du jeu de données : **86,6 % ham**, **13,4 % spam**, avec 5 574 messages.

| Modèle | Exactitude | Précision spam | Rappel spam | F1 spam |
|---|---:|---:|---:|---:|
| Naive Bayes | 98,74 % | 99,27 % | 91,28 % | 95,10 % |
| Régression logistique | 98,30 % | 93,90 % | 93,30 % | 93,60 % |

Le modèle retenu est **Naive Bayes**, car il obtient le meilleur score F1 sur la classe spam.

## Routes API

- `GET /api/sante` : vérifie que l'API fonctionne.
- `GET /api/modele` : retourne les métriques du modèle.
- `POST /api/analyser` : accepte `{"texte":"..."}` et retourne `spam`, `label` et `probabilite_spam`.

Le texte doit contenir entre 1 et 1 000 caractères. Une requête invalide retourne HTTP 422.

## Application Android

Le dossier `app/` contient l'application Java/MVVM Android, construite avec Retrofit. Elle permet d'envoyer un SMS à l'API et affiche l'historique des analyses.

Ouvrez la racine du projet dans Android Studio, synchronisez Gradle, démarrez l'API, puis lancez l'application sur un émulateur ou un appareil.

## Structure du projet

```text
SpamGuard/
├── ml/
│   ├── data/
│   ├── modele/
│   └── train.py
├── api/main.py
├── app/
├── android/
├── README.md
├── REPONSES.md
└── requirements.txt
```
