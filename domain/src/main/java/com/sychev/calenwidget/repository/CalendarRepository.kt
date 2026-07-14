package com.sychev.calenwidget.repository

import com.sychev.calenwidget.model.CalendarEvent
import com.sychev.calenwidget.model.CalendarInfo

interface CalendarRepository {
    fun getCalendars(): Set<CalendarInfo>
    fun getEvents(): List<CalendarEvent>
}
