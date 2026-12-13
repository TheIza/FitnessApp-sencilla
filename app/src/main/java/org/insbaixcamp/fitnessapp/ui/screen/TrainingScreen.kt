package org.insbaixcamp.fitnessapp.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.insbaixcamp.fitnessapp.ui.component.ExerciseItem
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.insbaixcamp.fitnessapp.ui.vm.TrainingViewModel

@Composable
fun TrainingScreen (
    viewModel: TrainingViewModel = viewModel()) {
    val exercises = viewModel.exercises
    val isLoading = viewModel.isLoading
    val error = viewModel.error
    val cercar = viewModel.searchQuery

    val listState = rememberLazyListState()
    val nearEnd by remember {
        derivedStateOf {
            val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            lastVisible >= 0 && lastVisible >= listState.layoutInfo.totalItemsCount - 3
        }
    }

    LaunchedEffect(nearEnd, exercises.size, isLoading, viewModel.hasNextPage, error, cercar) {
        if (nearEnd && !isLoading && error == null && cercar.isBlank()) {
            viewModel.loadMore()
        }
    }

    Column(Modifier.fillMaxWidth()) {

        OutlinedTextField(
            value = cercar,
            onValueChange = viewModel::findExercises,
            label = { Text("Cercar") },
            modifier = Modifier.fillMaxWidth()
                .padding(top= 16.dp,bottom = 8.dp, start= 16.dp, end= 16.dp)
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise -> ExerciseItem(exercise)
            }
            if (isLoading) {
                item { CircularProgressIndicator(modifier = Modifier.padding(16.dp)) }
            }
            if (error != null) {
                item {
                    Column(Modifier.padding(16.dp)) {
                        Text(error)
                        Button(onClick = viewModel::retry) { Text("Tornar a intentar") }
                    }
                }
            }
        }

    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun TrainingScreenPreview() {

    FitnessAppTheme {
        TrainingScreen(TrainingViewModel())
    }
}