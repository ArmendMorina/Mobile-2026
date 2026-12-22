package com.example.ushtrimi_2.home.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import application.ContactsApp
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class ContactsViewModel(
    app: ContactsApp
) : ViewModel() {

    private val contactsRepo = ContactsRepo(app.appDatabase.databaseDao())

    val contactsState = MutableStateFlow(ContactsUiState())

    private var loadJob: Job? = null

    private fun loadContacts() {
        // Vetëm një collect aktiv
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            contactsState.value = contactsState.value.copy(isLoading = true)
            contactsRepo.getContacts()
                .catch { e ->
                    contactsState.value = ContactsUiState(
                        isLoading = false,
                        error = e.localizedMessage
                            ?: "Something went wrong while getting contacts......"
                    )
                }
                .collect { contacts ->
                    contactsState.value = contactsState.value.copy(
                        isLoading = false,
                        data = contacts,
                        error = ""
                    )
                }
        }
    }

    private fun addContact(action: ContactsAddAction) {
        // Mos e ruaj dy herë nëse klikohet Save përsëri
        if (contactsState.value.isLoading == true) return

        viewModelScope.launch {
            contactsState.value = contactsState.value.copy(isLoading = true, error = "")
            try {
                contactsRepo.createNewContact(action.newContact.toDTO())
                contactsState.value = contactsState.value.copy(isLoading = false, isSaved = true)
            } catch (e: Exception) {
                contactsState.value = contactsState.value.copy(
                    isLoading = false,
                    error = e.localizedMessage ?: "Contact could not be saved"
                )
            }
        }
    }

    fun onAction(action: ContactsUiAction) {
        when (action) {
            is ContactsLoadAction -> loadContacts()
            is ContactsRetryAction -> loadContacts()
            is ContactsAddAction -> addContact(action)
        }
    }

    companion object {
        // ViewModel ka parametër, ndaj i tregojmë Android-it si ta krijojë
        val Factory = viewModelFactory {
            initializer { ContactsViewModel(this[APPLICATION_KEY] as ContactsApp) }
        }
    }
}

data class ContactsUiState(
    val isLoading: Boolean? = null,
    val data: List<ContactsUIModel> = emptyList(),
    val error: String? = null,
    val isSaved: Boolean = false
)

interface ContactsUiAction

class ContactsLoadAction : ContactsUiAction
class ContactsRetryAction : ContactsUiAction
class ContactsAddAction(val newContact: ContactsUIModel) : ContactsUiAction
