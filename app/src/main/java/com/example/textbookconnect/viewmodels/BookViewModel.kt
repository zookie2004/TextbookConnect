package com.example.textbookconnect.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.textbookconnect.models.Textbook

class BookViewModel : ViewModel() {

    val books = MutableLiveData<List<Textbook>>()

}
