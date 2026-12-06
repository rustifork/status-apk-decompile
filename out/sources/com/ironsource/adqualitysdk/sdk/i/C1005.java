package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.TextView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1005 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static C1005 f2917;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f2918 = StringFog.decrypt("/bvjOlBaEyzPtOQUWEUzJtSy/gtURDEq2bI=\n", "uteMWDE2R0M=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public C1092 f2921;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final WeakHashMap f2920 = new WeakHashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public C5090w f2919 = new C5090w(-1, -1, -1, -1);

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11158(C1005 c1005, ViewGroup viewGroup, ViewOnLayoutChangeListenerC1074 viewOnLayoutChangeListenerC1074) {
        JSONObject jSONObject;
        c1005.getClass();
        if (viewGroup != null) {
            try {
                if (viewGroup.getChildCount() != 0) {
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        if (viewGroup.getChildAt(i) instanceof TextView) {
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                String str = f2918;
                AbstractC0522.m10910(str, str, StringFog.decrypt("D/mo4hGFRV4v6LHkDcIGXyyrjOQG0mFEJf6qrQDKSEIr4rT+Q8pIWjOrjugb0XBfL/yp\n", "SovajWOlJjY=\n"), th, null, false);
            }
            C1095 c1095 = (C1095) AbstractC1094.m11178();
            synchronized (c1095) {
                jSONObject = c1095.f2635;
            }
            if (jSONObject.optBoolean(StringFog.decrypt("P/ZW\n", "TJkhxM6jRiY=\n"), false)) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof WindowManager.LayoutParams) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    int i2 = layoutParams2.type;
                    if ((layoutParams2.flags & 16) != 0 || i2 == 2005 || i2 == 2003 || i2 == 2038) {
                        return;
                    }
                }
            }
            Activity activityM10834 = AbstractC5076o0.m10834(viewGroup);
            if (C5088v.m10856().m10859(activityM10834)) {
                if (viewGroup.findViewById(160766228) == null) {
                    c1005.m11162(viewGroup, viewOnLayoutChangeListenerC1074);
                }
            } else if (C5088v.m10856().m10857(activityM10834)) {
                new Handler(Looper.getMainLooper()).post(new C1056(c1005, viewGroup, new C1059(c1005), viewOnLayoutChangeListenerC1074));
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m11159() {
        if (this.f2921 != null) {
            for (ViewGroup viewGroup : this.f2920.keySet()) {
                ViewParent parent = viewGroup.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewGroup);
                }
            }
            this.f2920.clear();
            C0896.m11050().m11051(this.f2921);
            this.f2921 = null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m11160() {
        if (this.f2921 == null) {
            this.f2921 = new C1092(this);
            C0896.m11050().m11052(this.f2921);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized C5090w m11161() {
        return this.f2919;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11157(C1005 c1005, MotionEvent motionEvent) {
        c1005.getClass();
        try {
            AbstractC5073n.m10816(new C1051(c1005, MotionEvent.obtain(motionEvent)));
        } catch (Throwable th) {
            AbstractC1303.m11318(f2918, StringFog.decrypt("qmOUmcu1Vr+bZY+Y3rVFtZpyjtbL9EaCz36U1sv0RoM=\n", "7xHm9rmVMdo=\n"), th, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized C1005 m11156() {
        if (f2917 == null) {
            f2917 = new C1005();
        }
        return f2917;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11162(ViewGroup viewGroup, ViewOnLayoutChangeListenerC1074 viewOnLayoutChangeListenerC1074) {
        C1066 c1066 = new C1066(this, viewGroup.getContext(), AbstractC1094.m11178().mo11184());
        c1066.setAlpha(0.0f);
        synchronized (this) {
            this.f2920.put(c1066, new Object());
        }
        c1066.setId(160766228);
        new Handler(Looper.getMainLooper()).post(new C1063(viewGroup, c1066, viewOnLayoutChangeListenerC1074));
    }
}
