
"""FastAPI service used by the SpamGuard Android application."""
import json
from pathlib import Path
from typing import Any

import joblib
from fastapi import FastAPI
from pydantic import BaseModel, Field, field_validator

ROOT_DIR = Path(__file__).resolve().parents[1]
MODEL_DIR = ROOT_DIR / "ml" / "modele"
MODEL_PATH = MODEL_DIR / "spam_model.joblib"
METRICS_PATH = MODEL_DIR / "metrics.json"

app = FastAPI(title="SpamGuard API", version="1.0.0")


class AnalysisRequest(BaseModel):
    texte: str = Field(min_length=1, max_length=1000)

    @field_validator("texte")
    @classmethod
    def texte_non_vide(cls, value: str) -> str:
        if not value.strip():
            raise ValueError("Le texte ne peut pas être vide.")
        return value


class AnalysisResponse(BaseModel):
    spam: bool
    label: str
    probabilite_spam: float


def load_model() -> Any:
    if not MODEL_PATH.is_file():
        raise RuntimeError(f"Modèle introuvable : {MODEL_PATH}")
    return joblib.load(MODEL_PATH)


model = load_model()
spam_class_index = list(model.classes_).index("spam")


@app.get("/api/sante")
def health() -> dict[str, str]:
    return {"statut": "ok"}


@app.get("/api/modele")
def model_info() -> dict[str, Any]:
    if not METRICS_PATH.is_file():
        raise RuntimeError(f"Métriques introuvables : {METRICS_PATH}")
    with METRICS_PATH.open(encoding="utf-8") as metrics_file:
        return json.load(metrics_file)


@app.post("/api/analyser", response_model=AnalysisResponse)
def analyze(request: AnalysisRequest) -> AnalysisResponse:
    probability = float(model.predict_proba([request.texte])[0][spam_class_index])
    is_spam = bool(model.predict([request.texte])[0] == "spam")
    return AnalysisResponse(
        spam=is_spam,
        label="spam" if is_spam else "ham",
        probabilite_spam=probability,
    )
