package com.example.stressrelesee

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

// Sealed class untuk merepresentasikan state UI
sealed class JurnalUiState {
    object Loading : JurnalUiState()
    data class Success(val data: List<Jurnal>) : JurnalUiState()
    data class Error(val message: String) : JurnalUiState()
}

class RiwayatJurnalViewModel : ViewModel() {
    private val database = FirebaseDatabase.getInstance().getReference("jurnals")

    private val _jurnalState = MutableLiveData<JurnalUiState>()
    val jurnalState: LiveData<JurnalUiState> = _jurnalState

    fun fetchJurnals() {
        _jurnalState.value = JurnalUiState.Loading
        database.orderByChild("timestamp").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Jurnal>()
                if (snapshot.exists()) {
                    for (jurnalSnap in snapshot.children) {
                        jurnalSnap.getValue(Jurnal::class.java)?.let { list.add(it) }
                    }
                    _jurnalState.value = JurnalUiState.Success(list.reversed())
                } else {
                    _jurnalState.value = JurnalUiState.Success(emptyList())
                }
            }

            override fun onCancelled(error: DatabaseError) {
                _jurnalState.value = JurnalUiState.Error(error.message)
            }
        })
    }
}