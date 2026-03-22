package com.postcard.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey val id: String,
    val participantDisplayName: String,
    val participantAvatarUrl: String?,
    val lastMessagePreview: String?,
    val lastMessageTimestamp: Long?,
    val unreadCount: Int,
    val lastSyncedSequence: Long
)
