package com.hani.postestper5_Hani

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.hani.postestper5_Hani.databinding.ActivityAddPostBinding

class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                selectedImageUri = uri
                binding.imgPreview.setImageURI(uri)
            } else {
                Toast.makeText(this, "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.imgPreview.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnUpload.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val caption = binding.etCaption.text.toString().trim()

            if (nama.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Isi semua field dan pilih gambar!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultIntent = Intent().apply {
                putExtra("nama", nama)
                putExtra("caption", caption)
                putExtra("imageUri", selectedImageUri.toString())
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
