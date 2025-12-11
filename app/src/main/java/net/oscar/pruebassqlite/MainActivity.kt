package net.oscar.pruebassqlite

import android.content.ContentValues
import android.os.Bundle
import android.provider.BaseColumns
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import net.oscar.pruebassqlite.datos.FeedReaderContract
import net.oscar.pruebassqlite.datos.SQLiteController
import net.oscar.pruebassqlite.ui.theme.PruebasSQLiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val tagLog = "Logeador"
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebasSQLiteTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        val bdHelp = SQLiteController(application.applicationContext)
        val dbWriter = bdHelp.writableDatabase
        val values = mapOf(FeedReaderContract.FeedEntry.COLUMN_NAME_TITLE to "Mi titulo",
            FeedReaderContract.FeedEntry.COLUMN_NAME_SUBTITLE to "strange")
        val values1 = ContentValues()
        for (v in values.entries) {
            values1.put(v.key,v.value)
        }
        val newRow = dbWriter.insert(FeedReaderContract.FeedEntry.TABLE_NAME,null,values1);
        print("$newRow")
        val dbReader = bdHelp.readableDatabase
        val projection = arrayOf(BaseColumns._ID, FeedReaderContract.FeedEntry.COLUMN_NAME_TITLE,
            FeedReaderContract.FeedEntry.COLUMN_NAME_SUBTITLE)
        val seleccion = "${FeedReaderContract.FeedEntry.COLUMN_NAME_TITLE} = ?"
        val selArgs = arrayOf("Mi titulo")
        val cursor = dbReader.query(FeedReaderContract.FeedEntry.TABLE_NAME,projection,seleccion,selArgs,null,null,null)
        val itemsID = mutableListOf<Long>()
        with(cursor) {
            while (moveToNext()) {
                val itemID = getLong(getColumnIndexOrThrow(BaseColumns._ID))
                Log.d(tagLog,itemID.toString())
                itemsID.add(itemID)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PruebasSQLiteTheme {
        Greeting("Android")
    }
}