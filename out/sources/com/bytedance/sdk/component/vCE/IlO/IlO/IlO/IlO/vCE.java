package com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO;

import android.content.Context;
import com.bytedance.sdk.component.vCE.IlO.lEW;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends Bc {
    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.Bc
    public byte EO() {
        return (byte) 3;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.Bc
    public byte IlO() {
        return (byte) 1;
    }

    public vCE(Context context, com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        super(context, ilO);
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.Bc, com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.EO
    public String MY() {
        return lEW.Bc().tV().Cc();
    }

    public static String IlO(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
