package com.example.helloonline.Connect

sealed interface ConnectActions{
    data class onNameChanged(val name:String):ConnectActions
    data object OnConnectClick: ConnectActions
}