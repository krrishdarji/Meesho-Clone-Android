package com.example.shopping.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.shopping.R
import com.example.shopping.presentation.components.CategoryProductCard
import com.example.shopping.presentation.components.CategoryProductItem
import com.example.shopping.presentation.navigation.Routes
import kotlinx.coroutines.launch


data class Category(
    val name: String,
    val iconRes: Int
)

//This is the Category Screen UI of Bottom Bar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(navController: NavController) {

    val categories = listOf(
        Category("Popular", R.drawable.women_image),
        Category("Kurti, Saree & Lehenga", R.drawable.women_image),
        Category("Women Western", R.drawable.women_image),
        Category("Men", R.drawable.women_image),
        Category("Women", R.drawable.women_image),
        Category("Kids", R.drawable.boy),
        Category("Seasonal", R.drawable.women_image),
        Category("Home & Kitchen", R.drawable.women_image),
        Category("Kurta", R.drawable.women_image),
        Category("Perfume", R.drawable.women_image),
        Category("Shirts", R.drawable.women_image)
    )


    val allProducts = listOf(
        CategoryProductItem(R.drawable.boy, "Kids wear","Popular"),
        CategoryProductItem(R.drawable.boy, "Girls wear","Popular"),
        CategoryProductItem(R.drawable.boy, "Mens wear","Men"),
        CategoryProductItem(R.drawable.boy, "Kurtis & Dress","Kurti, Saree & Lehenga"),
        CategoryProductItem(R.drawable.boy, "Women Suits","Kurti, Saree & Lehenga"),
        CategoryProductItem(R.drawable.boy, "Wedding Dress","Kurti, Saree & Lehenga"),
        CategoryProductItem(R.drawable.boy, "Party Dress","Kurti, Saree & Lehenga"),
        CategoryProductItem(R.drawable.boy, "Engagement\n      Dress","Kurti, Saree & Lehenga"),
        CategoryProductItem(R.drawable.boy, "jeans","Women Western"),
        CategoryProductItem(R.drawable.boy, "Shirt","Men"),
        CategoryProductItem(R.drawable.boy, "Saree","Women"),
        CategoryProductItem(R.drawable.boy, "Shirts & Pants","Kids"),
        CategoryProductItem(R.drawable.boy, "Summer","Seasonal"),
        CategoryProductItem(R.drawable.boy, "Mixer","Home & Kitchen"),
        CategoryProductItem(R.drawable.boy, "Stove","Home & Kitchen"),
        CategoryProductItem(R.drawable.boy, "Kurta's","Kurta"),
        CategoryProductItem(R.drawable.boy, "Perfumes","Perfume"),
        CategoryProductItem(R.drawable.boy, "Shirts","Shirts"),
    )


    val categoryIndexMap = mutableMapOf<String, Int>()
    var itemIndex = 0

    val sections = categories.map { category ->
        categoryIndexMap[category.name] = itemIndex
        val filteredProducts = allProducts.filter { it.categoryName == category.name }
        itemIndex += 2  // 2 for header, rest for products
        CategorySection(category = category, products = filteredProducts)
    }


    var selectedCategory by remember { mutableStateOf(categories[0]) }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(selectedCategory) {
        categoryIndexMap[selectedCategory.name]?.let { index ->
            coroutineScope.launch {
                listState.animateScrollToItem(index)
            }
        }
    }


    Scaffold(
        modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars),
        containerColor = Color.White,
        topBar = {
            // Top app bar
            TopAppBar(
                title = {
                    Text(
                        text = "CATEGORIES",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { navController.navigate(Routes.SearchBarScreen)}) {
                        Icon(Icons.Default.Search,
                            modifier = Modifier.size(26.dp),
                            contentDescription = "Search")
                    }
                    IconButton(onClick = {
                        navController.navigate(Routes.WishListScreen)
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.heart1),
                            modifier = Modifier.size(22.dp),
                            contentDescription = "Search"
                        )
                    }
                    IconButton(onClick = {
                        navController.navigate(Routes.CartScreen)
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.shopping_cart),
                            contentDescription = "Cart",
                            modifier = Modifier.size(22.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(Color.White)
            )
        }
    ) { innerPadding ->
        Row(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Left sidebar with categories
            CategorySidebar(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )
            // Main content
            // Right: Product Sections
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(8.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                sections.forEach { section ->
                    item {
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = section.category.name,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(start = 12.dp),
                                thickness = 1.5.dp,
                                color = colorResource(R.color.gray))
                        }

                    }
                    item {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3), // Change to 2 or 3 depending on your design
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 100.dp, max = 500.dp), // Restrict height or use LazyRow for horizontal scrolling
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            userScrollEnabled = false // Let main column handle scroll
                        ) {
                            items(section.products) { product ->
                                CategoryProductCard(product = product)
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun CategorySidebar(
    categories: List<Category>,
    selectedCategory: Category,
    onCategorySelected: (Category) -> Unit
) {
    LazyColumn(
        modifier = Modifier.padding(bottom = 12.dp)
            .shadow(elevation = 4.dp)
            .width(80.dp)
            .fillMaxHeight()
            .background(Color.White)
    ) {
        items(categories) { category ->
            CategoryItem(
                category = category,
                isSelected = category == selectedCategory,
                onClick = { onCategorySelected(category) }
            )
        }
    }
}


@Composable
fun CategoryItem(
    category: Category,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        //content
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f)  //takes all available space
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF0F0F0)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = category.iconRes),
                    contentDescription = category.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(40.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = category.name,
                textAlign = TextAlign.Center,
                fontSize = 10.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = Color.DarkGray,
                maxLines = 2,
                lineHeight = 14.sp,
                overflow = TextOverflow.Ellipsis
            )
        }
        // Indicator on the right
        if (isSelected) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(70.dp) // Adjust to your item height
                    .background(
                        color = Color(0xFF28942B),
                        shape = RoundedCornerShape(topStart = 50.dp, bottomStart = 50.dp)
                    )
            )
        } else {
            Spacer(modifier = Modifier.width(4.dp))
        }
    }
}


data class CategorySection(
    val category: Category,
    val products: List<CategoryProductItem>
)
