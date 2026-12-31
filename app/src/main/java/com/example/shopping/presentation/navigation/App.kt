package com.example.shopping.presentation.navigation

import AllCategoriesScreenUi
import GetAllFav
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box


import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.bottombar.AnimatedBottomBar
import com.example.bottombar.model.IndicatorDirection
import com.example.bottombar.model.IndicatorStyle
import com.example.shopping.R
import com.example.shopping.presentation.components.DetailedProductItem
import com.example.shopping.presentation.screens.CartScreenUi
import com.example.shopping.presentation.screens.CategoryScreen
import com.example.shopping.presentation.screens.CheckOutScreenUi
import com.example.shopping.presentation.screens.EachCategorieProductScreenUi
import com.example.shopping.presentation.screens.EachProductDetailsScreenUi
import com.example.shopping.presentation.screens.HomeScreenUi
import com.example.shopping.presentation.screens.LoginScreenUi
import com.example.shopping.presentation.screens.PayScreen
import com.example.shopping.presentation.screens.ProfileScreenUi
import com.example.shopping.presentation.screens.SingUpScreenUi
import com.example.shopping.presentation.screens.GetAllProducts
import com.example.shopping.presentation.screens.MeeshoMallScreen
import com.example.shopping.presentation.screens.MyOrderScreen
import com.example.shopping.presentation.screens.SearchBarScreen
import com.google.firebase.auth.FirebaseAuth


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")  // surpress the innerpadding of the scaffold, because it is not used. instead of it hard code ".padding(bottom = if (shouldShowBottomBar.value) 60.dp else 0.dp)" 60dp is used

@Composable
fun App(firebaseAuth: FirebaseAuth, payTest: () -> Unit) {


    val navController = rememberNavController()

    var selectedItem by remember { mutableIntStateOf(0) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route
    var shouldShowBottomBar by remember { mutableStateOf(false) }


    LaunchedEffect(currentDestination) {
        shouldShowBottomBar = when (currentDestination) {
            Routes.HomeScreen::class.qualifiedName,
            Routes.CategoryScreen::class.qualifiedName,
            Routes.MyOrderScreen::class.qualifiedName,
            Routes.MeeshoMallScreen::class.qualifiedName -> true
            else -> false
        }
    }

    val BottomNavItem = listOf(
        BottomNavItem("Home",
            icon = painterResource(R.drawable.home),
            unseletedIcon = painterResource(R.drawable.home)),
        BottomNavItem("Categories",
            icon = painterResource(R.drawable.category),
            unseletedIcon = painterResource(R.drawable.category)),
        BottomNavItem(
            "Mall",
            icon = painterResource(R.drawable.mall),
            unseletedIcon = painterResource(R.drawable.mall)
        ),
        BottomNavItem("My Orders",
            icon = painterResource(R.drawable.order),
            unseletedIcon = painterResource(R.drawable.order)),

        )

    var startScreen = if (firebaseAuth.currentUser == null) {
        SubNavigation.LoginSingUpScreen
    } else {
        SubNavigation.MainHomeScreen
    }

    Scaffold(
        Modifier.fillMaxWidth().windowInsetsPadding(WindowInsets.navigationBars),
        bottomBar = {
            if (shouldShowBottomBar) {
                    AnimatedBottomBar(
                        selectedItem = selectedItem,
                        itemSize = BottomNavItem.size,
                        containerColor = Color.White,

                        ) {
                        BottomNavItem.forEachIndexed { index, navigationItem ->
                            NavigationBarItem(
                                //modifier = Modifier.align(alignment = Alignment.Top),
                                selected = selectedItem == index,
                                onClick = {

                                    selectedItem = index
                                    when (index) {
                                        0 -> navController.navigate(Routes.HomeScreen)
                                        1 -> navController.navigate(Routes.CategoryScreen)
                                        2 -> navController.navigate(Routes.MeeshoMallScreen)
                                        3 -> navController.navigate(Routes.MyOrderScreen)
                                    }


                                },
                                label = {
                                    if (index == selectedItem) {
                                        Text(
                                            text = navigationItem.name,
                                            color = Color.Black,
                                            fontSize = 10.sp
                                        )
                                    } else {
                                        Text(
                                            text = navigationItem.name,
                                            color = Color.Gray,
                                            fontSize = 10.sp
                                        )
                                    }
                                },
                                icon = {
                                    Icon(
                                        painter = navigationItem.icon,
                                        contentDescription = navigationItem.name,
                                        modifier = Modifier.size(24.dp),
                                        tint = if (index == selectedItem) {
                                            Color.Black
                                        } else Color.Gray
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent
                                )
                            )
                        }
                    }
                }
        }
    ) { innerpadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = if (shouldShowBottomBar) 45.dp else 0.dp)
        ) {

            NavHost(navController = navController, startDestination = startScreen) {


                navigation<SubNavigation.LoginSingUpScreen>(startDestination = Routes.LoginScreen) {
                    composable<Routes.LoginScreen> {
                        LoginScreenUi(
                            navController = navController
                        )
                    }

                    composable<Routes.SingUpScreen> {
                        SingUpScreenUi(
                            navController = navController
                        )
                    }
                }

                navigation<SubNavigation.MainHomeScreen>(startDestination = Routes.HomeScreen) {
                    composable<Routes.HomeScreen> {
                        HomeScreenUi(
                            navController = navController
                        )
                    }

                    composable<Routes.CategoryScreen> {
                        CategoryScreen(navController)
                    }

                    composable<Routes.MeeshoMallScreen> {
                        MeeshoMallScreen(navController)
                    }

                    composable<Routes.MyOrderScreen> {
                        MyOrderScreen(navController)
                    }

                    composable<Routes.ProfileScreen> {
                        ProfileScreenUi(firebaseAuth = firebaseAuth, navController = navController)
                    }

                    composable<Routes.WishListScreen> {
                        GetAllFav(
                            navController = navController
                        )
                    }

                    composable<Routes.CartScreen> {
                        CartScreenUi(
                            navController = navController
                        )
                    }

                    composable<Routes.SearchBarScreen> {
                        SearchBarScreen(navController)
                    }

                    composable<Routes.PayScreen> {
                        PayScreen(navController)
                    }

                    composable<Routes.SeeAllProductsScreen> {
                        GetAllProducts(
                            navController = navController
                        )

                    }

                    composable<Routes.AllCategoriesScreen> {
                        AllCategoriesScreenUi(
                            navController = navController
                        )


                    }

                }


                composable<Routes.EachProductDetailsScreen> {
                    val product: Routes.EachProductDetailsScreen = it.toRoute()
                    EachProductDetailsScreenUi(
                        productID = product.productID,
                        navController = navController


                    )
                }

                composable<Routes.EachCategoryItemsScreen> {
                    val category: Routes.EachCategoryItemsScreen = it.toRoute()
                    EachCategorieProductScreenUi(
                        categoryName = category.categoryName,
                        navController = navController
                    )
                }

                composable<Routes.CheckoutScreen> {
                    val product: Routes.EachProductDetailsScreen = it.toRoute()
                    CheckOutScreenUi(
                        productID = product.productID,
                        navController = navController,
                        pay = payTest
                    )
                }


            }


        }

    }


}


data class BottomNavItem(
    val name: String,
    val icon: Painter,
    val unseletedIcon: Painter)
