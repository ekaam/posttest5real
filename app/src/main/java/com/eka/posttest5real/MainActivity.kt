package com.eka.posttest5real

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton


class MainActivity : AppCompatActivity() {
    private lateinit var recyclerStory: RecyclerView
    private lateinit var recyclerPost: RecyclerView
    private lateinit var btnAddPost: FloatingActionButton

    private val storyList = mutableListOf<Story>()
    private val postList = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerStory = findViewById(R.id.recyclerStory)
        recyclerPost = findViewById(R.id.recyclerPost)
        btnAddPost = findViewById(R.id.btnAddPost)

        recyclerStory.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerPost.layoutManager = LinearLayoutManager(this)

        loadDummyData()

        recyclerStory.adapter = StoryAdapter(storyList)
        recyclerPost.adapter = PostAdapter(postList)

        btnAddPost.setOnClickListener {
            startActivity(Intent(this, AddPostActivity::class.java))
        }
    }

    private fun loadDummyData() {
        storyList.add(Story("intan_dwi", R.drawable.sample1))
        storyList.add(Story("minda_04", R.drawable.sample2))
        storyList.add(Story("rubi_community", R.drawable.sample3))

        postList.add(Post("intan_dwi", "Liburan ke pantai 🏖️", R.drawable.sample1))
        postList.add(Post("minda_04", "Hari yang menyenangkan ☀️", R.drawable.sample2))
        postList.add(Post("rubi_community", "Edukasi anak SD 💚", R.drawable.sample3))
    }
}
