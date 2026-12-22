package com.example.ushtrimi_2.home.contacts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ushtrimi_2.R
import com.example.ushtrimi_2.reusableCoomposable.ReusableInputFiled

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddContactScreen(
    contactsViewModel: ContactsViewModel = viewModel(factory = ContactsViewModel.Factory),
    onBack: () -> Unit
) {
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }

    val state by contactsViewModel.contactsState.collectAsStateWithLifecycle()

    // Kthehu mbrapa vetëm pasi kontakti të jetë ruajtur
    LaunchedEffect(state.isSaved) {
        if (state.isSaved) onBack()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add contact") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ReusableInputFiled(value = firstName, event = { firstName = it }, label = "First name")
            ReusableInputFiled(value = lastName, event = { lastName = it }, label = "Last name")
            ReusableInputFiled(
                value = email,
                event = { email = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                label = "Email"
            )

            if (!state.error.isNullOrEmpty()) {
                Text(text = state.error.orEmpty())
            }

            Button(
                onClick = {
                    val newContact = ContactsUIModel(
                        firstName = firstName,
                        lastName = lastName,
                        email = email
                    )
                    contactsViewModel.onAction(ContactsAddAction(newContact))
                },
                enabled = firstName.isNotBlank() && lastName.isNotBlank() &&
                        email.isNotBlank() && state.isLoading != true,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}
