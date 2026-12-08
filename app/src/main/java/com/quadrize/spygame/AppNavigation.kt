package com.quadrize.spygame

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.quadrize.spygame.ui.GameSetupScreen
import com.quadrize.spygame.ui.HomeScreen
import com.quadrize.spygame.ui.RoleDealScreen
import com.quadrize.spygame.ui.RulesScreen
import kotlinx.serialization.Serializable

@Serializable
internal data class RoleDealRoute(val playerCount: Int) : NavKey
@Serializable
internal data object HomeRoute : NavKey

@Serializable
internal data object RulesRoute : NavKey

@Serializable
internal data object SetupRoute : NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(HomeRoute)

    fun goBack() {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = ::goBack,
        entryProvider = entryProvider {
            entry<HomeRoute> {
                HomeScreen(
                    onOpenRules = { backStack.add(RulesRoute) },
                    onOpenSetup = { backStack.add(SetupRoute) }
                )
            }

            entry<RulesRoute> {
                RulesScreen(onBack = ::goBack)
            }

            entry<SetupRoute> {
                GameSetupScreen(onBack = ::goBack,
                    onStartGame = { count ->
                    backStack.add(RoleDealRoute(count))
                })
            }
            entry<RoleDealRoute> { route ->
                RoleDealScreen(playerCount = route.playerCount)
            }
        }
    )
}
