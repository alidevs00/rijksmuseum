package com.example.ticketswap

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.rememberNavController
import com.example.ticketswap.search.presentation.navigation.AppNavHost
import com.example.ticketswap.search.presentation.util.Event
import com.example.ticketswap.search.presentation.util.EventBus
import com.example.ticketswap.ui.theme.TicketSwapTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            TicketSwapTheme {
                AppNavHost(navController = navController)
            }
            ObserveEventBus()
        }
    }

    @Composable
    fun ObserveEventBus() {
        val context = LocalContext.current
        val lifecycle = LocalLifecycleOwner.current.lifecycle

        LaunchedEffect(lifecycle) {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                EventBus.eventFlow.collect { event ->
                    when (event) {
                        is Event.Toast -> {
                            Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
}