package com.hcato.assistentv2.feature.advice.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hcato.assistentv2.feature.advice.presentation.viewmodels.AdviceViewModel
import dev.romainguy.kotlin.math.Float3
import io.github.sceneview.Scene
import io.github.sceneview.node.ModelNode
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelLoader

@Composable
fun AdviceScreen() {
    val viewModel: AdviceViewModel = hiltViewModel()
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)

    var assistantNode by remember { mutableStateOf<ModelNode?>(null) }

    LaunchedEffect(modelLoader) {
        val modelInstance = modelLoader.loadModelInstance("models/orphie.glb")
        if (modelInstance != null) {
            assistantNode = ModelNode(
                modelInstance = modelInstance,
                autoAnimate = false,
                scaleToUnits = 0.5f,
                centerOrigin = Float3(0f, 0.5f, 0f)
            ).apply {
                scale = Float3(1f, 1f, 1f)
                position = Float3(0f, 0f, 0f)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Texto
        Box(
            modifier = Modifier
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }
                uiState.advice != null -> {
                    Text(
                        text = uiState.advice!!.advice,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
                uiState.error != null -> {
                    Text(
                        text = "Error: ${uiState.error}",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
        // Modelo
        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxSize()
        ) {
            Scene(
                modifier = Modifier.fillMaxSize(),
                engine = engine,
                isOpaque = false,
                childNodes = listOfNotNull(assistantNode),
                onViewCreated = {
                    cameraNode.apply {
                        position = Float3(0f, 3.2f, 2.8f)
                        lookAt(Float3(0f, 3.2f, 0f))
                    }
                    mainLightNode?.apply {
                        intensity = 60_000f
                    }
                }
            )
        }
        // Boton
        Box(
            modifier = Modifier
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = { viewModel.loadAdvice() }
            ) {
                Text("Dame otro consejo")
            }
        }
    }
}