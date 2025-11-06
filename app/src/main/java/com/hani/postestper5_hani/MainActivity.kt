package com.hani.postestper5_Hani

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.hani.postestper5_Hani.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), EditPostDialogListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: FeedAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Feed>()

    // === Launcher untuk AddPostActivity ===
    private val addPostLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val nama = result.data!!.getStringExtra("nama") ?: ""
                val caption = result.data!!.getStringExtra("caption") ?: ""
                val imageUriString = result.data!!.getStringExtra("imageUri")
                val imageUri = imageUriString?.let { Uri.parse(it) }

                val newFeed = Feed(
                    profileImageResId = R.drawable.nailong1,
                    username = nama,
                    caption = caption,
                    imageUri = imageUri
                )

                postList.add(0, newFeed)
                postAdapter.notifyItemInserted(0)
                binding.postRecyclerView.scrollToPosition(0)
                Toast.makeText(this, "Feed baru ditambahkan!", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // === Data story (dummy tetap) ===
        val storyList = listOf(
            Story(R.drawable.nailong1, "hani_nawra"),
            Story(R.drawable.nailong2, "Leondra_3"),
            Story(R.drawable.nailong3, "Jennie_BP"),
            Story(R.drawable.nailong1, "Rosieposie"),
            Story(R.drawable.nailong2, "sooy4s"),
            Story(R.drawable.nailong3, "Redperpet"),
            Story(R.drawable.nailong1, "Bit_33")
        )

        storyAdapter = StoryAdapter(storyList)
        binding.storyRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.storyRecyclerView.adapter = storyAdapter

        // === Data feed awal (dummy) ===
        postList.addAll(
            listOf(
                Feed(R.drawable.nailong1, "hani_nawra", R.drawable.nailong2, "Hari yang cerah untuk bermalasan!"),
                Feed(R.drawable.nailong2, "Leondra_3", R.drawable.nailong3, "Lagi sakit nich"),
                Feed(R.drawable.nailong3, "Jennie_BP", R.drawable.nailong1, "Dikasih surprise guyss"),
                Feed(R.drawable.nailong1, "Rosieposie", R.drawable.nailong2, "ngapain ya inii")
            )
        )

        postAdapter = FeedAdapter(postList, supportFragmentManager)
        binding.postRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.postRecyclerView.adapter = postAdapter

        // Tombol tambah post
        binding.btnAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }
    }

    // === Callback dari EditPostDialog ===
    override fun onPostEdited(position: Int, updatedUsername: String, updatedCaption: String, updatedImageResId: Int?) {
        postAdapter.updatePost(position, updatedUsername, updatedCaption, updatedImageResId)
        Toast.makeText(this, "Post berhasil diperbarui!", Toast.LENGTH_SHORT).show()
    }
}
