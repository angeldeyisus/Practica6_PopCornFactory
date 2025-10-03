package mx.itson.edu.popcornfactory

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorPeliculas(val peliculas_list: List<Pelicula>) : RecyclerView.Adapter<AdaptadorPeliculas.PeliculaViewHolder>() {

    class PeliculaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        var imagenPelicula: ImageView = itemView.findViewById(R.id.iv_pelicula)
        var titulo: TextView = itemView.findViewById(R.id.tv_titulo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeliculaViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.pelicula, parent, false)
        return PeliculaViewHolder(itemView)
    }

    override fun getItemCount(): Int {
        return peliculas_list.size
    }

    override fun onBindViewHolder(holder: PeliculaViewHolder, position: Int) {
        val pelicula: Pelicula = peliculas_list[position]
        holder.imagenPelicula.setImageResource(pelicula.image)
        holder.titulo.setText(pelicula.titulo)
    }


}