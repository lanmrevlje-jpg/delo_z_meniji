
# Uporabniška navigacija in delo z meniji

Android aplikacija za pregledovanje filmov. Projekt je namenjen predstavitvi različnih načinov navigacije.

## Opis projekta

Delo z meniji je aplikacija, ki uporabniku omogoča pregledovanje filmov, razvrščenih v različne kategorije. Uporabnik lahko izbere film, si ogleda njegove podrobnosti, dodaja nove filme.

Aplikacija je razvita v Javi z uporabo Android Studio in prikazuje uporabo osnovnih gradnikov ter navigacijskih vzorcev v operacijskem sistemu Android.

## Glavne funkcionalnosti

- Prikaz glasbenih filmov po kategorijah.
- Navigacija s pomočjo Navigation Drawer.
- Prehajanje med zavihki z uporabo TabLayout in ViewPager2.
- Prikaz albumov z uporabo RecyclerView.
- Pregled podrobnosti posameznega filma.
- Dodajanje novih filmov.
- Označevanje priljubljenih filmov.
- Iskanje in razvrščanje filmov.

## Uporabljene tehnologije

- **Java** – programski jezik za razvoj aplikacije.
- **Android Studio** – razvojno okolje.
- **XML** – definicija uporabniškega vmesnika.
- **RecyclerView** – prikaz seznamov albumov.
- **ViewPager2** – horizontalno prehajanje med fragmenti.
- **TabLayout** – prikaz in izbira zavihkov.
- **FragmentStateAdapter** – upravljanje fragmentov v ViewPager2.
- **NavigationView in DrawerLayout** – navigacijski predal.

## Struktura projekta

```text
NavigationShowcaseApp/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── .../
│           │       ├── Album.kt
│           │       ├── AlbumDb.kt
│           │       ├── AlbumAdapter.kt
│           │       ├── CollectionFragment.kt
│           │       ├── MainActivity.kt
│           │       ├── DetailActivity.kt
│           │       ├── FormActivity.kt
│           │       └── SettingsActivity.kt
│           │
│           ├── res/
│           │   ├── layout/
│           │   ├── menu/
│           │   ├── values/
│           │   └── ...
│           │
│           └── AndroidManifest.xml
│
└── README.md
```

## Navigacija po aplikaciji

Aplikacija uporablja več načinov navigacije:

- **Navigation Drawer** omogoča dostop do glavnih kategorij in drugih delov aplikacije.
- **TabLayout** omogoča izbiro glasbene kategorije.
- **ViewPager2** omogoča horizontalno prehajanje med fragmenti.
- **RecyclerView** prikazuje seznam albumov.
- **DetailActivity** prikaže podrobnosti izbranega albuma.
- **Intent** se uporablja za prehajanje med aktivnostmi in deljenje podatkov.

## Slike

<img width="205" height="430" alt="Meniji2" src="https://github.com/user-attachments/assets/ebc76849-bcbe-489d-b483-65c137187775" />
<img width="205" height="430" alt="Meniji3" src="https://github.com/user-attachments/assets/ef278ee1-75cb-4a77-af0c-5cdc274e9b2b" />
<img width="205" height="430" alt="Meniji1" src="https://github.com/user-attachments/assets/4807c572-8a9c-44bb-ac8e-87f5c81c63dc" />

