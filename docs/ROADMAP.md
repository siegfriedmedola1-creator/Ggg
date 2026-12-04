# Feuille de route

## Phase 0 — Faisabilité et cadrage
- [x] Vérifier l'existence du service MTN Cameroon Sponsored Data.
- [x] Identifier les API Android VPN officielles.
- [x] Choisir un moteur VPN initial à évaluer (WireGuard).
- [ ] Obtenir de MTN une réponse écrite sur le trafic VPN/tunnel et le modèle de sponsoring.
- [ ] Obtenir les conditions commerciales détaillées et l'unité tarifaire.
- [ ] Étudier Orange et Camtel sur la base de réponses officielles.
- [ ] Valider le cadre réglementaire local.

## Phase 1 — MVP VPN sans promesse de gratuité
- [ ] Projet Android Kotlin compilable.
- [ ] Écran d'accueil simple avec bouton Connecter/Déconnecter.
- [ ] Demande de permission Android VPN.
- [ ] Intégration WireGuard avec profils de test contrôlés.
- [ ] Service au premier plan, notification persistante et arrêt propre.
- [ ] État réel : déconnecté, connexion, connecté, erreur.
- [ ] Test de connectivité Internet après établissement du tunnel.
- [ ] Affichage du serveur et des octets envoyés/reçus.

## Phase 2 — Mode expert
- [ ] Éditeur de profils.
- [ ] Import/export de fichiers de configuration.
- [ ] Validation des ports, hôtes et clés.
- [ ] Stockage chiffré des secrets.
- [ ] Avertissements avant activation d'un profil inconnu.

## Phase 3 — Financement des données
- [ ] Intégration uniquement après accord opérateur/sponsor.
- [ ] Identification des flux éligibles.
- [ ] Quotas et plafonds de dépenses côté serveur.
- [ ] Mesure indépendante de la consommation et rapprochement de facturation.
- [ ] Test sur SIM de test MTN, puis pilote réel avec consentement.

## Critères de sortie du MVP
- Build debug installable.
- Connexion VPN vérifiée sur Wi-Fi et données mobiles avec forfait actif.
- Aucune fuite DNS/IP lors des tests prévus.
- Déconnexion et révocation Android propres.
- Mesures de consommation cohérentes.
- Aucun affichage « gratuit » tant que la facturation sponsorisée n'est pas prouvée.
