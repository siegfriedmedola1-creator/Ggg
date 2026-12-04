# Faisabilité — MEGA VPN Cameroon

Dernière vérification documentaire : 4 décembre 2026.

## 1. Conclusion principale

La partie VPN est réalisable avec les API Android et des moteurs existants. La gratuité de l'accès mobile n'est pas une fonction cryptographique : elle exige un mécanisme commercial/réseau qui paie le trafic ou le fait explicitement sponsoriser par l'opérateur.

## 2. Fait commercial vérifié : MTN Cameroon Sponsored Data

La page officielle MTN Cameroon présente un service « Sponsored Data » permettant à une entreprise de prendre en charge la consommation de données MTN pour des applications et/ou sites définis, de sorte que les clients MTN y accèdent sans débiter leur propre forfait.

Tarifs affichés sur la page consultée (hors TVA et droits d'accises) :
- Mise en place du compte : 100 000 XAF
- Frais mensuels par défaut : 50 000 XAF
- Grille de volume affichée : 2,20 ; 2,14 ; 2,02 ; 1,89 ; 1,65 ; 1,53 ; 1,44 selon les tranches <25 GB, 25–100 GB, 100–300 GB, 300–500 GB, 500 GB–1 TB, 1–2 TB et >2 TB.

**À confirmer par écrit auprès de MTN avant tout budget :** l'unité exacte des tarifs variables, les conditions d'éligibilité, les protocoles autorisés, l'éventuelle prise en charge d'un trafic VPN/tunnel, le mode de mesure, le minimum contractuel et la couverture des applications. La page décrit le sponsoring de contenus/applications/sites spécifiques ; elle ne garantit pas que tout le trafic Internet routé dans un VPN soit sponsorisable.

Source : https://mtn.cm/fr/businesssolutions/sponsored-data/

## 3. Android VPN

Android fournit `VpnService` pour créer une interface TUN et échanger les paquets avec une passerelle VPN. L'application doit demander l'autorisation système, protéger le socket du tunnel contre la boucle VPN, gérer le service au premier plan sur les versions Android concernées et fermer proprement la connexion lors d'une révocation.

Sources :
- https://developer.android.com/develop/connectivity/vpn
- https://developer.android.com/reference/android/net/VpnService

## 4. Moteur recommandé pour le premier MVP

WireGuard est le choix initial recommandé pour un MVP : protocole moderne, code et bibliothèque Android disponibles, intégration documentée. Cela réduit le nombre de composants à maintenir. TCP/HTTP/SSL payloads et V2Ray ne sont pas nécessaires au premier jalon ; ils ne seront ajoutés que si un besoin autorisé et un cas de test précis le justifient.

Référence :
- https://github.com/WireGuard/wireguard-android
- https://git.zx2c4.com/wireguard-android

## 5. Cadre réglementaire

Le Cameroun dispose d'un cadre légal régissant les communications électroniques. Avant de commercialiser un service qui revend, fournit ou distribue de l'accès Internet, faire valider le modèle par un conseil local et demander une position écrite à l'ART / MINPOSTEL. Un partenariat de données sponsorisées ne doit pas être présumé équivalent à une autorisation générale de fournisseur d'accès.

Sources :
- https://www.minpostel.gov.cm/index.php/en/les-textes/telecoms-tic/lois-telecoms-tic/229-law-no-2010-013-of-21-december-2010-governing-electronic-communications-in-cameroon
- https://art.cm/sites/default/files/documents/Loi_2013-013_communications_electroniques.pdf

## 6. Questions commerciales à envoyer à MTN

1. Le Sponsored Data peut-il couvrir une application Android dont le trafic est acheminé via un tunnel VPN ?
2. Peut-on sponsoriser seulement des domaines/API de contrôle, ou également du trafic Internet tiers ?
3. Quels mécanismes d'identification/whitelisting, SDK, APN ou proxy sont exigés ?
4. Quel est le tarif exact par unité de volume et quelles taxes s'ajoutent ?
5. Quels sont les frais récurrents, minimums de consommation et conditions de résiliation ?
6. Le service est-il disponible pour les clients prépayés et dans toutes les zones de couverture ?
7. Quel environnement de test et quelles métriques de facturation sont fournis ?

## 7. Risques à ne pas masquer

- Un accès sponsorisé à l'application ne signifie pas que la navigation Internet générale est gratuite.
- Le VPN peut augmenter la consommation à cause de l'encapsulation et des keepalives.
- Une configuration SNI/Host/Payload ne donne pas à elle seule un accès Internet.
- Les opérateurs peuvent bloquer ou modifier leurs réseaux ; ne pas dépendre de configurations non documentées.
- Ne pas promettre « mégas gratuits » avant contrat, test terrain et vérification de facturation.


## 8. Restriction contractuelle MTN à prendre en compte

Les conditions générales d'abonnement MTN Cameroon consultées indiquent que l'abonné ne peut pas utiliser le service comme passerelle de réacheminement de trafic, gratuitement ou contre rémunération, sans autorisation préalable et écrite de MTNC. Elles interdisent également la revente commerciale de communications sans accord préalable.

Conséquence : le modèle MEGA VPN ne doit pas faire transiter le trafic d'utilisateurs par des SIM MTN ni proposer un mécanisme de réacheminement sur le réseau MTN sans autorisation écrite spécifique. Le projet doit obtenir une validation contractuelle explicite avant tout pilote utilisant un tunnel pour acheminer le trafic d'Internet tiers.

Source officielle : https://mtn.cm/fr/subscriber-terms-and-conditions/
