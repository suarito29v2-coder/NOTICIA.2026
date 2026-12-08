package ec.edu.uteq.noticias

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import ec.edu.uteq.noticias.data.model.Revista

class RevistasAdapter(private val items: List<Revista>) : BaseAdapter() {
    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = getItem(position).id
    override fun hasStableIds() = true

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_revista, parent, false).apply { tag = ViewHolder(this) }
        val holder = row.tag as ViewHolder
        val item = getItem(position)
        holder.title.text = item.titulo
        holder.date.text = row.context.getString(R.string.issue_date, item.anio.toString(), item.mes)
        holder.cover.loadCover(item.imagen_url)
        holder.link.setOnClickListener { it.openPublication(item.enlace, browser = true) }

        return row
    }

    private class ViewHolder(row: View) {
        val title = row.findViewById<TextView>(R.id.publication_title)
        val date = row.findViewById<TextView>(R.id.publication_date)
        val cover = row.findViewById<ImageView>(R.id.publication_cover)
        val link = row.findViewById<TextView>(R.id.publication_link)
    }
}
