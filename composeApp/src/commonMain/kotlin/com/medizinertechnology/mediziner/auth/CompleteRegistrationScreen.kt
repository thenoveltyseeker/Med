package com.medizinertechnology.mediziner.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.medizinertechnology.mediziner.network.data.PracticeRepoImpl
import com.medizinertechnology.mediziner.network.data.PracticeRepository
import com.medizinertechnology.mediziner.atoms.components.PrimaryButton
import com.medizinertechnology.mediziner.atoms.theme.headerColor
import com.medizinertechnology.mediziner.atoms.theme.textInputLabelDefault
import com.medizinertechnology.mediziner.atoms.theme.textSecondary
import kotlinx.coroutines.launch
import mediziner.composeapp.generated.resources.Res
import mediziner.composeapp.generated.resources.mediziner_logo_small
import org.jetbrains.compose.resources.painterResource

@Composable
fun CompleteRegistrationScreen(
    viewModel: CompleteRegistrationViewModel = viewModel { CompleteRegistrationViewModel() }
) {

    val scrollState = rememberScrollState()
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxWidth(fraction = 0.5f)
                .padding(16.dp)
                .verticalScroll(state = scrollState, enabled = true),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val practiceName = remember {
                mutableStateOf("")
            }
            val practiceSpeciality = remember {
                mutableStateOf("")
            }
            val country = remember {
                mutableStateOf("")
            }
            val city = remember {
                mutableStateOf("")
            }


            Image(
                painterResource(Res.drawable.mediziner_logo_small),
                contentDescription = null,
            )

            Text(
                text = "Congratulations John",
                fontSize = 24.sp,
                fontWeight = FontWeight.W700,
                color = headerColor,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "You’re one step away from completing Registration",
                fontSize = 14.sp,
                color = textSecondary,
                fontWeight = FontWeight.W400
            )

            OutlinedTextField(
                value = practiceName.value,
                onValueChange = { practiceName.value = it },
                colors = OutlinedTextFieldDefaults.colors(unfocusedLabelColor = textInputLabelDefault),
                label = { Text("Practice Name") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(
                    onNext = {/* localFocusManager.moveFocus(FocusDirection.Down)*/ }
                ),
                isError = false,
            )
            OutlinedTextField(
                value = practiceSpeciality.value,
                onValueChange = {},
                colors = OutlinedTextFieldDefaults.colors(unfocusedLabelColor = textInputLabelDefault),
                label = { Text("Practice Speciality") },
                modifier = Modifier.fillMaxWidth().clickable {
                    viewModel.onIntention(
                        CompleteRegistrationIntention.SpecialityClickEvent
                    )
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(
                    onNext = {/* localFocusManager.moveFocus(FocusDirection.Down)*/ }
                ),
                isError = false,
            )
            OutlinedTextField(
                value = country.value,
                onValueChange = {},
                colors = OutlinedTextFieldDefaults.colors(unfocusedLabelColor = textInputLabelDefault),
                label = { Text("Country") },
                modifier = Modifier.fillMaxWidth().clickable {
                    viewModel.onIntention(
                        CompleteRegistrationIntention.CountryClickEvent
                    )
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(
                    onNext = {/* localFocusManager.moveFocus(FocusDirection.Down)*/ }
                ),
                enabled = false,
                isError = false,
            )
            OutlinedTextField(
                value = city.value,
                onValueChange = {},
                colors = OutlinedTextFieldDefaults.colors(unfocusedLabelColor = textInputLabelDefault),
                label = { Text("City") },
                modifier = Modifier.fillMaxWidth().clickable {
                    if (country.value.isNotEmpty()) {
                        viewModel.onIntention(
                            CompleteRegistrationIntention.CityClickEvent(country.value)
                        )
                    }
                },
                enabled = false,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(
                    onNext = {/* localFocusManager.moveFocus(FocusDirection.Down)*/ }
                ),
                isError = false,
            )

            PrimaryButton({}, label = "Continue")
        }
    }

}

class CompleteRegistrationViewModel(
    private val practiceRepository: PracticeRepository = PracticeRepoImpl()
) : ViewModel() {

    fun onIntention(event: CompleteRegistrationIntention) {
        when (event) {
            is CompleteRegistrationIntention.CityClickEvent -> {
                viewModelScope.launch {
//                    practiceRepository.getCityList(event.country)
                }
            }

            CompleteRegistrationIntention.CountryClickEvent -> {
                viewModelScope.launch {
                    val result = practiceRepository.getCountryList()
                    println(result.getOrNull())
                }
            }

            CompleteRegistrationIntention.SpecialityClickEvent -> {}
        }
    }

}

sealed interface CompleteRegistrationIntention {
    data object CountryClickEvent : CompleteRegistrationIntention
    data class CityClickEvent(val country: String) : CompleteRegistrationIntention
    data object SpecialityClickEvent : CompleteRegistrationIntention
}