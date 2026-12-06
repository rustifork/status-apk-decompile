package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes9.dex */
public interface IlO {
    int IlO(Uri uri, ContentValues contentValues, String str, String[] strArr);

    int IlO(Uri uri, String str, String[] strArr);

    Cursor IlO(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    Uri IlO(Uri uri, ContentValues contentValues);

    String IlO();

    String IlO(Uri uri);
}
