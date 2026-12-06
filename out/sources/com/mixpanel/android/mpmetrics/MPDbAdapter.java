package com.mixpanel.android.mpmetrics;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.mixpanel.android.util.MPLog;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.io.File;
import java.io.FilenameFilter;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
class MPDbAdapter {
    public static final int AUTOMATIC_DATA_COLUMN_INDEX = 3;
    public static final int CREATED_AT_COLUMN_INDEX = 2;
    private static final String DATABASE_NAME = "mixpanel";
    private static final int DATABASE_VERSION = 7;
    public static final int DATA_COLUMN_INDEX = 1;
    public static final int DB_OUT_OF_MEMORY_ERROR = -2;
    public static final int DB_UNDEFINED_CODE = -3;
    public static final int DB_UPDATE_ERROR = -1;
    public static final int ID_COLUMN_INDEX = 0;
    public static final String KEY_AUTOMATIC_DATA = "automatic_data";
    public static final String KEY_CREATED_AT = "created_at";
    public static final String KEY_DATA = "data";
    public static final String KEY_TOKEN = "token";
    private static final String LOGTAG = "MixpanelAPI.Database";
    private static final int MAX_DB_VERSION = 7;
    private static final int MIN_DB_VERSION = 4;
    public static final int TOKEN_COLUMN_INDEX = 4;
    private final MPDatabaseHelper mDb;
    private static final Map<String, MPDbAdapter> sInstances = new HashMap();
    private static final String CREATE_EVENTS_TABLE = "CREATE TABLE " + Table.EVENTS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String CREATE_PEOPLE_TABLE = "CREATE TABLE " + Table.PEOPLE.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String CREATE_GROUPS_TABLE = "CREATE TABLE " + Table.GROUPS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String CREATE_ANONYMOUS_PEOPLE_TABLE = "CREATE TABLE " + Table.ANONYMOUS_PEOPLE.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String EVENTS_TIME_INDEX = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.EVENTS.getName() + " (created_at);";
    private static final String PEOPLE_TIME_INDEX = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.PEOPLE.getName() + " (created_at);";
    private static final String GROUPS_TIME_INDEX = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.GROUPS.getName() + " (created_at);";
    private static final String ANONYMOUS_PEOPLE_TIME_INDEX = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.ANONYMOUS_PEOPLE.getName() + " (created_at);";

    public enum Table {
        EVENTS("events"),
        PEOPLE("people"),
        ANONYMOUS_PEOPLE("anonymous_people"),
        GROUPS("groups");

        private final String mTableName;

        Table(String str) {
            this.mTableName = str;
        }

        public String getName() {
            return this.mTableName;
        }
    }

    private static class MPDatabaseHelper extends SQLiteOpenHelper {
        private final MPConfig mConfig;
        private final Context mContext;
        private final File mDatabaseFile;
        private final boolean mIsNewDatabase;

        MPDatabaseHelper(Context context, String str, MPConfig mPConfig) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 7);
            this.mDatabaseFile = context.getDatabasePath(str);
            this.mIsNewDatabase = !r4.exists();
            this.mConfig = mPConfig;
            this.mContext = context;
        }

        public boolean isNewDatabase() {
            return this.mIsNewDatabase;
        }

        public void deleteDatabase() {
            close();
            this.mDatabaseFile.delete();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            MPLog.v(MPDbAdapter.LOGTAG, "Creating a new Mixpanel events DB");
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_EVENTS_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_PEOPLE_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_GROUPS_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_ANONYMOUS_PEOPLE_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.EVENTS_TIME_INDEX);
            sQLiteDatabase.execSQL(MPDbAdapter.PEOPLE_TIME_INDEX);
            sQLiteDatabase.execSQL(MPDbAdapter.GROUPS_TIME_INDEX);
            sQLiteDatabase.execSQL(MPDbAdapter.ANONYMOUS_PEOPLE_TIME_INDEX);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            MPLog.v(MPDbAdapter.LOGTAG, "Upgrading app, replacing Mixpanel events DB");
            if (i >= 4 && i2 <= 7) {
                if (i == 4) {
                    migrateTableFrom4To5(sQLiteDatabase);
                    migrateTableFrom5To6(sQLiteDatabase);
                    migrateTableFrom6To7(sQLiteDatabase);
                }
                if (i == 5) {
                    migrateTableFrom5To6(sQLiteDatabase);
                    migrateTableFrom6To7(sQLiteDatabase);
                }
                if (i == 6) {
                    migrateTableFrom6To7(sQLiteDatabase);
                    return;
                }
                return;
            }
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.EVENTS.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.PEOPLE.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.GROUPS.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.ANONYMOUS_PEOPLE.getName());
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_EVENTS_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_PEOPLE_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_GROUPS_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_ANONYMOUS_PEOPLE_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.EVENTS_TIME_INDEX);
            sQLiteDatabase.execSQL(MPDbAdapter.PEOPLE_TIME_INDEX);
            sQLiteDatabase.execSQL(MPDbAdapter.GROUPS_TIME_INDEX);
            sQLiteDatabase.execSQL(MPDbAdapter.ANONYMOUS_PEOPLE_TIME_INDEX);
        }

        public boolean aboveMemThreshold() {
            if (this.mDatabaseFile.exists()) {
                return this.mDatabaseFile.length() > Math.max(this.mDatabaseFile.getUsableSpace(), (long) this.mConfig.getMinimumDatabaseLimit()) || this.mDatabaseFile.length() > ((long) this.mConfig.getMaximumDatabaseLimit());
            }
            return false;
        }

        private void migrateTableFrom4To5(SQLiteDatabase sQLiteDatabase) {
            int i;
            String string;
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.EVENTS.getName() + " ADD COLUMN automatic_data INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.PEOPLE.getName() + " ADD COLUMN automatic_data INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.EVENTS.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.PEOPLE.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + Table.EVENTS.getName(), null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    sQLiteDatabase.execSQL("UPDATE " + Table.EVENTS.getName() + " SET token = '" + new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1)).getJSONObject(DiagnosticsEntry.PROPERTIES_KEY).getString("token") + "' WHERE _id = " + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0));
                } catch (JSONException unused) {
                    sQLiteDatabase.delete(Table.EVENTS.getName(), "_id = 0", null);
                }
            }
            Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT * FROM " + Table.PEOPLE.getName(), null);
            while (cursorRawQuery2.moveToNext()) {
                try {
                    string = new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("data") >= 0 ? cursorRawQuery2.getColumnIndex("data") : 1)).getString("$token");
                    i = cursorRawQuery2.getInt(cursorRawQuery2.getColumnIndex("_id") >= 0 ? cursorRawQuery2.getColumnIndex("_id") : 0);
                } catch (JSONException unused2) {
                    i = 0;
                }
                try {
                    sQLiteDatabase.execSQL("UPDATE " + Table.PEOPLE.getName() + " SET token = '" + string + "' WHERE _id = " + i);
                } catch (JSONException unused3) {
                    sQLiteDatabase.delete(Table.PEOPLE.getName(), "_id = " + i, null);
                }
            }
        }

        private void migrateTableFrom5To6(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_GROUPS_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.GROUPS_TIME_INDEX);
        }

        private void migrateTableFrom6To7(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(MPDbAdapter.CREATE_ANONYMOUS_PEOPLE_TABLE);
            sQLiteDatabase.execSQL(MPDbAdapter.ANONYMOUS_PEOPLE_TIME_INDEX);
            File file = new File(this.mContext.getApplicationInfo().dataDir, "shared_prefs");
            if (file.exists() && file.isDirectory()) {
                for (String str : file.list(new FilenameFilter() { // from class: com.mixpanel.android.mpmetrics.MPDbAdapter.MPDatabaseHelper.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file2, String str2) {
                        return str2.startsWith("com.mixpanel.android.mpmetrics.MixpanelAPI_");
                    }
                })) {
                    SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(str.split("\\.xml")[0], 0);
                    String string = sharedPreferences.getString("waiting_array", null);
                    if (string != null) {
                        try {
                            JSONArray jSONArray = new JSONArray(string);
                            sQLiteDatabase.beginTransaction();
                            for (int i = 0; i < jSONArray.length(); i++) {
                                try {
                                    try {
                                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                                        String string2 = jSONObject.getString("$token");
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put("data", jSONObject.toString());
                                        contentValues.put(MPDbAdapter.KEY_CREATED_AT, Long.valueOf(System.currentTimeMillis()));
                                        contentValues.put(MPDbAdapter.KEY_AUTOMATIC_DATA, (Boolean) false);
                                        contentValues.put("token", string2);
                                        sQLiteDatabase.insert(Table.ANONYMOUS_PEOPLE.getName(), null, contentValues);
                                    } catch (JSONException unused) {
                                    }
                                } catch (Throwable th) {
                                    sQLiteDatabase.endTransaction();
                                    throw th;
                                }
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteDatabase.endTransaction();
                        } catch (JSONException unused2) {
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.remove("waiting_array");
                        editorEdit.apply();
                    }
                }
            }
        }
    }

    public MPDbAdapter(Context context, MPConfig mPConfig) {
        this(context, getDbName(mPConfig.getInstanceName()), mPConfig);
    }

    private static String getDbName(String str) {
        return (str == null || str.trim().isEmpty()) ? DATABASE_NAME : "mixpanel_" + str;
    }

    public MPDbAdapter(Context context, String str, MPConfig mPConfig) {
        this.mDb = new MPDatabaseHelper(context, str, mPConfig);
    }

    public static MPDbAdapter getInstance(Context context, MPConfig mPConfig) {
        MPDbAdapter mPDbAdapter;
        Map<String, MPDbAdapter> map = sInstances;
        synchronized (map) {
            Context applicationContext = context.getApplicationContext();
            String instanceName = mPConfig.getInstanceName();
            if (!map.containsKey(instanceName)) {
                mPDbAdapter = new MPDbAdapter(applicationContext, mPConfig);
                map.put(instanceName, mPDbAdapter);
            } else {
                mPDbAdapter = map.get(instanceName);
            }
        }
        return mPDbAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e A[PHI: r1
      0x007e: PHI (r1v5 android.database.Cursor) = (r1v4 android.database.Cursor), (r1v7 android.database.Cursor) binds: [B:17:0x007c, B:27:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int addJSON(JSONObject jSONObject, String str, Table table) throws Throwable {
        Cursor cursorRawQuery;
        if (aboveMemThreshold()) {
            MPLog.e(LOGTAG, "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        String name = table.getName();
        Cursor cursor = null;
        cursor = null;
        ?? r1 = 0;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.mDb.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data", jSONObject.toString());
                    contentValues.put(KEY_CREATED_AT, Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("token", str);
                    writableDatabase.insert(name, null, contentValues);
                    cursorRawQuery = writableDatabase.rawQuery("SELECT COUNT(*) FROM " + name + " WHERE token='" + str + "'", null);
                    try {
                        cursorRawQuery.moveToFirst();
                        int i = cursorRawQuery.getInt(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        this.mDb.close();
                        return i;
                    } catch (SQLiteException unused) {
                        MPLog.e(LOGTAG, "Could not add Mixpanel data to table");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            cursor = cursorRawQuery;
                        }
                        this.mDb.deleteDatabase();
                        if (cursor != null) {
                            cursor.close();
                        }
                        this.mDb.close();
                        return -1;
                    } catch (OutOfMemoryError unused2) {
                        cursor = cursorRawQuery;
                        MPLog.e(LOGTAG, "Out of memory when adding Mixpanel data to table");
                        if (cursor != null) {
                        }
                        this.mDb.close();
                        return -1;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (r1 != 0) {
                        r1.close();
                    }
                    this.mDb.close();
                    throw th;
                }
            } catch (SQLiteException unused3) {
                cursorRawQuery = null;
            } catch (OutOfMemoryError unused4) {
            }
        } catch (Throwable th2) {
            th = th2;
            r1 = jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7 */
    int pushAnonymousUpdatesToPeopleDb(String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase writableDatabase;
        if (aboveMemThreshold()) {
            MPLog.e(LOGTAG, "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        ?? r7 = 0;
        r7 = 0;
        int i = -1;
        try {
        } catch (Throwable th) {
            th = th;
            r7 = str;
        }
        try {
            try {
                writableDatabase = this.mDb.getWritableDatabase();
                cursorRawQuery = writableDatabase.rawQuery(new StringBuffer("SELECT * FROM " + Table.ANONYMOUS_PEOPLE.getName() + " WHERE token = '" + str + "'").toString(), null);
            } catch (SQLiteException e) {
                e = e;
                cursorRawQuery = null;
            }
            try {
                writableDatabase.beginTransaction();
                while (cursorRawQuery.moveToNext()) {
                    try {
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(KEY_CREATED_AT, Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(KEY_CREATED_AT) >= 0 ? cursorRawQuery.getColumnIndex(KEY_CREATED_AT) : 2)));
                            contentValues.put(KEY_AUTOMATIC_DATA, Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(KEY_AUTOMATIC_DATA) >= 0 ? cursorRawQuery.getColumnIndex(KEY_AUTOMATIC_DATA) : 3)));
                            contentValues.put("token", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("token") >= 0 ? cursorRawQuery.getColumnIndex("token") : 4));
                            JSONObject jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1));
                            jSONObject.put("$distinct_id", str2);
                            contentValues.put("data", jSONObject.toString());
                            writableDatabase.insert(Table.PEOPLE.getName(), null, contentValues);
                            writableDatabase.delete(Table.ANONYMOUS_PEOPLE.getName(), "_id = " + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0), null);
                            i++;
                        } catch (JSONException unused) {
                        }
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                writableDatabase.setTransactionSuccessful();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (SQLiteException e2) {
                e = e2;
                MPLog.e(LOGTAG, "Could not push anonymous updates records from " + Table.ANONYMOUS_PEOPLE.getName() + ". Re-initializing database.", e);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                } else {
                    r7 = cursorRawQuery;
                }
                this.mDb.deleteDatabase();
                if (r7 != 0) {
                    r7.close();
                }
            }
            this.mDb.close();
            return i;
        } catch (Throwable th2) {
            th = th2;
            if (r7 != 0) {
                r7.close();
            }
            this.mDb.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    int rewriteEventDataWithProperties(Map<String, String> map, String str) throws Throwable {
        Cursor cursorRawQuery;
        int i;
        if (aboveMemThreshold()) {
            MPLog.e(LOGTAG, "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        int i2 = 0;
        ?? r8 = 0;
        r8 = 0;
        Cursor cursor = null;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.mDb.getWritableDatabase();
                    cursorRawQuery = writableDatabase.rawQuery(new StringBuffer("SELECT * FROM " + Table.EVENTS.getName() + " WHERE token = '" + str + "'").toString(), null);
                    try {
                        writableDatabase.beginTransaction();
                        i = 0;
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                try {
                                    try {
                                        ContentValues contentValues = new ContentValues();
                                        JSONObject jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1));
                                        JSONObject jSONObject2 = jSONObject.getJSONObject(DiagnosticsEntry.PROPERTIES_KEY);
                                        for (Map.Entry<String, String> entry : map.entrySet()) {
                                            jSONObject2.put(entry.getKey(), entry.getValue());
                                        }
                                        jSONObject.put(DiagnosticsEntry.PROPERTIES_KEY, jSONObject2);
                                        contentValues.put("data", jSONObject.toString());
                                        writableDatabase.update(Table.EVENTS.getName(), contentValues, "_id = " + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0), null);
                                        i++;
                                    } catch (JSONException unused) {
                                    }
                                } catch (SQLiteException e) {
                                    e = e;
                                    i2 = i;
                                    MPLog.e(LOGTAG, "Could not re-write events history. Re-initializing database.", e);
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    } else {
                                        cursor = cursorRawQuery;
                                    }
                                    this.mDb.deleteDatabase();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    this.mDb.close();
                                    i = i2;
                                    r8 = cursor;
                                }
                            } finally {
                                writableDatabase.endTransaction();
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        this.mDb.close();
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (r8 != 0) {
                        r8.close();
                    }
                    this.mDb.close();
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorRawQuery = null;
            }
            return i;
        } catch (Throwable th2) {
            th = th2;
            r8 = " WHERE token = '";
        }
    }

    public void cleanupEvents(String str, Table table, String str2) {
        String name = table.getName();
        try {
            try {
                try {
                    this.mDb.getWritableDatabase().delete(name, new StringBuffer("_id <= " + str + " AND token = '" + str2 + "'").toString(), null);
                } catch (SQLiteException e) {
                    MPLog.e(LOGTAG, "Could not clean sent Mixpanel records from " + name + ". Re-initializing database.", e);
                    this.mDb.deleteDatabase();
                }
            } catch (Exception e2) {
                MPLog.e(LOGTAG, "Unknown exception. Could not clean sent Mixpanel records from " + name + ".Re-initializing database.", e2);
                this.mDb.deleteDatabase();
            }
        } finally {
            this.mDb.close();
        }
    }

    public void cleanupEvents(long j, Table table) {
        String name = table.getName();
        try {
            try {
                this.mDb.getWritableDatabase().delete(name, "created_at <= " + j, null);
            } catch (SQLiteException e) {
                MPLog.e(LOGTAG, "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e);
                this.mDb.deleteDatabase();
            }
        } finally {
            this.mDb.close();
        }
    }

    public void cleanupAllEvents(Table table, String str) {
        String name = table.getName();
        try {
            try {
                this.mDb.getWritableDatabase().delete(name, "token = '" + str + "'", null);
            } catch (SQLiteException e) {
                MPLog.e(LOGTAG, "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e);
                this.mDb.deleteDatabase();
            }
        } finally {
            this.mDb.close();
        }
    }

    public void deleteDB() {
        this.mDb.deleteDatabase();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] generateDataString(Table table, String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        Object objValueOf;
        String string;
        String string2;
        StringBuffer stringBuffer;
        String name = table.getName();
        SQLiteDatabase readableDatabase = this.mDb.getReadableDatabase();
        Cursor cursor = null;
        try {
            StringBuffer stringBuffer2 = new StringBuffer("SELECT * FROM " + name + " WHERE token = '" + str + "' ");
            stringBuffer = new StringBuffer("SELECT COUNT(*) FROM " + name + " WHERE token = '" + str + "' ");
            stringBuffer2.append("ORDER BY created_at ASC LIMIT " + Integer.toString(this.mDb.mConfig.getFlushBatchSize()));
            cursorRawQuery2 = readableDatabase.rawQuery(stringBuffer2.toString(), null);
        } catch (SQLiteException e) {
            e = e;
            cursorRawQuery2 = null;
            cursorRawQuery = null;
        } catch (Throwable th) {
            th = th;
            cursorRawQuery = null;
            this.mDb.close();
            if (cursor != null) {
            }
            if (cursorRawQuery != null) {
            }
            throw th;
        }
        try {
            cursorRawQuery = readableDatabase.rawQuery(stringBuffer.toString(), null);
            try {
                try {
                    cursorRawQuery.moveToFirst();
                    objValueOf = String.valueOf(cursorRawQuery.getInt(0));
                    try {
                        JSONArray jSONArray = new JSONArray();
                        string2 = null;
                        while (cursorRawQuery2.moveToNext()) {
                            if (cursorRawQuery2.isLast()) {
                                string2 = cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("_id") >= 0 ? cursorRawQuery2.getColumnIndex("_id") : 0);
                            }
                            try {
                                jSONArray.put(new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("data") >= 0 ? cursorRawQuery2.getColumnIndex("data") : 1)));
                            } catch (JSONException unused) {
                            }
                        }
                        string = jSONArray.length() > 0 ? jSONArray.toString() : null;
                        this.mDb.close();
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        MPLog.e(LOGTAG, "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
                        this.mDb.close();
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        string = null;
                        string2 = null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    objValueOf = null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorRawQuery2;
                this.mDb.close();
                if (cursor != null) {
                    cursor.close();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorRawQuery = null;
            objValueOf = cursorRawQuery;
            MPLog.e(LOGTAG, "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
            this.mDb.close();
            if (cursorRawQuery2 != null) {
            }
            if (cursorRawQuery != null) {
            }
            string = null;
            string2 = null;
            if (string2 != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            cursor = cursorRawQuery2;
            this.mDb.close();
            if (cursor != null) {
            }
            if (cursorRawQuery != null) {
            }
            throw th;
        }
        if (string2 != null || string == null) {
            return null;
        }
        return new String[]{string2, string, objValueOf};
    }

    public boolean isNewDatabase() {
        return this.mDb.isNewDatabase();
    }

    protected boolean aboveMemThreshold() {
        return this.mDb.aboveMemThreshold();
    }
}
