package com.bytedance.sdk.openadsdk.multipro.tV;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.bytedance.sdk.openadsdk.core.cl;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements com.bytedance.sdk.openadsdk.multipro.IlO {
    private Context IlO;

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public String IlO() {
        return "t_sp";
    }

    private Context MY() {
        Context context = this.IlO;
        return context == null ? cl.IlO() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public Cursor IlO(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Map<String, ?> mapEO;
        if (!uri.getPath().split(DomExceptionUtils.SEPARATOR)[2].equals("get_all") || (mapEO = MY.EO(MY(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : mapEO.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = mapEO.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = TypedValues.Custom.S_BOOLEAN;
            } else if (obj instanceof String) {
                objArr[1] = TypedValues.Custom.S_STRING;
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = "long";
            } else if (obj instanceof Float) {
                objArr[1] = TypedValues.Custom.S_FLOAT;
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public String IlO(Uri uri) {
        String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
        String str = strArrSplit[2];
        String str2 = strArrSplit[3];
        if (str.equals("contain")) {
            return String.valueOf(MY.IlO(cl.IlO(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return MY.IlO(MY(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public Uri IlO(Uri uri, ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split(DomExceptionUtils.SEPARATOR)[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            MY.IlO(MY(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public int IlO(Uri uri, String str, String[] strArr) {
        String[] strArrSplit = uri.getPath().split(DomExceptionUtils.SEPARATOR);
        if (strArrSplit[2].equals("clean")) {
            MY.MY(MY(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = strArrSplit[3];
        if (MY.IlO(MY(), uri.getQueryParameter("sp_file_name"), str2)) {
            MY.MY(MY(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.IlO
    public int IlO(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        IlO(uri, contentValues);
        return 0;
    }
}
