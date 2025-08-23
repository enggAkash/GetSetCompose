package com.engineerakash.getsetcompose

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val TAG = "JetTip"

@Preview
@Composable
fun TipScreen() {
    var totalAmountPerPerson by rememberSaveable { mutableDoubleStateOf(0.0) }
    var enteredBillAmount by rememberSaveable { mutableStateOf("") }
    var splitBetweenPeople by rememberSaveable { mutableIntStateOf(1) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.padding(vertical = 10.dp))

            // Total Per Person Card
            TotalAmountPerPersonCard(totalAmountPerPerson)

            // Bill Detail Card
            Card(
                border = BorderStroke(0.5.dp, Color.Gray),
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {

                Column(
                    modifier = Modifier
                        .background(Color.White)
                        .padding(10.dp)
                ) {

                    //Enter Bill Amount
                    BillAmountTextField(enteredBillAmount) { newBillAmount ->
                        enteredBillAmount = newBillAmount
                        totalAmountPerPerson =
                            calculateTotalAmountPerPerson(
                                enteredBillAmount.toDoubleOrNull() ?: 0.0, splitBetweenPeople
                            )
                    }

                    Spacer(modifier = Modifier.padding(vertical = 10.dp))

                    //Split Between People
                    SplitBetweenPeople(splitBetweenPeople) { newSplitBetweenPeople ->
                        splitBetweenPeople = newSplitBetweenPeople
                        totalAmountPerPerson =
                            calculateTotalAmountPerPerson(
                                enteredBillAmount.toDoubleOrNull() ?: 0.0, splitBetweenPeople
                            )
                    }

                }

            }
        }
    }
}

@Composable
private fun SplitBetweenPeople(
    splitBetweenPeople: Int,
    onSplitPeopleChanged: (Int) -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = "Split", fontSize = 17.sp)

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Card(
                onClick = {
                    if (splitBetweenPeople > 1) {
                        onSplitPeopleChanged(splitBetweenPeople - 1)
                    }
                },
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                shape = CircleShape,
            ) {
                Icon(
                    painterResource(R.drawable.ic_minus),
                    contentDescription = "Reduce People",
                    modifier = Modifier
                        .background(Color.White)
                        .size(36.dp)
                        .padding(5.dp)

                )
            }

            Text(
                text = splitBetweenPeople.toString(),
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(horizontal = 10.dp)
            )

            Card(
                onClick = {
                    onSplitPeopleChanged(splitBetweenPeople + 1)
                },
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                shape = CircleShape,
            ) {
                Icon(
                    painterResource(R.drawable.ic_plus),
                    contentDescription = "Add People",
                    modifier = Modifier
                        .background(Color.White)
                        .size(36.dp)
                        .padding(5.dp)
                )
            }
        }
    }

}

@Composable
private fun BillAmountTextField(
    initialBillAmount: String,
    onBillAmountChange: (String) -> Unit
) {

    OutlinedTextField(
        value = initialBillAmount,
        label = { Text(text = "Enter Bill") },
        onValueChange = { newBillAmount: String ->
            onBillAmountChange(newBillAmount)
        },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        leadingIcon = {
            Text("₹", fontSize = 18.sp)
        },
        textStyle = TextStyle(
            fontSize = 18.sp
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal,
            imeAction = ImeAction.Done
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xff885cd7),
        )
    )
}

@Composable
private fun TotalAmountPerPersonCard(amount: Double) {
    Card(
        shape = RoundedCornerShape(10f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0Xffe8d2f1))
                .padding(horizontal = 15.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Total Per Person", fontSize = 20.sp, fontWeight = FontWeight.W500)
            Text(text = "₹ $amount", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

fun calculateTotalAmountPerPerson(
    enteredBillAmount: Double,
    splitBetWeen: Int = 1,
    tipAmount: Double = 0.0
): Double {
    Log.d(
        TAG,
        "calculateTotalAmountPerPerson: enteredBillAmount: $enteredBillAmount, splitBetween: $splitBetWeen, tipAmount: $tipAmount"
    )
    return (enteredBillAmount + tipAmount) / splitBetWeen
}