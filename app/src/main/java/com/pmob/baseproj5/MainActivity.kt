package com.pmob.baseproj5

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.pmob.baseproj5.databinding.ActivityMainBinding



class MainActivity : AppCompatActivity(), PostAdapter.OnPostActionListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Post>()

    // Launcher untuk menerima hasil dari Add/Edit Activity
    private val addEditLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                val data = result.data!!
                val newCaption = data.getStringExtra("new_caption")
                val editPosition = data.getIntExtra("edit_position", -1)
                val imageUri = data.getStringExtra("image_uri")

                if (!newCaption.isNullOrEmpty()) {
                    if (editPosition == -1) {
                        // Tambah posting baru
                        val newPost = Post("aninda_", newCaption, R.drawable.undefined, imageUri)
                        postList.add(newPost)
                        postAdapter.notifyItemInserted(postList.size - 1)
                        binding.recyclerView.scrollToPosition(postList.size - 1)
                    } else {
                        // Edit posting lama
                        postList[editPosition].caption = newCaption
                        postList[editPosition].imageUri = imageUri
                        postAdapter.notifyItemChanged(editPosition)
                    }
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ==== Story (horizontal) ====
        storyAdapter = StoryAdapter(
            listOf(
                R.drawable.undefined,
                R.drawable.foto1,
                R.drawable.foto2,
                R.drawable.foto3,
                R.drawable.foto7,
                R.drawable.foto8,
                R.drawable.foto9,
                R.drawable.foto10
            )
        )
        binding.recyclerViewStory.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewStory.adapter = storyAdapter

        // ==== Postingan (vertical) ====
        postAdapter = PostAdapter(postList, this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = postAdapter

        // ==== Data Dummy ====
        postList.add(Post("nweeinda", "Kita kasih wlee dulu", R.drawable.undefined))
        postList.add(Post("permata_j", "Kegedean kacamata nih", R.drawable.foto1))
        postList.add(Post("jingga01", "Tancappp dulu gasiiee", R.drawable.foto4))
        postList.add(Post("meowmeow", "Eummmmm", R.drawable.foto5))
        postList.add(Post("monkeyywle", "Akuu gemes gasii", R.drawable.foto6))
        postAdapter.notifyDataSetChanged()

        // ==== Tombol Tambah Posting ====
        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditPostActivity::class.java)
            addEditLauncher.launch(intent)
        }
    }

    // ==== Fungsi hapus post ====
    override fun onDelete(position: Int) {
        val deleted = postList.removeAt(position)
        postAdapter.notifyItemRemoved(position)
        Snackbar.make(binding.root, "Postingan '${deleted.caption}' dihapus", Snackbar.LENGTH_SHORT).show()
    }

    // ==== Fungsi edit post ====
    override fun onEdit(position: Int) {
        val intent = Intent(this, AddEditPostActivity::class.java).apply {
            putExtra("caption", postList[position].caption)
            putExtra("position", position)
            postList[position].imageUri?.let { putExtra("image_uri", it) }
        }
        addEditLauncher.launch(intent)
    }
}
