package com.bytedance.sdk.openadsdk.tV;

/* JADX INFO: loaded from: classes9.dex */
public class bWL {
    public static String IlO() {
        return "CREATE TABLE IF NOT EXISTS logstats (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , encrypt INTEGER default 0 , retry INTEGER default 0)";
    }

    public static String MY() {
        return "ALTER TABLE logstats ADD COLUMN encrypt INTEGER default 0";
    }
}
