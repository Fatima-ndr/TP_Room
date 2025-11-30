package com.example.tp_room.data

import androidx.room.*

@Dao
interface UtilisateurDao {

    @Query("SELECT * FROM utilisateurs")
    suspend fun getAllUtilisateurs(): List<Utilisateur>

    @Insert
    suspend fun insererUtilisateur(utilisateur: Utilisateur)

    @Delete
    suspend fun supprimerUtilisateur(utilisateur: Utilisateur)

    @Update
    suspend fun updateUtilisateur(utilisateur: Utilisateur)

    @Query("SELECT * FROM utilisateurs WHERE id = :userId")
    suspend fun getUtilisateurById(userId: Long): Utilisateur?

    // Nouvelle méthode pour supprimer tous les utilisateurs en un appel
    @Query("DELETE FROM utilisateurs")
    suspend fun supprimerTousUtilisateurs()
}
