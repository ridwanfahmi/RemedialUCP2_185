package com.example.revisiucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audit_log")
data class AuditLog(
    @PrimaryKey(autoGenerate = true)
    val idLog: Long = 0,
    val namaTabel: String,
    val dataLama: String,
    val dataBaru: String,
    val waktu: Long
)