package com.example.ushtrimi_2.home.contacts

import com.example.ushtrimi_2.R
import database.ContactsDao
import database.ContactsTable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

private val avatars = mapOf(
    "avatar_1" to R.drawable.avatar_1, "avatar_2" to R.drawable.avatar_2,
    "avatar_3" to R.drawable.avatar_3, "avatar_4" to R.drawable.avatar_4,
    "avatar_5" to R.drawable.avatar_5, "avatar_6" to R.drawable.avatar_6,
    "avatar_7" to R.drawable.avatar_7, "avatar_8" to R.drawable.avatar_8,
    "avatar_9" to R.drawable.avatar_9, "avatar_10" to R.drawable.avatar_10,
    "avatar_11" to R.drawable.avatar_11, "avatar_12" to R.drawable.avatar_12
)

class ContactsRepo(
    val contactsDao: ContactsDao) {

    // Room kthen Flow: lista përditësohet vetë kur shtohet një kontakt
    fun getContacts(): Flow<List<ContactsUIModel>> =
        contactsDao.getAllContacts()
            .map { rows -> rows.map { it.toUIModel() } }

    suspend fun createNewContact(newContact: CreateContactDTO) {
        contactsDao.insertNewContact(
            ContactsTable(
                firstName = newContact.firstName,
                lastName = newContact.lastName,
                email = newContact.email,
                id = UUID.randomUUID().toString(),
                dateCreated = System.currentTimeMillis().toString(),
                avatarName = newContact.avatarName
            )
        )
    }

    private fun ContactsTable.toUIModel() = ContactsUIModel(
        firstName = firstName,
        lastName = lastName,
        email = email,
        id = id,
        avatarId = avatars[avatarName] ?: R.drawable.avatar_1
    )
}

data class ContactsUIModel(
    val firstName: String,
    val lastName: String,
    val email: String,
    val id: String = "", // kontakti i ri nuk ka ende id
    val avatarId: Int = avatars.values.random()
)

data class CreateContactDTO(
    val firstName: String,
    val lastName: String,
    val email: String,
    val avatarName: String
)

// Extension function: e kthen modelin e UI-së në DTO
fun ContactsUIModel.toDTO() = CreateContactDTO(
    firstName = firstName.trim(),
    lastName = lastName.trim(),
    email = email.trim(),
    avatarName = avatars.entries.first { it.value == avatarId }.key
)
