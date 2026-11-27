package com.sychev.calenwidget.repository

import android.content.Context
import androidx.core.content.edit
import com.sychev.calenwidget.model.CalendarInfo
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

interface PreferenceRepository {
    fun getBackgroundAlpha(): Float
    fun setBackgroundAlpha(alpha: Float)

    fun getFontSize(): Int
    fun setFontSize(size: Int)
    fun getCalendarColorAlpha(): Float
    fun setCalendarColorAlpha(alpha: Float)

    fun getTextColor(): Int
    fun setTextColor(colorArgb: Int)

    fun getBackgroundColor(): Int
    fun setBackgroundColor(colorArgb: Int)

    fun getSelectedCalendars(): List<CalendarInfo>
    fun setSelectedCalendars(calendars: List<CalendarInfo>)
    fun getItemsCount(): Int
    fun setItemsCount(count: Int)
    fun getShowAddButton(): Boolean
    fun setShowAddButton(value: Boolean)
}
