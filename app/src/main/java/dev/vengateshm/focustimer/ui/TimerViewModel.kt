package dev.vengateshm.focustimer.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class TimerMode(val durationSeconds: Long) {
    FOCUS(25 * 60L),
    SHORT_BREAK(5 * 60L),
    LONG_BREAK(15 * 60L)
}

enum class TimerStatus {
    IDLE, RUNNING, PAUSED
}

data class TimerUiState(
    val mode: TimerMode = TimerMode.FOCUS,
    val timeLeftSeconds: Long = TimerMode.FOCUS.durationSeconds,
    val status: TimerStatus = TimerStatus.IDLE,
    val progress: Float = 1.0f
)

sealed class TimerEvent {
    object TimerFinished : TimerEvent()
}

class TimerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<TimerEvent>()
    val events: SharedFlow<TimerEvent> = _events.asSharedFlow()

    private var timerJob: Job? = null

    fun setMode(mode: TimerMode) {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                mode = mode,
                timeLeftSeconds = mode.durationSeconds,
                status = TimerStatus.IDLE,
                progress = 1.0f
            )
        }
    }

    fun startTimer() {
        if (_uiState.value.status == TimerStatus.RUNNING) return

        _uiState.update { it.copy(status = TimerStatus.RUNNING) }
        
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeftSeconds > 0) {
                delay(1000L)
                _uiState.update { state ->
                    val newTime = state.timeLeftSeconds - 1
                    state.copy(
                        timeLeftSeconds = newTime,
                        progress = newTime.toFloat() / state.mode.durationSeconds
                    )
                }
            }
            _uiState.update { it.copy(status = TimerStatus.IDLE, timeLeftSeconds = 0, progress = 0f) }
            _events.emit(TimerEvent.TimerFinished)
        }
    }

    fun pauseTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(status = TimerStatus.PAUSED) }
    }

    fun resetTimer() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                timeLeftSeconds = it.mode.durationSeconds,
                status = TimerStatus.IDLE,
                progress = 1.0f
            )
        }
    }

    fun formatTime(seconds: Long): String {
        val minutes = seconds / 60
        val remainingSeconds = seconds % 60
        return "%02d:%02d".format(minutes, remainingSeconds)
    }
}
