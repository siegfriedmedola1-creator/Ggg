# État réel de l'implémentation

## Commit de démarrage Android

Le dépôt contient maintenant une première coquille Android Kotlin :
- configuration Gradle ;
- module Android ;
- écran d'accueil ;
- bouton CONNECTER avec blocage explicite tant qu'aucun serveur et financement ne sont configurés ;
- panneau Mode Expert (maquette uniquement) ;
- workflow GitHub Actions pour compiler l'APK debug.

## Ce qui n'est PAS encore implémenté

- Aucun tunnel VPN réel.
- Aucun service Android `VpnService`.
- Aucun moteur WireGuard embarqué.
- Aucun serveur VPN provisionné.
- Aucun accès sponsorisé MTN/Orange/Camtel.
- Aucun APK n'a encore été compilé ou testé sur un téléphone.

Le bouton ne simule donc pas une connexion. C'est volontaire : l'interface indique clairement l'absence de configuration.

## Prochaine étape technique

Intégrer le moteur WireGuard Android après validation de sa version, de son API et de ses exigences de compilation. Puis implémenter le service VPN, la gestion de permission Android, les notifications, l'état du tunnel, les tests de fuite DNS/IP et la mesure de trafic.
