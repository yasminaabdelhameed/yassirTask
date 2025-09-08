package com.example.yasminstask.domain.model

import android.os.Parcelable
import com.example.yasminstask.presentation.home.CharacterScreenViewState
import kotlinx.parcelize.Parcelize

@Parcelize
data class Character(val id:Int,val name: String,val image:String,val Species:String,val status:String): Parcelable
