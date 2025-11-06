package com.hani.postestper5_Hani

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import android.widget.Toast
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.RecyclerView
import com.hani.postestper5_Hani.databinding.ItemFeedBinding

/**
 * Adapter untuk menampilkan daftar Feed (posting).
 * Mendukung gambar dari drawable dan dari galeri (URI).
 * Juga memiliki menu edit & delete.
 */
class FeedAdapter(
    private val postList: MutableList<Feed>,
    private val fragmentManager: FragmentManager
) : RecyclerView.Adapter<FeedAdapter.PostViewHolder>() {

    inner class PostViewHolder(val binding: ItemFeedBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemFeedBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        with(holder.binding) {
            // Foto profil (drawable)
            profileImage.setImageResource(post.profileImageResId)
            username.text = post.username
            caption.text = post.caption

            // Gambar posting: bisa dari URI atau drawable
            when {
                post.imageUri != null -> postImage.setImageURI(post.imageUri)
                post.imageResId != null -> postImage.setImageResource(post.imageResId)
            }

            // Tombol titik tiga (popup menu)
            btnMenu.setOnClickListener { view ->
                showPopupMenu(view, position)
            }
        }
    }

    override fun getItemCount() = postList.size

    // === Menampilkan Popup Menu (Edit & Delete) ===
    private fun showPopupMenu(view: View, position: Int) {
        val context = view.context
        val popup = PopupMenu(context, view)
        popup.menu.add(Menu.NONE, 1, 1, "Edit Feed")
        popup.menu.add(Menu.NONE, 2, 2, "Delete Feed")

        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                1 -> { // Edit Feed
                    val currentPost = postList[position]
                    val dialog = EditPostDialogFragment.newInstance(
                        position,
                        currentPost.profileImageResId,
                        currentPost.username,
                        currentPost.imageResId ?: 0,
                        currentPost.caption
                    )
                    dialog.show(fragmentManager, EditPostDialogFragment.TAG)
                    true
                }
                2 -> { // Delete Feed
                    deletePost(position, context)
                    true
                }
                else -> false
            }
        }

        popup.show()
    }

    // === Fungsi menghapus post ===
    private fun deletePost(position: Int, context: Context) {
        if (position in postList.indices) {
            val deletedUser = postList[position].username
            postList.removeAt(position)
            notifyItemRemoved(position)
            Toast.makeText(context, "Post dari @$deletedUser dihapus!", Toast.LENGTH_SHORT).show()
        }
    }

    // === Fungsi update post saat diedit ===
    fun updatePost(position: Int, updatedUsername: String, updatedCaption: String, updatedImageResId: Int?) {
        if (position in postList.indices) {
            val originalPost = postList[position]
            postList[position] = originalPost.copy(
                username = updatedUsername,
                caption = updatedCaption,
                imageResId = updatedImageResId ?: originalPost.imageResId
            )
            notifyItemChanged(position)
        }
    }
}
