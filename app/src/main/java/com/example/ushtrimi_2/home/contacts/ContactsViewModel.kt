package com.example.ushtrimi_2.home.contacts

import androidx.lifecycle.ViewModel

class ContactsViewModel : ViewModel() {

    private var contactList = emptyList<ContactsUIModel>()

    private val contactsRepo = ContactsRepo()

    fun loadContacts(): List<ContactsUIModel>{
        if (contactList.isEmpty()){
            contactList = contactsRepo.getContacts()
        }
        return  contactList
    }
}