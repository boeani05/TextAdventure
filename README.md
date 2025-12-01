# Dynamic Action Modifiers (Higher-Order Functions in Java)

Dieses Mini-Projekt demonstriert den Einsatz von Higher-Order Functions (HOF) in Java, um Charakteraktionen wie **Attack**, **Defend** und **Investigate** dynamisch zu erweitern, ohne Vererbung oder if-else-Ketten.

---

## 🚀 Projektidee

Ein Charakter besitzt folgende Grundwerte:

- **ATK** – bestimmt den Schaden
- **DEF** – reduziert eingehenden Schaden
- **NOISE** – beeinflusst die Chance beim Untersuchen
- **HP** – Lebenspunkte

Zu jeder Aktion existiert eine **Basisfunktion**.  
Modifier (Buffs) nehmen eine Funktion entgegen und geben eine **neue erweiterte Funktion** zurück.

Beispiel:
- AttackAction → +50% ATK Buff
- DefendAction → 30% weniger eingehender Schaden
- InvestigateAction → Erhöhte Chance durch reduzierten Noise

---

## 🧠 Kernkonzept: Higher-Order Functions

**Higher-Order Functions erlauben in diesem System, bestehende Actions dynamisch zu erweitern, indem Modifier eine vorhandene Funktion entgegennehmen und daraus eine neue, erweiterte Funktion erzeugen. Dadurch bleiben die Basisfunktionen unverändert und es entstehen keine Vererbungshierarchien oder if-else-Ketten.**

---

## 📂 Projektstruktur

src/
├── Character.java // Enthält ATK/DEF/NOISE/HP + Basis-Actions
├── Buffs.java // Modifier: ATK 50%, DEF 30%, STEALTH 45%
├── Main.java // Nutzer-Input + Turn-Simulation
└── interfaces/*.java // Action- und Modifier-Interfaces


---

## 🔧 Beispielablauf (Main)

1. Benutzer gibt Held- und Gegnerwerte ein
2. Charakter wird erstellt
3. Basisaktionen werden geholt
4. Buffs werden als neue Funktionen angewendet
5. Ergebnis wird ausgegeben:
    - normaler vs. gebuffter Angriff
    - normaler vs. gebuffter Block
    - normale vs. gebuffte Investigate-Chance

---

## 📝 Beispielausgabe

=== Ergebnisse ===
Enemy HP nach normalem Angriff: 70
Enemy HP nach gebufftem Angriff: 55
Schaden ohne Def-Buff: 32
Schaden mit Def-Buff: 22
Chance ohne Stealth-Buff: 30%
Chance mit Stealth-Buff: 46%

(Je nach implementierter Buff-Logik leicht unterschiedlich.)

---

## 📌 Lernfokus

- Funktionskomposition statt Vererbung
- Modifier erzeugen **neue** Funktionen statt bestehende zu verändern
- Perfekte Grundlage für RPG-Logik, Effektsysteme, Skill-Modifikationen

---

## ✔️ Done

Dieses Projekt erfüllt Phase 1–2:
- Verständnis
- Mini-Projekt
- Praxiseinsatz von Higher-Order Functions