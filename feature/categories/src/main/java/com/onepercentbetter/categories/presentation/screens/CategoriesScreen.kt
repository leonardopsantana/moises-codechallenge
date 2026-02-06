package com.onepercentbetter.categories.presentation.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.onepercentbetter.categories.domain.model.Category
import com.onepercentbetter.core.ui.theme.ThemePreviews
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import androidx.core.graphics.toColorInt
import com.onepercentbetter.core.ui.components.OPBTopBar
import com.onepercentbetter.feature.categories.R
import com.onepercentbetter.navigation.bottomnavigation.BottomNavItem
import com.onepercentbetter.navigation.bottomnavigation.OPBBottomNavigation

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    viewModel: CategoryViewModel = koinViewModel(),
    navController: NavController,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    val scrollBehavior =
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            OPBTopBar(
                title = stringResource(BottomNavItem.Categories.title),
                scrollBehavior = scrollBehavior,
            )
        },
        bottomBar = {
            OPBBottomNavigation(navController = navController)
        },
        floatingActionButtonPosition = FabPosition.Center,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    selectedCategory = null
                    showBottomSheet = true
                },
                containerColor = MaterialTheme.colorScheme.primary,
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_category))
            }
        },
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (val state = uiState) {
                is CategoriesUIState.Success -> CategoryGrid(
                    categories = state.categories,
                    onCategoryClick = {
                        selectedCategory = it
                        showBottomSheet = true
                    }
                )
                is CategoriesUIState.Loading ->
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))

                is CategoriesUIState.Error -> Text(stringResource(R.string.error_loading_categories))
            }
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState,
        ) {
            AddCategoryForm(
                categoryToEdit = selectedCategory,
                onSaveCategory = { category ->
                    if (selectedCategory == null) {
                        viewModel.onAddCategory(category)
                    } else {
                        viewModel.onUpdateCategory(category)
                    }
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (!sheetState.isVisible) {
                            showBottomSheet = false
                        }
                    }
                },
            )
        }
    }
}

@Composable
fun CategoryGrid(
    categories: List<Category>,
    onCategoryClick: (Category) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(categories) { category ->
            CategoryCard(
                category = category,
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(category.color.toColorInt())),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
            )
            Text(text = category.name)
        }
    }
}

val defaultColors = listOf(
    Color(0xFFBB86FC), // Light Purple
    Color(0xFF03DAC6), // Teal
    Color(0xFF3700B3), // Deep Purple
    Color(0xFF009688), // Greenish Teal
    Color(0xFF1976D2), // Medium Blue
    Color(0xFF64B5F6), // Light Blue
    Color(0xFF9575CD), // Lighter Purple
    Color(0xFF4DB6AC), // Lighter Teal
)

fun Color.toHexString(): String {
    return String.format("#%06X", (0xFFFFFF and this.toArgb()))
}

@Composable
fun AddCategoryForm(
    categoryToEdit: Category?,
    onSaveCategory: (Category) -> Unit
) {
    val initialName = categoryToEdit?.name ?: ""
    val initialColor = categoryToEdit?.color?.let { Color(it.toColorInt()) } ?: defaultColors.first()

    var name by remember { mutableStateOf(TextFieldValue(initialName)) }
    var selectedColor by remember { mutableStateOf(initialColor) }
    val isButtonEnabled = name.text.isNotBlank()

    val title = if (categoryToEdit == null) {
        stringResource(R.string.add_new_category)
    } else {
        stringResource(R.string.edit_category)
    }

    val buttonText = if (categoryToEdit == null) {
        stringResource(R.string.add)
    } else {
        stringResource(R.string.update)
    }

    Column(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.category_name)) },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(stringResource(R.string.select_a_color), style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 8.dp),
        ) {
            items(defaultColors) { color ->
                ColorPickerItem(
                    color = color,
                    isSelected = color == selectedColor,
                    onClick = { selectedColor = color },
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val categoryId = categoryToEdit?.id ?: name.text.lowercase()
                val category =
                    Category(
                        id = categoryId,
                        name = name.text,
                        color = selectedColor.toHexString(),
                    )
                onSaveCategory(category)
            },
            enabled = isButtonEnabled,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(buttonText)
        }
    }
}

@Composable
fun ColorPickerItem(
    color: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color)
            .clickable(onClick = onClick)
            .border(
                width = 2.dp,
                color = if (isSelected) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                shape = CircleShape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = stringResource(R.string.selected),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@ThemePreviews
@Composable
fun CategoriesScreenPreview() {
    val mockCategories =
        listOf(
            Category(id = "1", name = "Action", color = "#FF0000"),
            Category(id = "2", name = "Comedy", color = "#00FF00"),
            Category(id = "3", name = "Horror", color = "#0000FF"),
            Category(id = "4", name = "Sci-Fi", color = "#FFFF00"),
        )
    CategoryGrid(categories = mockCategories, onCategoryClick = {})
}
