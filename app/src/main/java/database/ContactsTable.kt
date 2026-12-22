package database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class ContactsTable(
    @ColumnInfo(name = "first_name")
    val firstName: String,
    @ColumnInfo(name = "last_name")
    val lastName: String,

    @ColumnInfo(name = "email")
    val email: String,
    @PrimaryKey
    val id: String,

    val dateCreated: String,


    val avatarName: String
)


/*
data class ContactsUIModel(
    val firstName: String,
    val lastName: String,
    val email: String,
    val id: String,
    val avatarId: Int
)*/
