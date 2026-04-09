#  Dynamic Interface 

##  Présentation

Ce projet Android a été réalisé avec **Java + Android Studio** dans le cadre du laboratoire sur les fragments et la navigation.

L’application contient une interface principale avec deux onglets :

- 🔹 **Temperature (EssHeatLabFragment)**  
- 🔹 **Distance (EssRouteLabFragment)**  

Le projet a été entièrement personnalisé avec la signature **ESS**.

---



##  Fonctionnement

L’application contient deux onglets :

- 🔹 Temperature : conversion des degrés  
- 🔹 Distance : conversion des distances  

 Navigation :
- Swipe entre les onglets  
- Ou clic sur les tabs  

---

##  Structure du projet

- MainActivity  
- EssTabBridgeAdapter  
- EssHeatLabFragment  
- EssRouteLabFragment  

###  Rôle des composants :

- MainActivity → gère les onglets  
- ViewPager2 → affiche les fragments  
- Adapter → relie fragments + ViewPager  
- Fragments → affichent le contenu  

---

##  Conversion Temperature

- Celsius → Fahrenheit  
- Fahrenheit → Celsius  

Formules :

- (1.8 × valeur) + 32  
- (valeur − 32) / 1.8  

---

##  Conversion Distance

- Km → Miles  
- Miles → Km  

Formules :

- valeur × 0.6214  
- valeur / 0.6214  

---

##  Gestion des erreurs

- Vérification avec `TextUtils.isEmpty()`  
- Affichage d’un message avec `Toast`  

---

##  Résultats de l’application

###  Interface principale
<img width="184" height="393" alt="image" src="https://github.com/user-attachments/assets/5c6c7bb1-6d51-49f4-af8e-a770020b03bd" />


---

### 🔥 Onglet Temperature
<img width="194" height="404" alt="image" src="https://github.com/user-attachments/assets/65e5f26e-03c6-49ef-9727-6f91c86675ba" />

<img width="188" height="398" alt="image" src="https://github.com/user-attachments/assets/17958fd8-84d2-47c1-9ab3-4f35eaa614db" />

---

### 📏 Onglet Distance
<img width="175" height="386" alt="image" src="https://github.com/user-attachments/assets/0d29be9d-181b-4b01-ae2a-7bfad9c07bde" />

<img width="197" height="403" alt="image" src="https://github.com/user-attachments/assets/e4391c18-667d-4ff4-b836-6367e051bc22" />


---

