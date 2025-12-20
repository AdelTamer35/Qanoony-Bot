package com.iadel.qanoonybot.presentation.base

sealed interface ErrorState {
    data object NoInternet : ErrorState
    data object NoDataFound : ErrorState
    data object UnknownError : ErrorState
}