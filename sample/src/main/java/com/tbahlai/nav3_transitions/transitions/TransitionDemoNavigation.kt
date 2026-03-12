package com.tbahlai.nav3_transitions.transitions

import androidx.compose.animation.ContentTransform
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
data object TransitionList : NavKey

@Serializable
data class TransitionDetail(
    val name: String,
    val functionName: String,
    val emoji: String,
    val index: Int
) : NavKey

@Composable
fun TransitionDemoNavigation() {
    val backStack = rememberNavBackStack(TransitionList)
    var currentTransition by remember {
        mutableStateOf<Pair<ContentTransform, ContentTransform>?>(
            null
        )
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        transitionSpec = { currentTransition?.first ?: allTransitions[0].transition },
        popTransitionSpec = { currentTransition?.second ?: allTransitions[0].transitionPop },
        predictivePopTransitionSpec = {
            currentTransition?.second ?: allTransitions[0].transitionPop
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<TransitionList> {
                TransitionListScreen(
                    onTransitionClick = { demo ->
                        currentTransition = demo.transition to demo.transitionPop
                        backStack.add(
                            TransitionDetail(
                                name = demo.name,
                                functionName = demo.functionName,
                                emoji = demo.emoji,
                                index = allTransitions.indexOf(demo)
                            )
                        )
                    }
                )
            }
            entry<TransitionDetail> { entry ->
                TransitionDetailScreen(
                    transitionName = entry.name,
                    transitionFunctionName = entry.functionName,
                    emoji = entry.emoji,
                    gradient = gradients[entry.index % gradients.size],
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
