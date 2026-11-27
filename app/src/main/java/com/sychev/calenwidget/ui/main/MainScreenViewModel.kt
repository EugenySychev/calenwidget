package com.sychev.calenwidget.ui.main

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.appwidget.updateAll
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sychev.calenwidget.repository.CalendarRepository
import com.sychev.calenwidget.repository.PreferenceRepository
import com.sychev.calenwidget.widget.CalendarWidget
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class MainScreenViewModel @Inject constructor(
    @ApplicationContext
    private val context: Context,
    private val calendarRepository: CalendarRepository,
    private val preferenceRepository: PreferenceRepository,
) : ViewModel(){
    private val _uiState = MutableStateFlow(MainActivityUiState())
    val uiState: StateFlow<MainActivityUiState> = _uiState.asStateFlow()

    init {
        fetchData()
    }

    fun onActions(action: MainScreenActions) {
        when (action) {
            is MainScreenActions.UpdateFontSize -> {
                preferenceRepository.setFontSize(action.fontSize)
                fetchData()
            }
            is MainScreenActions.UpdateCalendarBackgroundAlpha -> {
                preferenceRepository.setCalendarColorAlpha(action.alpha)
                fetchData()
            }
            is MainScreenActions.UpdateBackgroundAlpha -> {
                preferenceRepository.setBackgroundAlpha(action.alpha)
                fetchData()
            }
            is MainScreenActions.CalendarClicked -> {
                val calendars = uiState.value.calendars.map {
                    if (it.id == action.calendarId) {
                        it.copy(isSelected = !it.isSelected)
                    } else {
                        it
                    }
                }
                preferenceRepository.setSelectedCalendars(calendars)
                fetchData()
            }
            is MainScreenActions.UpdateBackgroundColor -> {
                preferenceRepository.setBackgroundColor(action.colorArgb)
                fetchData()
            }
            is MainScreenActions.UpdateTextColor -> {
                preferenceRepository.setTextColor(action.colorArgb)
                fetchData()
            }
            is MainScreenActions.UpdateItemsCount -> {
                preferenceRepository.setItemsCount(action.count)
                fetchData()
            }
            is MainScreenActions.UpdateShowAddButton -> {
                preferenceRepository.setShowAddButton(action.l)
                fetchData()
            }
        }
    }
    private fun fetchData() {
        updateWidgetUiState()
        updateAppWidget()
        updateCalendarsList()
    }

    private fun updateCalendarsList() {
        val calendars = calendarRepository.getCalendars().map { calendarInfo ->
            val selected = uiState.value.calendars
                .find{ it.id == calendarInfo.id }
                ?.isSelected ?: true
            calendarInfo.copy(
                isSelected = selected,
            )
        }
        _uiState.update {
            it.copy(
                calendars = calendars,
            )
        }
    }

    private fun updateWidgetUiState() {
        _uiState.update { state ->
            state.copy(
                widgetParams = WidgetParams(
                    fontSize = preferenceRepository.getFontSize(),
                    bgAlpha = preferenceRepository.getBackgroundAlpha(),
                    bgColorArgb = preferenceRepository.getBackgroundColor(),
                    textColorArgb = preferenceRepository.getTextColor(),
                    calendarColorAlpha = preferenceRepository.getCalendarColorAlpha(),
                    itemsCount = preferenceRepository.getItemsCount(),
                    isShowAddButton = preferenceRepository.getShowAddButton(),
                ),
                calendars = preferenceRepository.getSelectedCalendars(),
            )
        }
    }

    private fun updateAppWidget() {
        viewModelScope.launch {
            val manager = GlanceAppWidgetManager(context)
            val glanceIds = manager.getGlanceIds(CalendarWidget::class.java)

            glanceIds.forEach { glanceId ->
                updateAppWidgetState(
                    context, glanceId,
                    updateState = {
                        Log.d("LOG", "Widget updated!!!")
                    }
                )
                CalendarWidget().update(context, glanceId)
            }
        }
    }
}