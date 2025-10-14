package br.com.uri.firebase_banco

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val buttonVerLista = findViewById<Button>(R.id.buttonVerLista)

        buttonVerLista.setOnClickListener {

            val intent = Intent(this, UserListActivity::class.java)
            startActivity(intent)
        }
    }
}
