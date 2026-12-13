package com.amma.tailoring

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.amma.tailoring.navigation.Routes
import com.amma.tailoring.ui.screens.*
import com.amma.tailoring.ui.theme.AmmaTailoringBookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AmmaTailoringBookTheme { App() } }
    }
}

@Composable
fun App() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.DASHBOARD) {
        composable(Routes.DASHBOARD) { DashboardScreen(onNavigate = { nav.navigate(it) }) }
        composable(Routes.ADD_CUSTOMER) { AddCustomerScreen(onSaved = { nav.popBackStack() }, onBack = { nav.popBackStack() }) }
        composable(Routes.CUSTOMER_LIST) { CustomerListScreen(onBack = { nav.popBackStack() }, onCustomer = { nav.navigate("customer_details/$it") }) }
        composable(Routes.CUSTOMER_DETAILS, arguments = listOf(navArgument("customerId") { type = NavType.StringType })) { entry ->
            CustomerDetailsScreen(entry.arguments?.getString("customerId") ?: "", onBack = { nav.popBackStack() }, onPayment = { nav.navigate("payment/$it") })
        }
        composable(Routes.PAYMENT, arguments = listOf(navArgument("customerId") { type = NavType.StringType })) { entry ->
            PaymentScreen(entry.arguments?.getString("customerId") ?: "", onBack = { nav.popBackStack() })
        }
        composable(Routes.REPORTS) { ReportsScreen(onBack = { nav.popBackStack() }) }
        composable(Routes.BACKUP) { BackupScreen(onBack = { nav.popBackStack() }) }
        composable(Routes.SETTINGS) { SettingsScreen(onBack = { nav.popBackStack() }) }
    }
}
