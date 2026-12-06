package com.bytedance.sdk.openadsdk.tV;

/* JADX INFO: loaded from: classes9.dex */
public class zPa extends tV {
    public static String EO() {
        return "CREATE TABLE IF NOT EXISTS adevent_applog (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0, channel INTEGER default 0)";
    }
}
