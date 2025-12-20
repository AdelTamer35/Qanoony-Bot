package com.iadel.qanoonybot.presentation.screen.chat

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

sealed interface ChatEffect {
    @OptIn(ExperimentalUuidApi::class)
    data class NavigateToResourceDetails(val resourceId: Uuid) : ChatEffect
}