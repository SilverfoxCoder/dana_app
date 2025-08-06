import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.danaapp.R

class LinkAdapter(private val linkList: List<Link>) :
    RecyclerView.Adapter<LinkAdapter.LinkViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LinkViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_link, parent, false)
        return LinkViewHolder(view)
    }

    override fun onBindViewHolder(holder: LinkViewHolder, position: Int) {
        val link = linkList[position]
        holder.title.text = link.title
        holder.description.text = link.description

        // Al hacer clic en el item, abrir el enlace en el navegador
        holder.cardView.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link.url))
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return linkList.size
    }

    class LinkViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.textViewLinkTitle)
        val description: TextView = itemView.findViewById(R.id.textViewLinkDescription)
        val cardView: CardView = itemView.findViewById(R.id.cardViewLink)
    }
}
