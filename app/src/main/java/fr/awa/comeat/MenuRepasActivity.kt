package fr.awa.comeat

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button

class MenuRepasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_repas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val idUtilisateur = intent.getIntExtra("idUtilisateur", -1) //
        val idRepas = intent.getIntExtra("idRepas", -1)

        val reservations : Button = findViewById<Button>(R.id.reserve)
        reservations.setOnClickListener {
            val intent = Intent(this, RepasActivity::class.java)
            intent.putExtra("idUtilisateur", idUtilisateur)
            intent.putExtra("idRepas", idRepas)
            startActivity(intent)
        }
        val recherche : Button = findViewById<Button>(R.id.search)
        recherche.setOnClickListener {
            val intent = Intent(this, RechercheRepasActivity::class.java)
            intent.putExtra("idUtilisateur", idUtilisateur)
            intent.putExtra("idRepas", idRepas)
            startActivity(intent)
        }
    }
}