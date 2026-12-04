# État réel de l'implémentation

Dernière mise à jour : 4 décembre 2026.

## Compilation vérifiée

- GitHub Actions `Android CI` : succès sur le commit `3d95fa6464cfebdb392f31479d8e64d8ae164b1a`.
- Tâche `gradle assembleDebug` : succès.
- Artefact `mega-vpn-debug` généré (APK debug, environ 7,4 Mo).
- Cette vérification confirme la compilation, pas l'installation ni le fonctionnement d'un tunnel sur appareil.

## Base Android

- Configuration Gradle Kotlin DSL.
- Module Android natif Kotlin.
- Écran d'accueil avec bouton CONNECTER.
- Panneau Mode Expert (interface provisoire, non connecté au moteur).
- GitHub Actions pour compiler l'APK debug.
- Dépendance officielle WireGuard Android ajoutée : `com.wireguard.android:tunnel:1.0.20260102`.
- Core library desugaring activé selon les instructions du projet WireGuard.

## Ce qui reste à faire avant un vrai tunnel

- Implémenter le service Android VPN qui respecte le cycle de vie système.
- Implémenter l'interface `Tunnel` et initialiser le backend WireGuard.
- Définir le format d'import du profil WireGuard et le valider.
- Demander l'autorisation via `VpnService.prepare()`.
- Gérer la connexion/déconnexion sur un thread d'arrière-plan.
- Afficher l'état réel du tunnel et les erreurs.
- Déclarer le service VPN dans le manifeste avec `BIND_VPN_SERVICE`.
- Ajouter la notification persistante et les règles de premier plan compatibles Android ciblé.
- Ajouter des tests unitaires de validation de profil et des tests instrumentés.

## Limites actuelles — ne pas présenter comme terminé

- Le bouton CONNECTER ne démarre pas encore WireGuard.
- Le panneau Expert est une maquette ; ses champs ne sont pas enregistrés ni appliqués.
- Aucun endpoint/serveur VPN n'est provisionné.
- Aucun profil client WireGuard valide n'est disponible dans le dépôt.
- Aucun partenariat de données sponsorisées n'est confirmé.
- Un APK debug a été généré par CI, mais il n'a pas encore été installé ni testé sur un appareil.

## Règle de sécurité

Ne jamais committer de clé privée, de fichier de configuration contenant une clé privée, de mot de passe ou de jeton d'accès. Les profils de test doivent utiliser des secrets factices et être injectés localement ou distribués de manière sécurisée.

## Prochaine étape

Implémenter le service Android et le cycle d'autorisation, puis relier le backend WireGuard à un profil de test. La connexion ne pourra être validée qu'avec un serveur contrôlé et une configuration de test fonctionnelle.
