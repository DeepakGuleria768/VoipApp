package com.example.helloonline.Connect

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.helloonline.VideoCallingApp

class ConnectViewModel(private val app : Application) : AndroidViewModel(app){

    var state by mutableStateOf(ConnectState())
        private set

    fun onAction(action: ConnectActions){
        when(action){
            ConnectActions.OnConnectClick -> {
                connectToRoom()
            }
            is ConnectActions.onNameChanged -> {
                state = state.copy(name = action.name)
            }
        }
    }


    fun connectToRoom(){
          state = state.copy(errorMessage = null)
        if(state.name.isBlank()){
            state = state.copy(
                errorMessage = "The user name can't be blank"
            )
            return
        }

        (app as VideoCallingApp).initVideoClient(state.name)
        state = state.copy(isConnected = true)
    }
}