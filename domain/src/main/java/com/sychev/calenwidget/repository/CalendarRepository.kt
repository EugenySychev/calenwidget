package com.sychev.calenwidget.repository

import com.sychev.calenwidget.model.CalendarEvent
import com.sychev.calenwidget.model.CalendarInfo

interface CalendarRepository {
    companion object {
        const val MAX_EVENTS_COUNT = 10
    }
    fun getCalendars(): Set<CalendarInfo>
    fun getEvents(): List<CalendarEvent>
}
