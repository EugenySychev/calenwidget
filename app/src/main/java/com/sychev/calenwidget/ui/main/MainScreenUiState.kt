package com.sychev.calenwidget.ui.main

import com.sychev.calenwidget.model.CalendarInfo

data class WidgetParams(
    val fontSize: Int,
    val bgColorArgb: Int,
    val bgAlpha: Float,
    val textColorArgb: Int,
    val calendarColorAlpha: Float,
    val itemsCount: Int,
    val isShowAddButton: Boolean,
)

internal data class MainActivityUiState(
    val calendars: List<CalendarInfo> = emptyList(),
    val widgetParams: WidgetParams = WidgetParams(
        fontSize = 13,
        bgAlpha = 0.5f,
        bgColorArgb = 0,
        textColorArgb = 0,
        calendarColorAlpha = 0.5f,
        itemsCount = 10,
        isShowAddButton = true,
    ),
)
