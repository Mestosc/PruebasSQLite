package net.oscar.pruebassqlite.datos

import android.provider.BaseColumns

object ContratoBDQuery {
    val CREATE_QUERY = "CREATE TABLE ${FeedReaderContract.FeedEntry.TABLE_NAME} (" +
                "${BaseColumns._ID} INTEGER PRIMARY KEY," +
                "${FeedReaderContract.FeedEntry.COLUMN_NAME_TITLE} TEXT," +
                "${FeedReaderContract.FeedEntry.COLUMN_NAME_SUBTITLE} TEXT)"
    val SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS ${FeedReaderContract.FeedEntry.TABLE_NAME}"
}
