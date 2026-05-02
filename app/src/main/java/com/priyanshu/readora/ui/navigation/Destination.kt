package com.priyanshu.readora.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Destination : NavKey {
    @Serializable
    data object Splash : Destination

    @Serializable
    data object Library : Destination

    @Serializable
    data class Reader(val bookId: Long) : Destination
}
