package com.example.unitconverter


import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onVisibilityChangedNode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import com.example.unitconverter.ui.theme.UnitconverterTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitconverterTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.White
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        unitconverter()
                    }
                }

            }
        }
    }

    @Composable
    fun unitconverter() {
        var input by remember { mutableStateOf(" ") }
        var output by remember { mutableStateOf(" ") }
        var iexpanded by remember { mutableStateOf(false) }
        var oexpanded by remember { mutableStateOf(false) }
        val iconversionfactor = remember { mutableStateOf(1.0) }
        val oconversionfactor = remember { mutableStateOf(1.0) }

        fun convert() {
            val imputvalue = input.toDoubleOrNull() ?: 0.0
            val result =
                (imputvalue * iconversionfactor.value * 100.0 / oconversionfactor.value).toInt() / 100
            output = result.toString()
            Toast.makeText(this, "converted", Toast.LENGTH_SHORT).show()
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = " unit converter", color = Color.Black, style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = input, onValueChange = { input = it },
                label = { Text(text = "enter value") })
            Spacer(modifier = Modifier.height(10.dp))
            Row {

                Box()
                {
                    Button(onClick = { iexpanded = true }) {
                        Text(text = "click me")


                        Icon(Icons.Default.ArrowDropDown, contentDescription = "ArrowDropDown")
                    }

                        DropdownMenu(
                            expanded = iexpanded,
                            onDismissRequest = { onVisibilityChangedNode {iexpanded=false } }) {
                            DropdownMenuItem(
                                text = { Text(text = "km") },
                                onClick = {
                                    iexpanded = false
                                    output = "km"
                                    iconversionfactor.value = 1000.0
                                    convert()
                                })
                            DropdownMenuItem(
                                text = { Text(text = "mm") },
                                onClick = {
                                    iexpanded = false
                                    output= "mm"
                                    iconversionfactor.value = 0.001
                                    convert()
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(text = "cm") },
                                onClick = {
                                    iexpanded = false
                                    output = "cm"
                                    iconversionfactor.value = 0.01
                                    convert()
                                })


                        }

                }



                Spacer(modifier = Modifier.width(10.dp))
                Box {
                    Button(onClick = { oexpanded = true }) {

                        Text(text = "Select")
                        Icon(Icons.Default.ArrowDropDown, contentDescription = "ArrowDropDown")
                    }

                        DropdownMenu(
                            expanded = oexpanded,
                            onDismissRequest = { onVisibilityChangedNode {oexpanded = false } }
                        )
                        {
                            DropdownMenuItem(
                                text = { Text(text = "cm") },
                                onClick = {
                                    oexpanded = false
                                    output = "cm"
                                    oconversionfactor.value = 0.01
                                    convert()
                                })
                            DropdownMenuItem(
                                text = { Text(text = "foot") },
                                onClick = {
                                    oexpanded = false
                                    output = "foot"
                                    oconversionfactor.value = 0.3048
                                    convert()
                                })
                            DropdownMenuItem(
                                text = { Text(text = "inch") },
                                onClick = {
                                    oexpanded = false
                                    output = " inch"
                                    oconversionfactor.value = 0.0254
                                    convert()
                                })
                        }

                }
            }

            Text(text = " result : $output", color = Color.Black, style = MaterialTheme.typography.headlineMedium)
        }
    }
}



// Define the function OUTSIDE the class
@Composable
fun unitconverter() {
    // ... all your existing unitconverter code ...
}

@Preview(showBackground = true)
@Composable
fun unitconverterPreview() {
    unitconverter() // Now this works!
}




