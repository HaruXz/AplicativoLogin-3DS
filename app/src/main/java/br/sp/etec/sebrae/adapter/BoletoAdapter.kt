package br.sp.etec.sebrae.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.R
import br.sp.etec.sebrae.model.Boleto

class BoletoAdapter(val boletos: List<Boleto>) :
    RecyclerView.Adapter<BoletoAdapter.BoletoAdapterHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BoletoAdapterHolder {
val view = LayoutInflater.from(parent.context).inflate(R.layout.item_boleto, parent, false)
        return BoletoAdapter.BoletoAdapterHolder(view)
    }

    override fun onBindViewHolder(
        holder: BoletoAdapterHolder,
        position: Int
    ) {
     val boleto = boletos[position]
        holder.taxa.text = boleto.descricao
        holder.valor.text = boleto.valor.toString()
        holder.vencimento.text = boleto.vencimento
    }

    override fun getItemCount(): Int {
       return boletos.size
    }

    class BoletoAdapterHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
    val taxa = itemView.findViewById<TextView>(R.id.txtTítulo)
    val valor = itemView.findViewById<TextView>(R.id.txtValor)
    val vencimento = itemView.findViewById<TextView>(R.id.txtVencimento)

}


}