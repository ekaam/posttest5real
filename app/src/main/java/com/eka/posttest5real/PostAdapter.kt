package com.eka.posttest5real

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

private val Post.caption: Any

annotation class Post

class PostAdapter(private val list: List<Post>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val username = itemView.findViewById<TextView>(R.id.tvUsername)
        val caption = itemView.findViewById<TextView>(R.id.tvCaption)
        val image = itemView.findViewById<ImageView>(R.id.imgPost)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_ost, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val item = list[position]
        holder.username.text = item.username
        holder.caption.text = item.caption
        holder.image.setImageResource(item.imageRes)
    }

    override fun getItemCount() = list.size
}
