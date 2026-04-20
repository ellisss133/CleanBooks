package com.example.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.presentation.bookdetail.ui.BookDetailScreen
import com.example.presentation.booklist.ui.BookListScreen

object Route {
    const val BOOK_LIST = "book_list"
    const val BOOK_DETAIL = "book_detail/{bookId}"
    fun bookDetail(id: String) = "book_detail/$id"
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Route.BOOK_LIST
    ) {
        composable(Route.BOOK_LIST) {
            BookListScreen(
                onBookClick = { id ->
                    navController.navigate(Route.bookDetail(id))
                }
            )
        }

        composable(
            route = Route.BOOK_DETAIL,
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStack ->
            val bookId = backStack.arguments?.getString("bookId") ?: return@composable
            BookDetailScreen(
                bookId = bookId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
