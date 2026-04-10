package com.utp.ioscalculator.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

/**
 * ShowCalculator: Interfaz de la calculadora.
 */
@Composable
fun ShowCalculator(
    navController: NavController,
    viewModel: CalculatorViewModel = viewModel()
) {
    val result = viewModel.result.value
    val expression = viewModel.expression.value
    val scrollState = rememberScrollState()

    // Auto-scroll al final cuando el resultado cambia
    LaunchedEffect(result) {
        scrollState.scrollTo(scrollState.maxValue)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .safeDrawingPadding()
    ) {
        // BOTÓN DE HISTORIAL
        Button(
            onClick = { navController.navigate("history") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color(0xFFFFA70E)
            ),
            modifier = Modifier
                .padding(start = 10.dp, top = 10.dp)
                .size(60.dp)
        ) {
            Text(text = "☰", fontSize = 35.sp)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(10.dp),
            verticalArrangement = Arrangement.Bottom,
        ) {
            // Muestra la operación completa arriba
            if (expression.isNotEmpty()) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 5.dp, start = 5.dp),
                    text = expression,
                    fontSize = 32.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.End,
                    maxLines = 1
                )
            }

            // Resultado principal
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 5.dp, start = 5.dp)
                    .horizontalScroll(scrollState),
                text = result,
                fontSize = 80.sp,
                color = Color.White,
                textAlign = TextAlign.End,
                softWrap = false,
                maxLines = 1
            )

            // Botones
            Column(
                Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    ShowButton("AC", Color(0xFF5E5D59), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("⁺/-", Color(0xFF5E5D59), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("%", Color(0xFF5E5D59), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("÷", Color(0xFFFFA70E), viewModel, modifier = Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    ShowButton("7", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("8", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("9", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("x", Color(0xFFFFA70E), viewModel, modifier = Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    ShowButton("4", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("5", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("6", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("-", Color(0xFFFFA70E), viewModel, modifier = Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    ShowButton("1", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("2", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("3", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("+", Color(0xFFFFA70E), viewModel, modifier = Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    ShowButton("", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f)) // Círculo sobrante
                    ShowButton("0", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton(",", Color(0xFF2A2928), viewModel, modifier = Modifier.weight(1f))
                    ShowButton("=", Color(0xFFFFA70E), viewModel, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

/**
 * ShowButton: Componente que representa un botón en la calculadora.
 */
@Composable
fun ShowButton(
    text: String,
    color: Color,
    viewModel: CalculatorViewModel,
    modifier: Modifier = Modifier,
    textColor: Color = Color.White
) {
    Button(
        onClick = { viewModel.manageClickButtons(text) },
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = textColor),
        modifier = modifier.aspectRatio(1f)
    ) {
        Text(
            text = text,
            fontSize = if (text == "AC") 26.sp else 28.sp,
            textAlign = TextAlign.Center,
            softWrap = false
        )
    }
}