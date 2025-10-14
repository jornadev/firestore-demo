package br.com.uri.firebase_banco

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {


    private lateinit var userRepository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val userDao = AppDatabase.getDatabase(this).userDao()
        userRepository = UserRepository(userDao)

        val editTextEmail = findViewById<EditText>(R.id.editTextEmail)
        val editTextPassword = findViewById<EditText>(R.id.editTextPassword)
        val buttonCadastrar = findViewById<Button>(R.id.buttonCadastrar)

        buttonCadastrar.setOnClickListener {
            val email = editTextEmail.text.toString().trim()
            val password = editTextPassword.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                val user = User(email = email, pass = password)
                cadastrarUsuario(user)
            } else {
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun cadastrarUsuario(user: User) {
        lifecycleScope.launch {
            // Chama o método do repositório
            val result = userRepository.registerUser(user)

            result.onSuccess {
                // Se tudo deu certo (Firebase + Room)
                Log.d("MAIN_ACTIVITY", "Cadastro realizado com sucesso!")
                irParaTelaDeSucesso()
            }.onFailure { exception ->
                // Se algo deu errado
                Log.e("MAIN_ACTIVITY", "Erro no cadastro: ${exception.message}")
                Toast.makeText(this@MainActivity, "Erro no cadastro: ${exception.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun irParaTelaDeSucesso() {
        val intent = Intent(this, SuccessActivity::class.java)
        startActivity(intent)
        finish()
    }
}