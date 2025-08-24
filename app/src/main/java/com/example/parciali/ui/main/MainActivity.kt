package com.example.parciali.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.parciali.databinding.ActivityMainBinding
import com.example.parciali.ui.MainViewModel
import com.example.parciali.ui.UserAdapter
import com.example.parciali.ui.detail.DetailActivity

class MainActivity : AppCompatActivity() {


    private lateinit var viewModel: MainViewModel
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        // Oculta la ActionBar/AppBar
        supportActionBar?.hide()

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        setupRecyclerView()
        setupSearchView()
        observeViewModel()

        viewModel.fetchUsers()
    }



    private fun setupRecyclerView() {
        adapter = UserAdapter { user ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("USER_ID", user.id)
            }
            startActivity(intent)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                val filteredUsers = viewModel.filterUsers(newText.orEmpty())
                adapter.updateUsers(filteredUsers)
                return true
            }
        })
    }


    private fun observeViewModel() {
        viewModel.users.observe(this) { users ->
            adapter.updateUsers(users)
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(this) { error ->
            if (error.isNotEmpty()) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }
    }
}

