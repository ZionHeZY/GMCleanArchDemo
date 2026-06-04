package com.hezy.gm.presentation.xml

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.hezy.gm.R
import com.hezy.gm.databinding.ActivityXmlMainBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class XmlMainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityXmlMainBinding
    private val viewModel: XmlPostsViewModel by viewModels()
    private lateinit var postsAdapter: PostsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityXmlMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupSwipeRefresh()
        setupFab()
        observeUiState()

        viewModel.loadPosts()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = getString(R.string.app_name)
            subtitle = "XML Layout + Material3 + Retrofit"
        }
    }

    private fun setupRecyclerView() {
        postsAdapter = PostsAdapter()
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@XmlMainActivity)
            adapter = postsAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefreshLayout.apply {
            setColorSchemeColors(
                ContextCompat.getColor(this@XmlMainActivity, com.hezy.gm.R.color.md_theme_primary)
            )
            setOnRefreshListener {
                viewModel.loadPosts()
            }
        }
    }

    private fun setupFab() {
        binding.fabRefresh.setOnClickListener {
            viewModel.loadPosts()
        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    renderState(state)
                }
            }
        }
    }

    private fun renderState(state: XmlPostsUiState) {
        when (state) {
            is XmlPostsUiState.Loading -> {
                binding.swipeRefreshLayout.isRefreshing = true
                binding.emptyView.visibility = View.GONE
            }
            is XmlPostsUiState.Success -> {
                binding.swipeRefreshLayout.isRefreshing = false
                postsAdapter.submitList(state.posts)
                binding.emptyView.visibility = if (state.posts.isEmpty()) View.VISIBLE else View.GONE
            }
            is XmlPostsUiState.Error -> {
                binding.swipeRefreshLayout.isRefreshing = false
                Toast.makeText(this, state.message, Toast.LENGTH_LONG).show()
            }
        }
    }
}
