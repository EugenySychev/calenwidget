package com.sychev.calenwidget.ui.main

sealed class MainScreenActions {
    data class CalendarClicked(val calendarId: Long) : MainScreenActions()
    data class UpdateFontSize(val fontSize: Int) : MainScreenActions()
    data class UpdateBackgroundAlpha(val alpha: Float) : MainScreenActions()
    data class UpdateCalendarBackgroundAlpha(val alpha: Float) : MainScreenActions()
    data class UpdateBackgroundColor(val colorArgb: Int) : MainScreenActions()
    data class UpdateTextColor(val colorArgb: Int) : MainScreenActions()
    data class UpdateItemsCount(val count: Int) : MainScreenActions()
}