package com.example.tp_room

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.tp_room.data.AppDatabase
import com.example.tp_room.data.Utilisateur
import com.example.tp_room.data.UtilisateurDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var utilisateurDao: UtilisateurDao
    private lateinit var listeUtilisateursView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        utilisateurDao = AppDatabase.getInstance(applicationContext).utilisateurDao()
        listeUtilisateursView = findViewById(R.id.listeUtilisateurs)

        lifecycleScope.launch {
            utilisateurDao.supprimerTousUtilisateurs()

            val utilisateurs = listOf(
                Utilisateur(nom = "lara Bensalem", email = "lara.bensalem@esi.dz"),
                Utilisateur(nom = "Anis Benali", email = "Anis.benali@esi.dz"),
                Utilisateur(nom = "Leila Hadj", email = "leila.hadj@esi.dz") ,
                Utilisateur(nom = "Amine chaalal", email = "Amine.chaalal@esi.dz")
            )

            utilisateurs.forEach { insererUtilisateur(it) }

            val liste = getAllUtilisateurs()
            afficherUtilisateurs(liste)
        }
    }

    private suspend fun insererUtilisateur(u: Utilisateur) = withContext(Dispatchers.IO) {
        utilisateurDao.insererUtilisateur(u)
    }

    private suspend fun getAllUtilisateurs(): List<Utilisateur> = withContext(Dispatchers.IO) {
        utilisateurDao.getAllUtilisateurs()
    }

    private suspend fun afficherUtilisateurs(users: List<Utilisateur>) = withContext(Dispatchers.Main) {
        if (users.isEmpty()) {
            listeUtilisateursView.text = "Aucun utilisateur trouvé."
        } else {
            val sb = StringBuilder()
            users.forEach {
                sb.append("ID: ${it.id} - Nom: ${it.nom} - Email: ${it.email}\n")
            }
            listeUtilisateursView.text = sb.toString()
        }
    }
}
