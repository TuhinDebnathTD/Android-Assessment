package com.example.myapplication.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.User
import com.example.myapplication.data.remote.RetrofitClient
import com.example.myapplication.data.remote.UserRepository
import com.example.myapplication.utils.Resource
import kotlinx.coroutines.launch

class UserProfileViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _user = MutableLiveData<User>()
    val user: LiveData<User> = _user

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadProfile() {
        viewModelScope.launch {
            try {
                val response = repository.fetchUserProfile()

                if (response.isSuccessful && response.body() != null) {
                    _user.postValue(response.body()!!.user)
                } else {
                    _error.postValue("API error ${response.code()}")
                }

            } catch (e: Exception) {
                _error.postValue(e.localizedMessage ?: "Something went wrong")
            }
        }
    }
}

