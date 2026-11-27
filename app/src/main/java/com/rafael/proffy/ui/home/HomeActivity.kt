package com.rafael.proffy.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityHomeBinding
import com.rafael.proffy.ui.login.LoginActivity
import com.rafael.proffy.ui.teacherList.TeacherListActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        supportActionBar?.hide()

        // O roxo vai até o topo; só o conteúdo do cabeçalho desce abaixo da barra de status
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.headerContainer.updatePadding(top = systemBars.top)
            v.updatePadding(
                left = systemBars.left,
                right = systemBars.right,
                bottom = systemBars.bottom
            )
            insets
        }

        binding.cardStudy.setOnClickListener {
            val intent = Intent(this, TeacherListActivity::class.java)
            startActivity(intent) // sem finish(): o botão voltar retorna à Home
        }

        binding.cardGiveClasses.setOnClickListener {
            Toast.makeText(this, getString(R.string.home_soon), Toast.LENGTH_SHORT).show()
        }

        binding.buttonLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}