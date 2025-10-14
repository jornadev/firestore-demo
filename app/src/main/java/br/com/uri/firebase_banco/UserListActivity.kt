package br.com.uri.firebase_banco

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class UserListActivity : AppCompatActivity() {

    private lateinit var appDb: AppDatabase
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_list)


        appDb = AppDatabase.getDatabase(this)
        recyclerView = findViewById(R.id.recyclerViewUsers)


        lifecycleScope.launch {
            appDb.userDao().getAllUsers().collectLatest { userList ->

                recyclerView.adapter = UserAdapter(userList)
            }
        }
    }
}