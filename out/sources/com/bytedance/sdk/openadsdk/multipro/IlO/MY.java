package com.bytedance.sdk.openadsdk.multipro.IlO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.bytedance.sdk.openadsdk.core.Cc;
import com.bytedance.sdk.openadsdk.core.cl;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements com.bytedance.sdk.openadsdk.multipro.IlO {
    private static final Object MY = new Object();
    private Context IlO;

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public String IlO() {
        return "t_db";
    }

    private boolean MY(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    private Context MY() {
        Context context = this.IlO;
        return context == null ? cl.IlO() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public Cursor IlO(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        synchronized (MY) {
            if (MY(uri)) {
                return null;
            }
            String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
            if (strArrSplit != null && strArrSplit.length >= 4) {
                String str3 = strArrSplit[2];
                String str4 = strArrSplit[3];
                if (!"ttopensdk.db".equals(str3)) {
                    return null;
                }
                return Cc.IlO(MY()).IlO().IlO(str4, strArr, str, strArr2, null, null, str2);
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public String IlO(Uri uri) {
        synchronized (MY) {
            if (MY(uri)) {
                return null;
            }
            String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
            if (strArrSplit != null && strArrSplit.length >= 5) {
                String str = strArrSplit[2];
                String str2 = strArrSplit[4];
                if ("ttopensdk.db".equals(str)) {
                    if ("execSQL".equals(str2)) {
                        String queryParameter = uri.getQueryParameter("sql");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            Cc.IlO(MY()).IlO().IlO(Uri.decode(queryParameter));
                        }
                    } else if ("transactionBegin".equals(str2)) {
                        Cc.IlO(MY()).IlO().MY();
                    } else if ("transactionSetSuccess".equals(str2)) {
                        Cc.IlO(MY()).IlO().EO();
                    } else if ("transactionEnd".equals(str2)) {
                        Cc.IlO(MY()).IlO().tV();
                    }
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public Uri IlO(Uri uri, ContentValues contentValues) {
        synchronized (MY) {
            if (MY(uri)) {
                return null;
            }
            String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
            if (strArrSplit != null && strArrSplit.length >= 4) {
                String str = strArrSplit[2];
                String str2 = strArrSplit[3];
                if ("ttopensdk.db".equals(str)) {
                    Cc.IlO(MY()).IlO().IlO(str2, (String) null, contentValues);
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public int IlO(Uri uri, String str, String[] strArr) {
        synchronized (MY) {
            if (MY(uri)) {
                return 0;
            }
            String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
            if (strArrSplit != null && strArrSplit.length >= 4) {
                String str2 = strArrSplit[2];
                String str3 = strArrSplit[3];
                if (!"ttopensdk.db".equals(str2)) {
                    return 0;
                }
                return Cc.IlO(MY()).IlO().IlO(str3, str, strArr);
            }
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public int IlO(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        synchronized (MY) {
            if (MY(uri)) {
                return 0;
            }
            String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
            if (strArrSplit != null && strArrSplit.length >= 4) {
                String str2 = strArrSplit[2];
                String str3 = strArrSplit[3];
                if (!"ttopensdk.db".equals(str2)) {
                    return 0;
                }
                return Cc.IlO(MY()).IlO().IlO(str3, contentValues, str, strArr);
            }
            return 0;
        }
    }
}
