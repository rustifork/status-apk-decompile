package com.bytedance.sdk.openadsdk.tV;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public static String IlO() {
        return "CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0 , channel INTEGER default 0)";
    }

    public static String MY() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }
}
