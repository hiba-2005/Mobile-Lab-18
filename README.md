# LAB 18 — ViewModel & LiveData en Android

## Objectif

Ce LAB permet de comprendre l'utilisation de :

- ViewModel
- LiveData
- Architecture MVVM
- Gestion de rotation d'écran
- Mise à jour automatique de l'interface

---

## Technologies utilisées

- Android Studio
- Java
- ViewModel
- LiveData
- Jetpack Lifecycle
- API 24+

---

## Fonctionnalités

- Incrémenter le compteur
- Décrémenter le compteur
- Réinitialiser le compteur
- Conservation des données après rotation
- Mise à jour automatique de l'UI avec LiveData

---

## Dépendances Gradle

```kotlin
val lifecycle_version = "2.10.0"

implementation("androidx.lifecycle:lifecycle-viewmodel:$lifecycle_version")
implementation("androidx.lifecycle:lifecycle-livedata:$lifecycle_version")
```

---

## Structure du projet

- `MainActivity.java` → Interface utilisateur
- `CounterViewModel.java` → Logique métier
- `activity_main.xml` → Design moderne de l'application

---

## Concepts importants

### ViewModel
Permet de conserver les données même après rotation de l'écran.

### LiveData
Met automatiquement à jour l'interface lorsqu'une donnée change.

### MutableLiveData
Version modifiable du LiveData utilisée dans le ViewModel.

---

## Résultat

L'application conserve la valeur du compteur même après :

- Rotation de l'écran
- Changement de thème
- Recréation de l'Activity

---

## Conclusion

Ce LAB montre l'importance de ViewModel et LiveData dans le développement Android moderne avec l'architecture MVVM recommandée par Google.

https://github.com/user-attachments/assets/f3663277-0bf8-4066-b9f3-708c1c9b2f29

