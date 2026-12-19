# 🌱 El meu hort

**El meu hort** és una aplicació per planificar i gestionar un hort des del mòbil: dibuixar bancals, organitzar cultius i quadres, registrar tasques i consultar informació meteorològica i agronòmica.

- **Aplicació web:** https://elmeuhort.lovable.app/
- **Repositori Android:** https://github.com/fcoca/hort-apk
- **Identificador Android:** `cat.elmeuhort.app`
- **Versió Android configurada:** 1.3 (`versionCode 4`)

## Funcionalitats

### Planificació
- Creació i gestió de diversos horts.
- Croquis dels bancals amb dimensions i distribució.
- Planificador per quadres per assignar cultius i calcular quantes plantes hi caben segons el marc de plantació.
- Catàleg de cultius amb informació agronòmica i compatibilitat entre cultius.

### Seguiment i tasques
- Registre de sembra, trasplantament, reg, adob, tractaments i collita.
- Agenda de tasques i recordatoris, amb exportació de tasques al calendari (`.ics`).
- Seguiment de collites i historial dels cultius.
- Registre de plagues i orientació sobre possibles tractaments.
- Informació sobre rotació de cultius i famílies botàniques.
- En retirar una planta morta o collida, es pot alliberar l'espai corresponent del croquis després de confirmar-ho. La collita parcial no modifica per si sola la distribució del croquis.

### Clima i orientació
- Consulta meteorològica i previsió.
- Dades de pluja i suport per registrar-la.
- Avisos i recomanacions relacionats amb les condicions meteorològiques.
- Agenda de reg, adob i collita.
- Informació de creixement i calendari de plantació.

### Dades i còpies de seguretat
- Ús inicial sense necessitat de crear un compte.
- Possibilitat de mantenir l'hort al dispositiu i de recuperar-lo mitjançant el sistema de còpia/codi de recuperació.
- Inici de sessió i sincronització al núvol per als usuaris que vulguin vincular el seu hort a un compte.

> **Recomanació:** fes còpies de seguretat periòdiques i conserva el codi de recuperació en un lloc segur. Comprova que la sincronització s'ha completat abans de confiar-hi com a única còpia.

## Instal·lació i ús

### Aplicació web / PWA
1. Obre https://elmeuhort.lovable.app/ al navegador del mòbil.
2. Fes servir l'opció **Instal·la l'aplicació** o **Afegeix a la pantalla d'inici**, si el navegador la mostra.
3. Pots començar a crear el teu hort sense registrar-te.

### Aplicació Android
L'APK Android es genera amb GitHub Actions. El workflow publica dos artefactes:
- `el-meu-hort-debug-apk`: APK de depuració.
- `el-meu-hort-release-apk`: APK release **sense signar**.

Per obtenir l'APK debug:
1. Ves a [GitHub Actions](https://github.com/fcoca/hort-apk/actions).
2. Obre l'execució completada del workflow **Build Android APK**.
3. A **Artifacts**, descarrega `el-meu-hort-debug-apk`.
4. Descomprimeix el ZIP i instal·la l'APK al dispositiu Android.

El workflow s'executa automàticament quan hi ha un push a `main`, i també es pot iniciar manualment amb **Run workflow**.

**Actualitzacions:** Android només permet actualitzar una instal·lació existent si la signatura de l'APK nou coincideix amb la de l'APK instal·lat. El workflow desa en memòria cau la clau debug per intentar mantenir aquesta continuïtat. No desinstal·lis l'aplicació si Android rebutja l'actualització abans d'haver fet una còpia de seguretat de les dades locals.

## Desenvolupament i compilació

### Requisits
- Node.js 24
- Java JDK 21
- Android SDK i eines de compilació compatibles
- npm

### Compilar l'APK localment
Des de l'arrel del repositori:

```bash
npm ci
mkdir -p www
cp *.html *.js *.json *.png *.css *.sql *.md www/ 2>/dev/null || true
npx cap sync android
cd android
chmod +x gradlew
./gradlew assembleDebug
```

L'APK debug es genera a:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

Per generar el paquet release sense signar:

```bash
cd android
./gradlew assembleRelease
```

Sortida: `android/app/build/outputs/apk/release/app-release-unsigned.apk`.

### GitHub Actions
Workflow: `.github/workflows/build-apk.yml`.

El procés:
1. Prepara Node.js 24 i Java 21.
2. Restaura la clau debug persistent amb `actions/cache`.
3. Instal·la dependències amb `npm ci`.
4. Copia els recursos web a `www/`.
5. Genera les icones Android a partir de l'asset original del repositori.
6. Executa `npx cap sync android`.
7. Compila i publica els APK debug i release sense signar.

## Estructura principal

| Ruta | Contingut |
|---|---|
| `android/` | Projecte natiu Android i configuració Gradle |
| `android/app/src/main/java/.../MainActivity.java` | Activitat Android i ajustos d'integració amb el WebView |
| `.github/workflows/build-apk.yml` | Automatització de compilació i publicació dels APK |
| `assets/original-garden-icon.webp.b64` | Icona original codificada en Base64 per al procés de build |
| `package.json` i `package-lock.json` | Dependències i configuració Node/Capacitor |

Els fitxers web es copien des de l'arrel del repositori a `www/` durant el workflow. La versió web publicada i el projecte Android tenen processos de publicació diferenciats.

## Serveis i seguretat

L'aplicació integra serveis externs per a determinades funcions, com ara dades meteorològiques i sincronització. La disponibilitat pot dependre de la connexió i de la configuració dels serveis.

No publiquis claus API, contrasenyes, tokens ni altres secrets al repositori. Les credencials han d'estar configurades com a secrets o variables protegides del servei corresponent.

## Versió Android

La versió nativa es defineix a `android/app/build.gradle`:
- `versionName`: versió visible per a l'usuari.
- `versionCode`: número enter que Android utilitza per comparar actualitzacions.

Configuració actual:
- `versionName = "1.3"`
- `versionCode = 4`

## Autoria

**El meu hort** — Ferran Coca Verdaguer  
Contacte: fcoca.verdaguer@gmail.com

Tots els drets reservats. No es permet reproduir, copiar, modificar, distribuir ni reutilitzar aquesta aplicació, totalment o parcialment, sense autorització prèvia i expressa de l'autor.
