package com.smartwaste.projekpmob1

data class User(
    var userId: String = "",
    var username: String = "",
    var email: String = "",
    var poin: Int = 0,
    var totalLaporan: Int = 0
) {
    // No-argument constructor for Firebase
    constructor() : this("", "", "", 0, 0)
}