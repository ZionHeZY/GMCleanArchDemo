package com.hezy.gm.presentation.xml

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hezy.gm.model.entity.Post
import com.hezy.gm.model.usecase.post.GetPostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class XmlPostsViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<XmlPostsUiState>(XmlPostsUiState.Loading)
    val uiState: StateFlow<XmlPostsUiState> = _uiState.asStateFlow()

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = XmlPostsUiState.Loading
            val result = getPostsUseCase()
            result.fold(
                onSuccess = { posts ->
                    _uiState.value = XmlPostsUiState.Success(posts)
                },
                onFailure = { error ->
                    _uiState.value = XmlPostsUiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}

sealed class XmlPostsUiState {
    data object Loading : XmlPostsUiState()
    data class Success(val posts: List<Post>) : XmlPostsUiState()
    data class Error(val message: String) : XmlPostsUiState()
}
