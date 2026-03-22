package com.postcard.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val senderId: String,
    val sequence: Long,
    val type: String,
    val body: String?,
    val mediaMetadata: String?, // JSON string
    val clientMsgId: String?,
    val status: String, // e.g. "sending", "sent", "delivered", "read"
    val createdAt: Long
)
