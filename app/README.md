# MediMate

MediMate és una aplicació Android feta amb Kotlin i Material 3 per ajudar a recordar la presa de medicaments. Es va fer a l'ITIC Barcelona en parella, i cada membre va pujar commits en dies diferents.

## Estructura de l'aplicació

- `SplashActivity`: pantalla d'inici amb animació. Obre `LoginActivity`.
- `LoginActivity` i `RegisterActivity`: inici de sessió i registre amb validació.
- `MainActivity`: conté el menú inferior i canvia entre els fragments Avui, Medicació, Cuidador i Ajustos.
- `TodayFragment`, `MedicamentsFragment`, `CaregiverFragment` i `SettingsFragment`: les pantalles del menú.
- `NewMedicationFragment`: pantalla per afegir, modificar o eliminar un medicament.

## Activitat 06: llistes, esdeveniments i tema fosc

- Les llistes usen un `RecyclerView` amb un `Adapter` i un `ViewHolder`. L'`Adapter` crea i omple les files, i el `ViewHolder` guarda les vistes d'una fila i té el mètode `bind()`.
- Els elements tenen esdeveniments de clic i de clic llarg.
- S'han afegit descripcions de contingut (`contentDescription`) als botons i icones.
- A Ajustos hi ha un interruptor per canviar entre tema clar i fosc. L'opció es guarda amb `SharedPreferences` i `MediMateApp` l'aplica en obrir l'aplicació.

## Activitat 07.1: validació amb ViewModel

- `LoginViewModel` i `RegisterViewModel` guarden l'estat de les pantalles amb `LiveData`. Les activitats observen aquest estat i mostren els errors.
- S'utilitza `ViewBinding` per accedir a les vistes.
- Els errors es guarden com a identificador de text (`Int?`). Si el valor és `null`, no hi ha error.

## Activitat 07.2: filtre, modificació i ViewModel compartit

### Models de dades
- `Medicament`: id, nom, motiu, si és a hores fixes, màxim i notes. L'hora no forma part del medicament, perquè pertany a la presa.
- `Dosi`: id, hora, nom, detall i si ja s'ha près.
- `DiaCuidador`: nom del dia, si tot està pres i si és avui.

### ViewModels
- `MedicamentsViewModel`: guarda la llista de medicaments, el text de cerca i el motiu seleccionat. També fa el filtratge, desa, modifica i elimina. Es comparteix entre `MainActivity`, `MedicamentsFragment` i `NewMedicationFragment` amb `by viewModels()` i `by activityViewModels()`. Així no es perden les dades ni els filtres en canviar de pestanya.
- `DosisViewModel`: guarda les preses del dia, el filtre i marca una presa com a feta.
- `CaregiverViewModel`: guarda els dies que mostra el mode cuidador.

### Adapter i Holder
- L'`Adapter` rep la llista i la mostra. El mètode `actualitzarLlista()` canvia la llista i avisa el `RecyclerView` amb `notifyDataSetChanged()`.
- El `Holder` (`MedicamentViewHolder`, `DosiViewHolder` i `DiaViewHolder`) té el mètode `bind()`, que posa les dades a la fila i assigna els esdeveniments.

### Filtres
- A Medicació es filtra per dos criteris combinats: el text de cerca (coincidència amb el nom o el motiu) i un xip de motiu. El `ViewModel` aplica els dos criteris i publica la llista filtrada. El fragment la mostra a l'`Adapter`.
- A Avui hi ha un filtre per estat: Pendents, Preses o Totes.
- En tornar a una pantalla, el fragment recupera el text i el xip des del `ViewModel`.

### Modificar medicaments
- El botó d'afegir obre el formulari buit. En tocar un medicament, s'obre amb les dades i es poden modificar o eliminar.
- Abans d'eliminar, es demana confirmació amb un diàleg.
- Mentre s'edita, `MainActivity` amaga el menú inferior observant `editant`.
- El motiu es tria d'una llista desplegable. Els camps tenen un `hint` i un text d'exemple (`placeholderText`).

### Marcar preses
- El botó "Ho he près" obre un diàleg de confirmació (`ConfirmDoseDialogFragment`). Si es confirma, el `ViewModel` marca la presa i la llista s'actualitza.

### Validació
- L'objecte `Validador` conté totes les comprovacions de nom, correu, contrasenya, nom del medicament i motiu. Així no hi ha codi repetit entre els `ViewModels`.
- La contrasenya demana almenys 8 caràcters, una lletra i un número. El correu es comprova de forma més completa.
- Els errors es mostren mentre s'escriu, amb `doAfterTextChanged`.
- Els resultats de login, registre i desat són esdeveniments que es consumeixen (`resultatConsumit()` i `desatConsumit()`), perquè no es repeteixin en girar la pantalla.

### Responsabilitats
- `MainActivity`: contenidor dels fragments, menú inferior i canvi de fragment.
- `MedicamentsFragment`: mostra la llista, el cercador i els xips, i obre el formulari.
- `TodayFragment`: mostra les preses del dia i el filtre.
- `CaregiverFragment`: mostra els dies del cuidador.
- Les dades i la lògica són als `ViewModels`. Els fragments només mostren i envien accions.

## Accessibilitat

- Els botons i xips fan com a mínim 48 dp d'alçada.
- La mida mínima del text és de 14 sp.
- Les icones i botons tenen `contentDescription`. El botó "Ho he près" inclou el nom del medicament.
- Els títols tenen `accessibilityHeading`.
- El tema fosc millora la lectura amb poca llum.
- Els camps tenen `hint` i el motiu es tria d'una llista per evitar errors d'escriptura.
- Els estats del cuidador es diferencien pel text, el color i, en el cas d'una presa oblidada, una icona.

## Millores fetes a partir dels comentaris del professor

- Eliminada la classe buida `NewMedicationActivity` i el tema `Base.Theme.MediMate` sobrant.
- Afegits els rols de color de Material 3 que faltaven al tema.
- Camps del formulari amb `hint` i `placeholderText` en lloc de text precarregat.
- Mides de text de 11 sp i 12 sp pujades a 14 sp.
- Textos dels `Toast` passats a `strings.xml`.
- Dades gestionades als `ViewModels` amb avís de canvis a l'`Adapter`.
- Validador comú, validació mentre s'escriu, esdeveniments consumits i `by viewModels()`.
- Contrasenya amb lletres i números i validació de correu més completa.

## Lliurament

Es lliura el projecte en ZIP, l'enllaç de GitHub, el vídeo de funcionament i aquest README.