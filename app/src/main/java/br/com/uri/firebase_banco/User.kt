package br.com.uri.firebase_banco

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.firebase.firestore.Exclude // Importe isso

@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var uid: String = "",
    val email: String,


    @get:Exclude
    val pass: String
) {
    constructor() : this(0, "", "", "")
}