package com.sychev.calenwidget

import android.content.Context
import androidx.core.content.edit
import com.sychev.calenwidget.model.CalendarInfo
import com.sychev.calenwidget.repository.PreferenceRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

private const val PREFS_NAME = "widget_prefs"
private const val KEY_BG_ALPHA = "bg_alpha"
private const val KEY_TEXT_COLOR = "text_color"
private const val KEY_FONT_SIZE = "font_size"
private const val KEY_SELECTED_CALENDARS = "selected_calendars"
private const val KEY_BG_COLOR = "bg_color"
private const val KEY_CALENDAR_COLOR_ALPHA = "calendar_color_alpha"
private const val KEY_ITEMS_COUNT = "items_count"
private const val KEY_SHOW_ADD_BUTTON = "show_add_button"

class PreferenceRepositoryImpl @Inject constructor(
    @ApplicationContext
    private val context: Context,
) : PreferenceRepository {
    override fun getBackgroundAlpha(): Float =
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getFloat(KEY_BG_ALPHA, 0.75f)

    override fun setBackgroundAlpha(alpha: Float) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putFloat(KEY_BG_ALPHA, alpha)
            }
    }

    override fun getFontSize(): Int =
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getInt(KEY_FONT_SIZE, 12)

    override fun setFontSize(size: Int) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putInt(KEY_FONT_SIZE, size)
            }
    }

    override fun getCalendarColorAlpha(): Float =
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getFloat(KEY_CALENDAR_COLOR_ALPHA, 1f)

    override fun setCalendarColorAlpha(alpha: Float) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putFloat(KEY_CALENDAR_COLOR_ALPHA, alpha)
            }
    }

    override fun getTextColor(): Int =
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getInt(KEY_TEXT_COLOR, 0xFFFFFFFF.toInt())

    override fun setTextColor(colorArgb: Int) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit { putInt(KEY_TEXT_COLOR, colorArgb) }
    }

    override fun getBackgroundColor(): Int =
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getInt(KEY_BG_COLOR, 0xFF000000.toInt())

    override fun setBackgroundColor(colorArgb: Int) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putInt(KEY_BG_COLOR, colorArgb)
            }
    }

    override fun getSelectedCalendars(): List<CalendarInfo> {
        val json = context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_SELECTED_CALENDARS, null) ?: return emptyList()
        return Json.decodeFromString(json)
    }

    override fun setSelectedCalendars(calendars: List<CalendarInfo>) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putString(KEY_SELECTED_CALENDARS, Json.encodeToString(calendars))
            }
    }

    override fun getItemsCount(): Int {
        return context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getInt(KEY_ITEMS_COUNT, 10)
    }

    override fun setItemsCount(count: Int) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putInt(KEY_ITEMS_COUNT, count)
            }
    }

    override fun getShowAddButton(): Boolean {
        return context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_SHOW_ADD_BUTTON, true)
    }

    override fun setShowAddButton(value: Boolean) {
        context
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit {
                putBoolean(KEY_SHOW_ADD_BUTTON, value)
            }
    }
}