package com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO;

import android.content.Context;
import com.bytedance.sdk.component.vCE.IlO.lEW;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends IlO {
    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.IlO
    public byte EO() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.IlO
    public byte tV() {
        return (byte) 0;
    }

    public tV(Context context, com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        super(context, ilO);
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.IlO, com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.EO
    public String MY() {
        com.bytedance.sdk.component.vCE.IlO.IlO.Cc ccTV = lEW.Bc().tV();
        if (ccTV != null) {
            return ccTV.IlO();
        }
        return null;
    }

    public static String EO(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
