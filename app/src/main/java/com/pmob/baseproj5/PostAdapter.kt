package com.pmob.baseproj5

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val postList: MutableList<Post>,
    private val listener: OnPostActionListener
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    interface OnPostActionListener {
        fun onDelete(position: Int)
        fun onEdit(position: Int)
    }

    inner class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProfile: ImageView = view.findViewById(R.id.imgProfile)
        val imgPost: ImageView = view.findViewById(R.id.imgPost)
        val txtUsername: TextView = view.findViewById(R.id.txtUsername)
        val txtCaption: TextView = view.findViewById(R.id.txtCaption)
        val btnMenu: ImageView = view.findViewById(R.id.btnMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        // Set username & caption
        holder.txtUsername.text = post.username
        holder.txtCaption.text = post.caption

        // Tampilkan gambar
        if (post.imageUri != null) {
            holder.imgPost.setImageURI(Uri.parse(post.imageUri))
        } else if (post.imageResId != null) {
            holder.imgPost.setImageResource(post.imageResId)
        } else {
            holder.imgPost.setImageResource(R.drawable.undefined)
        }

        // Menu popup (Edit / Delete)
        holder.btnMenu.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.menu_post_options, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_edit -> {
                        listener.onEdit(position)
                        true
                    }
                    R.id.action_delete -> {
                        listener.onDelete(position)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = postList.size
}
