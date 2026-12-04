# MEGA VPN Cameroon

Application Android VPN orientée simplicité : un bouton **Connecter** en mode automatique, avec un mode expert pour les configurations réseau.

## Objectif produit

Fournir une connexion VPN fiable au Cameroun et permettre, lorsque le financement est activé, un accès Internet dont le trafic est payé par un sponsor ou un opérateur plutôt que par le forfait mobile personnel de l'utilisateur.

> Un VPN ne crée pas de données mobiles gratuites. Le trafic doit être explicitement sponsorisé, financé ou couvert par un accord opérateur. Aucun contournement de facturation ou exploitation de faille opérateur n'est prévu.

## Modes

- **Automatique** : détection du réseau, sélection d'un profil autorisé, sélection du serveur, connexion et vérification de l'accès Internet.
- **Expert** : paramètres de tunnel, hôte, port, SNI, proxy et import/export de profils. Les champs ne seront jamais interprétés comme une autorisation de contourner les contrôles d'un opérateur.

## Cibles initiales

- Android natif (Kotlin)
- Android `VpnService`
- Moteur WireGuard en priorité pour le premier transport VPN
- Backend de contrôle minimal pour profils, état des serveurs et quotas sponsorisés
- MTN Cameroon en premier pilote de données sponsorisées, puis étude Orange et Camtel

## Sécurité

- Pas de secrets, clés privées ou identifiants dans Git.
- Configurations signées et validées côté serveur.
- TLS pour le plan de contrôle.
- Aucun journal du contenu du trafic.
- Mesure des octets réellement transférés et affichage clair de la consommation.
- Déconnexion propre et gestion des révocations Android.

## État

Phase 0 — cadrage et faisabilité. Le dépôt ne doit pas prétendre fournir des mégas gratuits tant qu'un financement de données et un test réel opérateur ne sont pas confirmés.

Voir [docs/FEASIBILITY.md](docs/FEASIBILITY.md) et [docs/ROADMAP.md](docs/ROADMAP.md).
