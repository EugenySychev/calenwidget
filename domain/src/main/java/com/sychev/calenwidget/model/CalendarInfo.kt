package com.sychev.calenwidget.model

import kotlinx.serialization.Serializable

@Serializable
data class CalendarInfo(
    val id: Long,
    val displayName: String,
    val accountName: String,
    val color: Int,
    val isSelected: Boolean = true,
)
