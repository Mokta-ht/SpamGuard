# SpamGuard

SpamGuard est un projet de détection de SMS frauduleux utilisant TF-IDF et des classificateurs scikit-learn.

## Installation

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

## Lancer l’API

```powershell
cd api
uvicorn main:app --reload --host 0.0.0.0 --port 8000
```

Documentation Swagger : http://localhost:8000/docs

## Résultats obtenus

Répartition du jeu de données : **86,6 % ham**, **13,4 % spam**, avec 5 574 messages.

| Modèle | Exactitude | Précision spam | Rappel spam | F1 spam |
|---|---:|---:|---:|---:|
| Naive Bayes | 98,74 % | 99,27 % | 91,28 % | 95,10 % |
| Régression logistique | 98,30 % | 93,90 % | 93,30 % | 93,60 % |

Le modèle retenu est **Naive Bayes**, car il obtient le meilleur score F1 sur la classe spam.

## Structure du projet

```text
SpamGuard/
├── ml/
│   ├── data/
│   ├── modele/
│   └── train.py
├── api/
├── android/
├── README.md
├── REPONSES.md
└── requirements.txt
```
