package com.bytedance.sdk.component.vCE.IlO.IlO.IlO;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements com.bytedance.sdk.component.vCE.IlO.IlO.Cc {
    public static final Cc IlO = new Cc();
    private volatile SQLiteDatabase MY;

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public String EO() {
        return null;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public String vCE() {
        return null;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public SQLiteDatabase IlO(Context context) {
        if (this.MY == null) {
            synchronized (this) {
                if (this.MY == null) {
                    this.MY = new tV(context).getWritableDatabase();
                }
            }
        }
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public String IlO() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public String MY() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public String tV() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.Cc
    public String Cc() {
        return "logstatsbatch";
    }
}
