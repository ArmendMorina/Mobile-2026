package database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactsDao {

    @Insert
    suspend fun insertNewContact(newContact: ContactsTable)

    @Update
    suspend fun updateContact(newContact: ContactsTable)


    @Query("DELETE FROM contacts WHERE id = :contactId")
    suspend fun deleteContactById(contactId: String)

    @Query("SELECT * FROM contacts ORDER by dateCreated DESC")
    fun getAllContacts(): Flow<List<ContactsTable>>
}