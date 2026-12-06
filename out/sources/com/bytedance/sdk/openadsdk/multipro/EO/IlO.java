package com.bytedance.sdk.openadsdk.multipro.EO;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.bytedance.sdk.component.vCE.IlO.vCE;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.multipro.tV;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements com.bytedance.sdk.openadsdk.multipro.IlO {
    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public int IlO(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public int IlO(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public Cursor IlO(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public Uri IlO(Uri uri, ContentValues contentValues) {
        return null;
    }

    private static vCE tV() {
        try {
            if (cl.IlO() != null) {
                return com.bytedance.sdk.openadsdk.multipro.IlO.IlO.IlO(cl.IlO());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean IlO(String str) {
        if (cl.IlO() == null) {
            return false;
        }
        try {
            vCE vceTV = tV();
            if (vceTV != null) {
                return "true".equals(vceTV.IlO(Uri.parse(Cc() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean MY() {
        if (cl.IlO() == null) {
            return false;
        }
        try {
            vCE vceTV = tV();
            if (vceTV != null) {
                return "true".equals(vceTV.IlO(Uri.parse(Cc() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String EO() {
        if (cl.IlO() == null) {
            return null;
        }
        try {
            vCE vceTV = tV();
            if (vceTV != null) {
                return vceTV.IlO(Uri.parse(Cc() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String Cc() {
        return tV.MY + "/t_frequent/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public String IlO() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public String IlO(Uri uri) {
        new StringBuilder("get type uri: ").append(uri);
        String str = uri.getPath().split(DomExceptionUtils.SEPARATOR)[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Bc.IlO.IlO().IlO(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Bc.IlO.IlO().MY() ? "true" : "false";
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Bc.IlO.IlO().EO();
        }
        return null;
    }
}
