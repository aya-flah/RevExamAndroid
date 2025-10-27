package com.example.revision1.screens.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

import com.example.revision1.viewmodels.LoginState
import com.example.revision1.viewmodels.LoginViewModel

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: () -> Unit,
    onAutoLogin: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }

    val loginState by viewModel.loginState.collectAsState()

    // Debug logging
    LaunchedEffect(loginState) {
        println("DEBUG: LoginState changed to: $loginState")
        when (loginState) {
            is LoginState.Success -> {
                println("DEBUG: Login successful, navigating to Home")
                onLoginSuccess()
            }
            is LoginState.Error -> {
                println("DEBUG: Login error: ${(loginState as LoginState.Error).message}")
            }
            is LoginState.Loading -> {
                println("DEBUG: Login in progress...")
            }
            else -> {
                println("DEBUG: Login state idle")
            }
        }
    }

    // Auto login check
    LaunchedEffect(Unit) {
        println("DEBUG: Auto login check started")
        if (viewModel.checkAutoLogin()) {
            println("DEBUG: Auto login triggered")
            onAutoLogin()
        } else {
            println("DEBUG: No auto login credentials found")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Library App",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
                println("DEBUG: Username changed to: $it")
            },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                println("DEBUG: Password changed to: $it")
            },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = {
                    rememberMe = it
                    println("DEBUG: Remember me changed to: $it")
                }
            )
            Text("Remember Me")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                println("DEBUG: Login button clicked")
                println("DEBUG: Username: '$username', Password: '$password'")

                // Input validation
                if (username.isNotBlank() && password.isNotBlank()) {
                    println("DEBUG: Calling viewModel.login()")
                    viewModel.login(username, password, rememberMe)
                } else {
                    println("DEBUG: Validation failed - empty fields")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = loginState !is LoginState.Loading
        ) {
            if (loginState is LoginState.Loading) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp))
                Text("Logging in...")
            } else {
                Text("LOGIN")
            }
        }

        // Show current state for debugging
        Text(
            text = "Current state: $loginState",
            color = Color.Gray,
            modifier = Modifier.padding(top = 16.dp)
        )

        if (loginState is LoginState.Error) {
            Text(
                text = (loginState as LoginState.Error).message,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}