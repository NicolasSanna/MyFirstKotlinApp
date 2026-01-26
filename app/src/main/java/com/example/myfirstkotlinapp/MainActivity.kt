package com.example.myfirstkotlinapp
// Déclaration du package : organisation du code (comme un namespace en C#)

import android.os.Bundle
// Import de Bundle : permet de sauvegarder/restaurer l'état de l'activité
import android.widget.Button
// Import de la classe Button pour manipuler les boutons
import android.widget.TextView
// Import de la classe TextView pour manipuler les zones de texte
import androidx.activity.enableEdgeToEdge
// Import de la fonction pour activer l'affichage bord à bord (sous les barres système)
import androidx.appcompat.app.AppCompatActivity
// Import de la classe de base pour les activités avec support de compatibilité
import androidx.core.view.ViewCompat
// Import d'utilitaires de compatibilité pour les vues
import androidx.core.view.WindowInsetsCompat
// Import pour gérer les marges des barres système (status bar, navigation bar)

class MainActivity : AppCompatActivity() {
    // Déclaration de la classe MainActivity qui hérite de AppCompatActivity
    // C'est l'écran principal de l'application

    override fun onCreate(savedInstanceState: Bundle?) {
        // Méthode appelée lors de la création de l'activité (point d'entrée)
        // savedInstanceState contient l'état sauvegardé (null au premier démarrage)

        super.onCreate(savedInstanceState)
        // Appelle la méthode onCreate de la classe parente (obligatoire)

        enableEdgeToEdge()
        // Active l'affichage sous les barres système (barre de statut en haut, navigation en bas)

        setContentView(R.layout.activity_main)
        // Charge le fichier XML activity_main.xml et l'affiche à l'écran
        // R.layout fait référence au dossier res/layout/
        // À partir d'ici, les vues définies dans le XML existent en mémoire

        val textView = findViewById<TextView>(R.id.mon_textview)
        // Récupère la référence du TextView depuis le layout XML grâce à son ID
        // val = variable immuable (comme const en C#)
        // findViewById<Type> recherche une vue par son ID et la convertit dans le bon type

        val bouton = findViewById<Button>(R.id.mon_bouton)
        // Récupère la référence du Button depuis le layout XML

        // Action au clic sur le bouton
        bouton.setOnClickListener {
            // Définit ce qui se passe quand on clique sur le bouton
            // setOnClickListener accepte une lambda (fonction anonyme)
            // Le code entre { } s'exécute à chaque clic

            textView.text = "Tu as cliqué sur le bouton !"
            // Change le texte du TextView
            // En Kotlin, on peut accéder/modifier les propriétés directement (pas de .setText() comme en Java)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            // Configure la gestion des marges pour les barres système
            // findViewById(R.id.main) récupère le ConstraintLayout principal
            // La lambda { v, insets -> ... } reçoit la vue (v) et les informations sur les barres (insets)

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Récupère les dimensions des barres système (hauteur status bar, hauteur navigation bar, etc.)

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            // Applique un padding à la vue principale pour éviter que le contenu soit caché par les barres
            // systemBars.left/top/right/bottom contiennent les marges nécessaires en pixels

            insets
            // Retourne insets (obligatoire pour que le listener fonctionne correctement)
        }
    }
}