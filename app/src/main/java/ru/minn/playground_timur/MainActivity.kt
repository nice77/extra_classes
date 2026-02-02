package ru.minn.playground_timur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import ru.minn.playground_timur.screenone.ScreenOne
import ru.minn.playground_timur.screenone.ScreenTwo
import ru.minn.playground_timur.ui.theme.Playground_timurTheme

private const val SCREEN_ONE_ROUTE = "SCREEN_ONE"
private const val SCREEN_TWO_ROUTE = "SCREEN_TWO/{param}"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Playground_timurTheme {

                val controller = rememberNavController()
                NavHost(
                    navController = controller,
                    startDestination = SCREEN_ONE_ROUTE,
                ) {
                    composable(route = SCREEN_ONE_ROUTE) {
                        ScreenOne(
                            onClick = { textField ->
                                controller.navigate("SCREEN_TWO/$textField")
                            }
                        )
                    }

                    composable(
                        route = SCREEN_TWO_ROUTE,
                        arguments = listOf(navArgument("param") { type = NavType.StringType }),
                    ) { backStackEntry ->
                        val args = backStackEntry.arguments?.getString("param")
                        if (args != null) {
                            ScreenTwo(args)
                        }
                    }
                }

            }
        }
    }
}
