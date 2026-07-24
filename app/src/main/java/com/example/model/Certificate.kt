package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "certificates")
data class Certificate(
    @PrimaryKey val id: String,
    val title: String, // Certificate of Excellence, Certificate of Membership, Project Completion
    val recipientName: String,
    val recipientEmail: String,
    val certificateType: String,
    val certificateCode: String,
    val issueDate: String,
    val issuerName: String = "NHMSC Science Club Executive Panel"
)
