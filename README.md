<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg">
    <img src=".github/assets/banner-light.svg" alt="Kerbos" width="100%">
  </picture>
</p>

<p align="center">
  <b>Vos codes 2FA sur tous vos appareils Android, synchronisés par votre propre Nextcloud.</b><br>
  TOTP, HOTP et Steam · coffre chiffré AES-256-GCM · fusion sans perte entre appareils
</p>

<p align="center">
  <a href="https://github.com/0x80070006/kerbos/releases/latest"><img alt="version" src="https://img.shields.io/github/v/release/0x80070006/kerbos?style=flat-square&label=version&color=A78BFA&labelColor=1B2130"></a>
  <img alt="Android 8+" src="https://img.shields.io/badge/Android-8%2B-1B2130?style=flat-square">
  <img alt="licence MIT" src="https://img.shields.io/badge/licence-MIT-1B2130?style=flat-square">
</p>

<p align="center">
  <a href="#installation">Installation</a> ·
  <a href="#synchronisation-nextcloud">Synchronisation</a> ·
  <a href="#importer-et-exporter">Import / export</a> ·
  <a href="#compiler">Compiler</a>
</p>

<p align="center">
  <img src="screenshots/01-verrouillage.png" width="200" alt="Écran de verrouillage">
  <img src="screenshots/02-accueil.png" width="200" alt="Liste des codes">
  <img src="screenshots/13-accueil-sombre.png" width="200" alt="Liste des codes en thème sombre">
  <img src="screenshots/06-synchro.png" width="200" alt="Réglages de synchronisation Nextcloud">
</p>

## Pourquoi Kerbos

Aegis garde vos codes sur un seul téléphone. Kerbos reprend son approche (coffre local chiffré,
aucun compte) et ajoute ce qui manque quand on a plusieurs appareils : une synchronisation
chiffrée de bout en bout via un Nextcloud que vous contrôlez, avec fusion compte par compte.

## Fonctionnalités

| | |
|---|---|
| **Coffre chiffré** | AES-256-GCM, clé maître aléatoire déverrouillée par mot de passe (PBKDF2-SHA256, 210 000 itérations) ou biométrie forte. |
| **Ajout rapide** | QR code, image ou capture d'écran, saisie manuelle, liens `otpauth://`, exports Google Authenticator. |
| **Icônes automatiques** | Environ 3 500 icônes Simple Icons, celle de l'émetteur est proposée en premier. |
| **Synchronisation** | Un fichier chiffré sur votre Nextcloud, fusion compte par compte, suppressions propagées. |
| **Import et export** | Aegis, 2FAS, andOTP, Bitwarden, FreeOTP+, Raivo, Ente Auth, Proton. Format détecté automatiquement. |
| **Confidentialité** | Blocage des captures d'écran, codes masqués, effacement du presse-papier, verrouillage automatique. |

Et aussi : thème clair, sombre ou AMOLED, couleurs Material You, taille des codes, liste
compacte, tri, affichage du code suivant, vibrations, rappel périodique du mot de passe.

## Installation

1. Téléchargez l'APK depuis la [dernière version](https://github.com/0x80070006/kerbos/releases/latest).
2. Installez-le (autorisez les sources inconnues une fois).
3. Choisissez un mot de passe, activez la biométrie si vous le souhaitez, puis importez vos codes existants.

## Synchronisation Nextcloud

Kerbos écrit un seul fichier, `<dossier>/kerbos-vault.json`, sur votre Nextcloud. Il est chiffré
de bout en bout avec une **phrase de synchronisation** commune à vos appareils : Nextcloud ne voit
jamais vos secrets.

**Fusion sans perte**

- Chaque compte a un identifiant unique et un horodatage : la modification la plus récente l'emporte, compte par compte.
- Les suppressions se propagent (pierres tombales conservées 180 jours).
- L'envoi est conditionné à l'ETag (`If-Match`) : si un autre appareil a écrit entre-temps, le cycle recommence et rien n'est écrasé.

**Quand ?** Au déverrouillage, après chaque modification, au retour dans l'app et
périodiquement (de 30 s à 15 min). Option « Wi-Fi uniquement ».

**Configuration** : *Paramètres › Synchronisation Nextcloud*, puis l'adresse du serveur,
l'identifiant, un **mot de passe d'application** (Nextcloud › Paramètres personnels › Sécurité),
le dossier et la phrase de synchronisation. Le bouton **Tester** affiche un diagnostic détaillé.
HTTPS obligatoire. Les autorités de certification installées par l'utilisateur sont acceptées.

## Importer et exporter

| | Formats |
|---|---|
| **Import** | Aegis, 2FAS, andOTP (chiffrés ou non), Bitwarden et Bitwarden Authenticator, FreeOTP+, Raivo, Ente Auth et Proton (liens `otpauth://`), sauvegardes Kerbos. Doublons ignorés. |
| **Export** | Sauvegarde Kerbos chiffrée, Aegis chiffré ou non (réimportable dans Aegis), liste `otpauth://`, QR codes Google Authenticator. |

<details>
<summary>Autres captures</summary>
<br>
<p align="center">
  <img src="screenshots/04-edition.png" width="200" alt="Édition d'un compte">
  <img src="screenshots/10-icones.png" width="200" alt="Choix de l'icône">
  <img src="screenshots/05-parametres.png" width="200" alt="Paramètres">
  <img src="screenshots/08-import-export.png" width="200" alt="Import et export">
</p>
</details>

## Compiler

La toolchain portable est dans `.toolchain/` (JDK 17, SDK Android 34, Gradle 8.9) :

```bash
./build.sh testReleaseUnitTest assembleRelease
```

L'APK sort dans `app/build/outputs/apk/release/app-release.apk`. Les tests unitaires couvrent
scrypt (RFC 7914), TOTP (RFC 6238), les formats d'import et d'export et la fusion. La signature
utilise `keystore.properties` et `keystore/kerbos-release.jks`, hors dépôt.

## Signaler un problème

Ouvrez une [issue](https://github.com/0x80070006/kerbos/issues) avec la version de Kerbos, le
modèle du téléphone, la version d'Android et, pour la synchronisation, le résultat du bouton
**Tester** (sans votre mot de passe).

## Licence

Code : [MIT](LICENSE). Icônes : [Simple Icons](https://simpleicons.org) (CC0), les logos restent
des marques de leurs propriétaires.
