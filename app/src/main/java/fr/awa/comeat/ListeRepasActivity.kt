package fr.awa.comeat

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.time.LocalDate
import android.widget.TextView
import fr.awa.comeat.model.Modele
import java.time.format.DateTimeFormatter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListeRepasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_liste_repas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val specialiteRepas = intent.getStringExtra("specialite_repas") ?: ""
        val dateRepas = intent.getStringExtra("date_repas")?.let { LocalDate.parse(it) }
        val idUtilisateur = intent.getIntExtra("idUtilisateur", -1)

        val tvSpecialite: TextView = findViewById(R.id.tvSpecialite)
        val tvDate: TextView = findViewById(R.id.tvDate)

        tvSpecialite.text = "Spécialité : $specialiteRepas"

        if (dateRepas != null) {
            val formateur = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            tvDate.text = "Date : ${dateRepas.format(formateur)}"
        }

        val rvListeRepas = findViewById<RecyclerView>(R.id.rvListeRepas)
        rvListeRepas.layoutManager = LinearLayoutManager(this)

        val listeRepas = if (dateRepas != null) {
            Modele.getRepasByDateSpecialite(specialiteRepas, dateRepas, idUtilisateur)
        } else {
            emptyList()
        }

        val adapterRepas = RepasProposesAdapter(listeRepas) { repas ->
            val intent = Intent(this, VisuRepasActivity::class.java)
            intent.putExtra("idRepas", repas.id)
            intent.putExtra("idUtilisateur", idUtilisateur)
            startActivity(intent)
        }

        rvListeRepas.adapter = adapterRepas
    }
}