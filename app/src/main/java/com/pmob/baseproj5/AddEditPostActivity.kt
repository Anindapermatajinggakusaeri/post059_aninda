package com.pmob.baseproj5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.pmob.baseproj5.databinding.ActivityAddEditPostBinding

class AddEditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditPostBinding
    private var selectedImageUri: Uri? = null
    private var editPosition: Int = -1

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                binding.imgPreview.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val oldCaption = intent.getStringExtra("caption")
        editPosition = intent.getIntExtra("position", -1)

        if (oldCaption != null) {
            binding.edtCaption.setText(oldCaption)
            binding.btnSave.text = "Simpan Perubahan"
        }

        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSave.setOnClickListener {
            val caption = binding.edtCaption.text.toString()
            val resultIntent = Intent().apply {
                putExtra("new_caption", caption)
                putExtra("edit_position", editPosition)
                selectedImageUri?.let { putExtra("image_uri", it.toString()) }
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
