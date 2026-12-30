package com.jykim.fanfeed.presentation.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.jykim.fanfeed.R

enum class TopLevelDestination(
    val route: Any,
    @param:StringRes val labelRes: Int,
    @param:DrawableRes val iconRes: Int
) {
    HOME(HomeRoute, R.string.tab_home, R.drawable.ic_home),
    SEARCH(SearchRoute, R.string.tab_search, R.drawable.ic_search),
    FAVORITES(FavoritesRoute, R.string.tab_favorites, R.drawable.ic_star)
}
