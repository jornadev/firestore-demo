package br.com.uri.firebase_banco

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepository(private val userDao: UserDao) {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()


    suspend fun registerUser(user: User): Result<Unit> {
        return try {

            val authResult = auth.createUserWithEmailAndPassword(user.email, user.pass).await()
            val firebaseUser = authResult.user

            if (firebaseUser != null) {

                val userWithUid = user.copy(uid = firebaseUser.uid)

                firestore.collection("users").document(firebaseUser.uid).set(userWithUid).await()
                Log.d("FIREBASE_TEST", "Usuário salvo no Firestore com sucesso.")


                userDao.insert(userWithUid)
                Log.d("DB_TEST", "Usuário salvo no Room com sucesso.")

                Result.success(Unit)
            } else {
                Result.failure(Exception("Falha ao obter usuário do Firebase."))
            }
        } catch (e: Exception) {

            Log.e("REGISTRATION_ERROR", "Erro ao registrar usuário", e)
            Result.failure(e)
        }
    }
}