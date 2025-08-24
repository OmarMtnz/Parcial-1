package com.example.parciali.ui.detail

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.parciali.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var viewModel: DetailViewModel
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar el botón de regreso
        binding.btnBack.setOnClickListener {
            finish() // Cierra esta actividad y regresa a la anterior
        }

        val userId = intent.getIntExtra("USER_ID", -1)
        if (userId == -1) {
            finish()
            return
        }

        viewModel = ViewModelProvider(this)[DetailViewModel::class.java]
        observeViewModel()

        viewModel.fetchUserById(userId)
    }

    // Manejar el clic en el botón de retroceso de la ActionBar
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    // Manejar el botón de retroceso del sistema
    @SuppressLint("GestureBackNavigation")
    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }

    private fun observeViewModel() {
        viewModel.user.observe(this) { user ->
            binding.tvName.text  = user.name
            binding.tvEmail.text = user.email
            binding.tvPhone.text = user.phone
            binding.tvAddress.text = "${user.address.street}, ${user.address.suite}, ${user.address.city}, ${user.address.zipcode}"
            binding.tvCompany.text = user.company.name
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