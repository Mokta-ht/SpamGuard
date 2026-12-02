# SpamGuard

SpamGuard is an Android application that checks SMS text with a FastAPI
classification service. The Android client is Java/MVVM and uses Retrofit.

## Run the API

From the repository root, install `requirements.txt` and start the service:

```powershell
python -m pip install -r requirements.txt
python -m uvicorn api.main:app --host 0.0.0.0 --port 8000
```

The API exposes `GET /api/sante`, `GET /api/modele`, and
`POST /api/analyser` with `{"texte":"..."}`. Text must contain 1 to 1,000
characters; invalid requests receive HTTP 422.

The Android emulator connects through `10.0.2.2:8000`. On a physical device,
change `BASE_URL` in `app/src/main/java/com/spamguard/network/RetrofitClient.java`
to the host computer's reachable address. The development API uses HTTP;
deploy behind HTTPS before using it outside a trusted local network.

## Build the Android app

Open the repository root in Android Studio and sync the Gradle project, or run
`gradle :app:assembleDebug` where Gradle and the Android SDK are installed.
The model was trained on SMS Spam Collection, which is English-heavy; results
on French scam messages may be less reliable.