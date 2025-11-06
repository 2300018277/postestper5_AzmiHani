package com.hani.postestper5_Hani

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.hani.postestper5_Hani.databinding.DialogEditFeedBinding

// Interface untuk komunikasi dengan Activity/Fragment yang memanggil dialog
interface EditPostDialogListener {
    fun onPostEdited(position: Int, updatedUsername: String, updatedCaption: String, updatedImageResId: Int?)
}

class EditPostDialogFragment : DialogFragment() {

    private var _binding: DialogEditFeedBinding? = null
    private val binding get() = _binding!!

    private var originalPosition: Int = -1
    private var originalProfileImageResId: Int = 0 // Untuk mempertahankan foto profil
    private var originalUsername: String = ""
    private var originalCaption: String = ""
    private var originalImageResId: Int = 0 // Untuk mempertahankan foto postingan

    private var selectedImageResId: Int? = null // Untuk gambar baru jika dipilih

    // Factory method untuk membuat instance dialog dengan data awal
    companion object {
        const val TAG = "EditPostDialogFragment"

        fun newInstance(
            position: Int,
            profileImageResId: Int,
            username: String,
            imageResId: Int,
            caption: String
        ): EditPostDialogFragment {
            val fragment = EditPostDialogFragment()
            val args = Bundle().apply {
                putInt("position", position)
                putInt("profileImageResId", profileImageResId)
                putString("username", username)
                putInt("imageResId", imageResId)
                putString("caption", caption)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent) // Untuk menghilangkan background dialog default
        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogEditFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            originalPosition = it.getInt("position")
            originalProfileImageResId = it.getInt("profileImageResId")
            originalUsername = it.getString("username", "")
            originalImageResId = it.getInt("imageResId")
            originalCaption = it.getString("caption", "")

            // Set data awal ke EditText
            binding.editUsername.setText(originalUsername)
            binding.editCaption.setText(originalCaption)

            // Tampilkan gambar postingan saat ini
            binding.previewImage.setImageResource(originalImageResId)
            binding.previewImage.visibility = View.VISIBLE
            selectedImageResId = originalImageResId // Set default gambar yg sudah ada
        }

        binding.btnTambahGambar.setOnClickListener {
            // TODO: Implementasi logika untuk memilih gambar dari galeri/kamera
            // Untuk sementara, kita bisa menggunakan gambar dummy atau meminta user mengetik drawable ID
            Toast.makeText(requireContext(), "Fungsi tambah gambar belum diimplementasi", Toast.LENGTH_SHORT).show()
            // Contoh dummy:
            selectedImageResId = R.drawable.nailong1 // Ganti dengan gambar lain yang ada di drawable Anda
            binding.previewImage.setImageResource(selectedImageResId!!)
            binding.previewImage.visibility = View.VISIBLE
        }

        binding.btnSimpan.setOnClickListener {
            val updatedUsername = binding.editUsername.text.toString()
            val updatedCaption = binding.editCaption.text.toString()

            if (updatedUsername.isBlank() || updatedCaption.isBlank()) {
                Toast.makeText(requireContext(), "Username dan Caption tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Panggil listener untuk mengirim data kembali
            (activity as? EditPostDialogListener)?.onPostEdited(
                originalPosition,
                updatedUsername,
                updatedCaption,
                selectedImageResId
            )
            dismiss() // Tutup dialog
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}