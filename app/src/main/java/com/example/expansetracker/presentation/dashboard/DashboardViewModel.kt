package com.example.expansetracker.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expansetracker.domain.usecase.GetDashboardSummaryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getDashboardSummaryUseCase: GetDashboardSummaryUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    init {
        getDashboardSummary()
    }

    private fun getDashboardSummary() {
        viewModelScope.launch {
            getDashboardSummaryUseCase.invoke()
                .onStart { _state.value = _state.value.copy(isLoading = true) }
                .catch { exception ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = exception.message ?: "An unexpected error occurred"
                    )
                }
                .collect { summary ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        totalBalance = summary.totalBalance,
                        totalIncome = summary.totalIncome,
                        totalExpense = summary.totalExpense,
                        recentTransactions = summary.recentTransactions,
                        error = null
                    )
                }
        }
    }
}
