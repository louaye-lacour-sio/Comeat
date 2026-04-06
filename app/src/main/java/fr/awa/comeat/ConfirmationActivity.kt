package fr.awa.comeat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import fr.awa.comeat.model.Modele
import java.time.format.DateTimeFormatter

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_confirmation)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.confirmation)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val idRepas = intent.getIntExtra("idRepas", -1)
        val idUtilisateur = intent.getIntExtra("idUtilisateur", -1)
        val repas = Modele.getRepasById(idRepas)
        val formateur = DateTimeFormatter.ofPattern("dd/MM/yyyy")

        if (repas != null) {
            findViewById<TextView>(R.id.tvConfirmMessage).text = "Inscription confirmée !"
            findViewById<TextView>(R.id.tvConfirmDate).text = "Date : ${repas.date.format(formateur)}"
            findViewById<TextView>(R.id.tvConfirmSpecialite).text = "Spécialité : ${repas.specialite.libelle}"
            findViewById<TextView>(R.id.tvConfirmHote).text = "Hôte : ${repas.hote.prenom} ${repas.hote.nom}"
            findViewById<TextView>(R.id.tvConfirmPlaces).text = "Places restantes : ${repas.getNbPlacesLibres()}"
        }

        findViewById<Button>(R.id.btnRetourMenu).setOnClickListener {
            val intent = Intent(this, MenuRepasActivity::class.java)
            intent.putExtra("idUtilisateur", idUtilisateur)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}