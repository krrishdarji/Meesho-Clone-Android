package com.example.shopping.presentation.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.shopping.R
import com.example.shopping.presentation.screens.utils.OrderPlacedDialog


//This Screen is to review the order and price and customer can place order from this Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PayScreen(navController: NavController) {

    var showOrderDialog by remember { mutableStateOf(false) }

    Scaffold (
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(Color.White),
                title = { Text("REVIEW YOUR ORDER"
                    ,fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(
                        onClick = {navController.popBackStack()}
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.arrowback),
                            contentDescription = "back button"
                        )
                    }
                }
            )
        },
        bottomBar = {
            HorizontalDivider(
                color = Color.LightGray,
                thickness = 0.5.dp
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
               Column (){
                Text("Rs. 9401", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                   Spacer(modifier = Modifier.height(4.dp))
                   Text("VIEW PRICE DETAILS", fontWeight = FontWeight.SemiBold, color = colorResource(R.color.magenta))
               }
                Card(
                    shape = RoundedCornerShape(4.dp),
                    colors = CardDefaults.cardColors(colorResource(R.color.magenta)),
                    onClick = {
                        showOrderDialog = true
                    }
                ) {
                    Text("Place Order",
                        fontSize = 16.sp,
                        modifier = Modifier.padding(12.dp),
                        color = Color.White)
                }
            }
            if(showOrderDialog) {
                OrderPlacedDialog(
                    onDismiss = { showOrderDialog = false },
                    onConfirm = {
                        showOrderDialog = false
                        // Add additional confirmation logic if needed
                    }
                )
            }

        }

    ){ innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            HorizontalDivider(
                color = Color.LightGray,
                thickness = 0.5.dp
            )
            Spacer(modifier = Modifier.height(16.dp))
          Column(
              modifier = Modifier.fillMaxWidth().background(color = Color.White)
                  .padding(vertical = 8.dp)
          ) {
              Row(
                  modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
              ) {
                  Box(
                      modifier = Modifier.size(150.dp, 150.dp).padding(horizontal = 12.dp)
                  ) {

                      Image(
                          painter = painterResource(R.drawable.women_image

                      ), contentDescription = "women image"
                      )
                  }

                  Column(modifier = Modifier.fillMaxWidth()) {
                      Text(
                          "Suits Light full Neck",
                          fontSize = 18.sp, fontWeight = FontWeight.SemiBold
                      )
                      Spacer(modifier = Modifier.height(6.dp))
                      Text(
                          "Rs. 10000",
                          fontSize = 20.sp, fontWeight = FontWeight.SemiBold
                      )
                      Spacer(modifier = Modifier.height(6.dp))
                      Text(
                          "No Returns-only Exchange",
                          fontSize = 16.sp, color = Color.Gray
                      )
                      Spacer(modifier = Modifier.height(6.dp))
                      Row {
                          Text("size: M", fontSize = 16.sp, color = Color.Gray)
                          Spacer(modifier = Modifier.width(8.dp))
                          Text("Qty: 1", fontSize = 16.sp, color = Color.Gray)
                      }

                  }
              }
              HorizontalDivider(
                  color = Color.LightGray,
                  thickness = 0.5.dp
              )
              Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text("sold by:", color = Color.Gray)
                  Spacer(modifier = Modifier.width(4.dp))
                  Text("GROWTH TEXTILE PRIVATE LIMITED", color = Color.Gray)
              }
          }
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier.fillMaxWidth()
                    .background(color = Color.White)
                    .padding(vertical = 8.dp)
            ) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Price Details", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Icon(painter = painterResource(R.drawable.arrowup),
                    tint = Color.Black,
                    contentDescription = null)
            }
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("Total Product Price", color = Color.Gray, fontSize = 14.sp)
                    Text("+ Rs. 10000", color = Color.Gray, fontSize = 14.sp)
                }
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("Total Discount", color = Color.Green, fontSize = 14.sp)
                    Text("- Rs. 599", color = Color.Gray, fontSize = 14.sp)
                }
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    color = Color.Gray,
                    thickness = 0.5.dp
                )
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("Order Total",fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text("Rs. 9401", fontSize = 14.sp,fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}





@Composable
@Preview
fun Pay(){
    PayScreen(navController = rememberNavController())
}