package com.unistrong.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable


@Entity
data class Ntrip(
    @PrimaryKey(autoGenerate = true) var pid: Int = 0,

    var host: String = "",

    var port: String = "",

    var username: String = "", var password: String = "", var mountPoint: String = ""
)



