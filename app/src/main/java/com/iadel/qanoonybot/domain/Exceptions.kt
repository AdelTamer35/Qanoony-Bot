package com.iadel.qanoonybot.domain

open class QanoonyBotException(message: String = "Qanoony Bot Exception") : Exception(message)

class NoInternetException(message: String = "No Internet") : QanoonyBotException(message)

class NoDataFoundException(message: String = "No Data Found") : QanoonyBotException(message)