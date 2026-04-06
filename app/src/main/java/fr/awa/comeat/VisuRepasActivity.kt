package fr.awa.comeat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import fr.awa.comeat.model.Modele
import java.time.format.DateTimeFormatter

class VisuRepasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_visu_repas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.visu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val idRepas = intent.getIntExtra("idRepas", -1)
        val idUtilisateur = intent.getIntExtra("idUtilisateur", -1)

        val repas = Modele.getRepasById(idRepas)

        if (repas == null) {
            Toast.makeText(this, "Repas introuvable", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val formateur = DateTimeFormatter.ofPattern("dd/MM/yyyy")

        findViewById<TextView>(R.id.tvVisuDate).text = "Date : ${repas.date.format(formateur)}"
        findViewById<TextView>(R.id.tvVisuSpecialite).text = "Spécialité : ${repas.specialite.libelle}"
        findViewById<TextView>(R.id.tvVisuHote).text = "Hôte : ${repas.hote.prenom} ${repas.hote.nom}"
        findViewById<TextView>(R.id.tvVisuPlaces).text = "Places libres : ${repas.getNbPlacesLibres()}"

        val btnInscrire: Button = findViewById(R.id.btnInscrire)

        if (!repas.encoreDeLaPlace()) {
            btnInscrire.isEnabled = false
            btnInscrire.text = "Complet"
        }

        btnInscrire.setOnClickListener {
            val utilisateur = Modele.getUtilisateur(idUtilisateur)
            if (utilisateur != null) {
                Modele.inscrireRepas(repas, utilisateur)
                val intent = Intent(this, ConfirmationActivity::class.java)
                intent.putExtra("idRepas", idRepas)
                intent.putExtra("idUtilisateur", idUtilisateur)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Utilisateur introuvable", Toast.LENGTH_SHORT).show()
            }
        }
    }
}