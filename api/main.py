import json
from pathlib import Path
from typing import Annotated, Any

import joblib
from fastapi import FastAPI, Request
from fastapi.exceptions import RequestValidationError
from fastapi.responses import JSONResponse
from pydantic import BaseModel, StringConstraints

ROOT_DIR = Path(__file__).resolve().parents[1]
DOSSIER_MODELE = ROOT_DIR / "ml" / "modele"
MODELE_PATH = DOSSIER_MODELE / "spam_model.joblib"
METRIQUES_PATH = DOSSIER_MODELE / "metrics.json"

if not MODELE_PATH.is_file():
    raise RuntimeError(f"Modèle introuvable : {MODELE_PATH}")
if not METRIQUES_PATH.is_file():
    raise RuntimeError(f"Métriques introuvables : {METRIQUES_PATH}")

modele = joblib.load(MODELE_PATH)
metriques = json.loads(METRIQUES_PATH.read_text(encoding="utf-8"))
INDEX_SPAM = list(modele.classes_).index("spam")

app = FastAPI(
    title="SpamGuard API",
    version="1.0",
    description="Détection de SMS frauduleux (TP Sup'Ptic)",
)


class RequeteAnalyse(BaseModel):
    texte: Annotated[
        str,
        StringConstraints(strip_whitespace=True, min_length=1, max_length=1000),
    ]


class ReponseAnalyse(BaseModel):
    spam: bool
    label: str
    probabilite_spam: float


@app.exception_handler(RequestValidationError)
async def erreur_validation(request: Request, exc: RequestValidationError):
    return JSONResponse(
        status_code=422,
        content={
            "status": 422,
            "message": "Le texte doit contenir entre 1 et 1000 caractères.",
        },
    )


@app.get("/api/sante")
def sante() -> dict[str, str]:
    return {"statut": "ok"}


@app.get("/api/modele")
def infos_modele() -> dict[str, Any]:
    return metriques


@app.post("/api/analyser", response_model=ReponseAnalyse)
def analyser(requete: RequeteAnalyse) -> ReponseAnalyse:
    p_spam = float(modele.predict_proba([requete.texte])[0][INDEX_SPAM])
    est_spam = bool(modele.predict([requete.texte])[0] == "spam")
    return ReponseAnalyse(
        spam=est_spam,
        label="spam" if est_spam else "ham",
        probabilite_spam=round(p_spam, 4),
    )
