package fr.awa.comeat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import fr.awa.comeat.model.Repas

class RepasProposesAdapter( private val lesRepas: List<Repas>,
                            private val onItemClickListener: (Repas) -> Unit ) :
    RecyclerView.Adapter<RepasProposesAdapter.RepasViewHolder>() {

    class RepasViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val tv_id_repas: TextView = view.findViewById(R.id.tv_id_repas)
        val tv_hote: TextView = view.findViewById(R.id.tv_hote)

        fun bind(repas: Repas, onItemClickListener: (Repas) -> Unit) {

            tv_id_repas.text = repas.id.toString()
            tv_hote.text = repas.hote.nom

            //Déclenchement de l'action lorsque l'élément est cliqué

            view.setOnClickListener {
                onItemClickListener(repas)
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepasViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_repas_propose,
            parent,
            false)

        return RepasViewHolder(view)
    }

    override fun getItemCount(): Int {
        return lesRepas.size
    }

    override fun onBindViewHolder(holder: RepasViewHolder, position: Int) {
        val repas = lesRepas.get(position)
        holder.bind(repas, onItemClickListener)
    }
}