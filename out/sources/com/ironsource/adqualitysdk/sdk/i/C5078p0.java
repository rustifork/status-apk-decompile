package com.ironsource.adqualitysdk.sdk.i;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5078p0 extends AbstractC1111 {
    static {
        StringFog.decrypt("rpYzjSkCy42fmiK7CyfBgoiQM6U7PNqW\n", "yfNHzE1Vru8=\n");
        StringFog.decrypt("/qjR+2o20RHksuX+ag==\n", "l9uHkg9Bh3g=\n");
        StringFog.decrypt("sR47ScvsJA==\n", "1ntPH6KJU84=\n");
        StringFog.decrypt("7TKFCpBWbTHkI6cgmk8=\n", "ilfxSf84GVQ=\n");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m10843(ArrayList arrayList) {
        View view = (View) AbstractC1111.m11219(arrayList, 0, View.class);
        Rect rect = AbstractC5076o0.f512;
        view.getHitRect(rect);
        return view.getGlobalVisibleRect(rect);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static View m10844(ArrayList arrayList) {
        View view = (View) AbstractC1111.m11219(arrayList, 0, View.class);
        Class cls = (Class) AbstractC1111.m11219(arrayList, 1, Class.class);
        boolean zBooleanValue = ((Boolean) AbstractC1111.m11219(arrayList, 2, Boolean.class)).booleanValue();
        Rect rect = AbstractC5076o0.f512;
        ArrayList arrayList2 = new ArrayList();
        AbstractC5076o0.m10833(view, cls, null, true, zBooleanValue, null, null, arrayList2);
        if (arrayList2.isEmpty()) {
            return null;
        }
        return (View) arrayList2.get(0);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static View m10845(ArrayList arrayList) {
        Activity activity = (Activity) AbstractC1111.m11219(arrayList, 0, Activity.class);
        Rect rect = AbstractC5076o0.f512;
        return activity.findViewById(R.id.content);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WebView m10846(ArrayList arrayList) {
        int iIntValue;
        List list;
        int i;
        String str;
        Activity activity = (Activity) AbstractC1111.m11219(arrayList, 0, Activity.class);
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 1) {
            iIntValue = ((Integer) AbstractC1111.m11219(arrayList, 1, Integer.class)).intValue();
            if (arrayList.size() > 2) {
                String str2 = (String) AbstractC1111.m11219(arrayList, 2, String.class);
                if (arrayList.size() > 3) {
                    arrayList2 = (List) AbstractC1111.m11219(arrayList, 3, List.class);
                }
                list = arrayList2;
                str = str2;
                i = iIntValue;
            }
            Rect rect = AbstractC5076o0.f512;
            ArrayList arrayList3 = new ArrayList();
            AbstractC5076o0.m10836(activity, WebView.class, i, str, true, false, null, list, arrayList3);
            return (WebView) (arrayList3.size() > 0 ? (View) arrayList3.get(0) : null);
        }
        iIntValue = -1;
        list = arrayList2;
        i = iIntValue;
        str = null;
        Rect rect2 = AbstractC5076o0.f512;
        ArrayList arrayList32 = new ArrayList();
        AbstractC5076o0.m10836(activity, WebView.class, i, str, true, false, null, list, arrayList32);
        return (WebView) (arrayList32.size() > 0 ? (View) arrayList32.get(0) : null);
    }
}
