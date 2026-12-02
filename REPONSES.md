# Réponses aux questions du TP

## 1. Modèle prédisant toujours « ham »

Sur ce jeu de données, environ 86,6 % des messages sont des `ham` et 13,4 % sont des `spam`. Un modèle qui prédit toujours `ham` obtiendrait donc une exactitude proche de **86,6 %**.

Cette exactitude est trompeuse : elle peut être élevée simplement parce que les messages normaux sont majoritaires. Elle ne montre pas la capacité du modèle à détecter les spams. Dans ce cas déséquilibré, la précision, le rappel et surtout le F1-score de la classe `spam` sont plus informatifs.

## 2. Erreur la plus grave pour un filtre anti-arnaque

Le **faux négatif** est généralement plus grave : un message d’arnaque est classé comme normal et peut donc tromper l’utilisateur. Un faux positif est moins dangereux, puisqu’un message normal est seulement signalé à tort.

Il faut surveiller en priorité le **rappel spam**, éventuellement avec le **F1-score spam** pour conserver aussi une bonne précision. Le seuil de classification peut être ajusté selon l’objectif du filtre.

## 3. Test d’un SMS d’arnaque en français

Un exemple à tester est : « Félicitations, vous avez gagné 10 000 €. Cliquez immédiatement sur ce lien pour recevoir votre prix ». Ce message doit être classé comme spam et présenter une forte probabilité de spam. Toutefois, les probabilités du modèle dépendent de données principalement anglaises : certains SMS d’arnaque en français peuvent être moins bien reconnus. Dans une application réelle, il faudrait entraîner ou adapter le modèle avec davantage de messages français.
