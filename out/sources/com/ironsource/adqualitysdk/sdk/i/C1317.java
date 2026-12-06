package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1317 implements InterfaceC0772 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f3998;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String[] f3997 = {StringFog.decrypt("yfvkiV0jovza5ubfSWS3/87m5s5U\n", "qpSJpzBK1pE=\n"), StringFog.decrypt("KxJgVd+LMY4nC2wV3p47hToQIwvZjS6OLRBiD98=\n", "SH0Ne7rsXvw=\n"), StringFog.decrypt("nzo1IefrsPCJLCBg/v0=\n", "8EhSD5eZ34g=\n"), StringFog.decrypt("WCfXPGJjXEJSPNtrIG5eT0s81X1ibUNP\n", "O0i6Eg4GKjs=\n"), StringFog.decrypt("U1snIUWJlBBORjAhQY2YB19IMm5U\n", "PClADzbo+nQ=\n")};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String[] f3996 = {StringFog.decrypt("5q1eOHJGZmnjphQ4ck10afq4Hzl4QD4u7LsEK3FIdTU=\n", "gshwSh0kEEc=\n"), StringFog.decrypt("Kox6vHGth6IzjCevdA==\n", "Q+NUyhCD4to=\n"), StringFog.decrypt("5kynp6RB6nD+B+yosQ==\n", "iymJ0MEomRg=\n"), StringFog.decrypt("eaQlJOHFWsRlsyYk4NdEynGzMA==\n", "FtZCCo22Kqs=\n"), StringFog.decrypt("JCAUxaSFibcuJFeYooaPsTUuDY4=\n", "R09569fk/MU=\n")};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String[] f3995 = {StringFog.decrypt("V1FE1uI5c41bVkeP43huhlNXWpM=\n", "ND4p+JZWA+c=\n"), StringFog.decrypt("n8AyzAfsXiqc3G7KQf5CNJ/Hb9o=\n", "+rUcr2+NN0Q=\n"), StringFog.decrypt("keksa7Mahy+a7yohrQGGPdz1NDW9B4cvl/Q=\n", "8oZBRdh18lw=\n"), StringFog.decrypt("T8gC0VojhU1ZwQCKGi2YQV7IBpsaP4M=\n", "LKdv/zRM9iU=\n"), StringFog.decrypt("dDITSiuc2e9zLR8WK42e7mItGxYqh9Xv\n", "F11+ZF/0sJ0=\n"), StringFog.decrypt("dUvxTV7iiHl5U/kQCfSR\n", "FiScYyeH5BU=\n"), StringFog.decrypt("/im8NZBZnBzyL7U1h1KWCvQotjWTXpQC9Ci2NbhZuR7tBLh3nV6WCc4jo22YVJ1A3gmYVQ==\n", "nUbRG/E3+G4=\n"), StringFog.decrypt("Nsdlo0w1j48l3XujQzyJiCzYaflMNQ==\n", "VagIjS9d6uM=\n"), StringFog.decrypt("mVp/xigOpfadVH+NFASksA==\n", "+jUS6Etnzdg=\n"), StringFog.decrypt("0KDWid+LON7QvsKJy4gh1Nez0sw=\n", "v9Kxp6zpTLE=\n"), StringFog.decrypt("owRFzCcBe6ykRViJJw==\n", "wGso4kB0Gt4=\n")};

    public C1317(Context context) {
        this.f3998 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    public final String getName() {
        return StringFog.decrypt("4FT0OndezpHgVPYAZlDOkuBI\n", "hTqCUwUxoPw=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    /* JADX INFO: renamed from: ﾒ */
    public final C1084 mo10982() {
        String strDecrypt;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListM11320 = m11320(f3997);
        if (!arrayListM11320.isEmpty()) {
            arrayList.add(40);
        }
        ArrayList arrayListM113202 = m11320(f3996);
        if (!arrayListM113202.isEmpty()) {
            arrayList.add(41);
        }
        ArrayList arrayListM113203 = m11320(f3995);
        if (!arrayListM113203.isEmpty()) {
            arrayList.add(42);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(StringFog.decrypt("Hy+G7rw5qQ4DLg==\n", "b13plsVtxmE=\n"), new JSONArray((Collection) arrayListM11320));
            jSONObject.put(StringFog.decrypt("OkyNIUoNkKIcRpEoWA==\n", "SCn+RCt/88o=\n"), new JSONArray((Collection) arrayListM113202));
            jSONObject.put(StringFog.decrypt("SyHIXC64zq5EOg==\n", "KEmtPVrsocE=\n"), new JSONArray((Collection) arrayListM113203));
            strDecrypt = jSONObject.toString();
        } catch (Exception unused) {
            strDecrypt = StringFog.decrypt("1Jk=\n", "r+Taos3haGc=\n");
        }
        return new C1084(arrayList.isEmpty(), arrayList, strDecrypt, null);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ArrayList m11320(String[] strArr) {
        PackageManager packageManager = this.f3998.getPackageManager();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                packageManager.getPackageInfo(str, 0);
                arrayList.add(str);
            } catch (PackageManager.NameNotFoundException | SecurityException unused) {
            }
        }
        return arrayList;
    }
}
