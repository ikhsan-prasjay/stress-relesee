package com.example.stressrelesee

// Data class untuk merepresentasikan satu entri jurnal di Firebase
data class Jurnal(
    val id: String? = null,
    val feeling: String? = null,
    val message: String? = null,
    val timestamp: Long? = null
) {
    // Constructor kosong diperlukan oleh Firebase untuk deserialisasi data
    constructor() : this("", "", "", 0)
}