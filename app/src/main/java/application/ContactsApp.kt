package application

import android.app.Application
import android.util.Log
import androidx.room.Room
import database.AppDatabase
import database.ContactsTable
import kotlin.getValue

class ContactsApp : Application() {

    val appDatabase by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "Contacts.dp"
        ).build()
    }
    private val TAG = "ContactsApp"
    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Application instance created.....")
    }
}