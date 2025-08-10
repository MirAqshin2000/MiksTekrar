package com.example.tekrarmovzular.login

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

@HiltViewModel

class LoginViewModel  @Inject constructor(
    private val firebaseAuth: FirebaseAuth
): ViewModel() {

    val isSucces = MutableLiveData<Boolean>()

    val isError = MutableLiveData<String?>()

    val isLoading = MutableLiveData<Boolean>()


   fun loginUser(email: String, password: String) {
       isLoading.value = true

       viewModelScope.launch {

           try {
               val response = firebaseAuth.signInWithEmailAndPassword(email, password).await()


               if (!response.user?.email.isNullOrEmpty()) {
                   isSucces.value = true
               }
               isLoading.value = false
           } catch (e: Exception) {
               isError.value = e.localizedMessage
               isLoading.value = false
           }

       }
   }fun registerUser(email: String, password: String) {

            isLoading.value = true

            viewModelScope.launch {

                try {
                    val response =
                        firebaseAuth.createUserWithEmailAndPassword(email, password).await()

                    if (!response.user?.email.isNullOrEmpty()) {

                        isSucces.value = true
                    }
                    isLoading.value = false
                } catch (e: Exception) {
                    isError.value = e.localizedMessage
                    isLoading.value = false
                }


            }
        }
    }
