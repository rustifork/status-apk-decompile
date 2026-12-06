package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺀ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1268 {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static C1268 f3889;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Context f3895;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f3891 = StringFog.decrypt("g6ot92K1/kiuoS33fYPBRqGkKfN8\n", "z8VOlg73jCc=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final Object f3890 = new Object();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f3896 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final HashMap f3894 = new HashMap();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final HashMap f3893 = new HashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ArrayList f3892 = new ArrayList();

    public C1268(Context context) {
        this.f3895 = context;
        new HandlerC1289(this, context.getMainLooper());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C1268 m11306(Context context) {
        C1268 c1268;
        synchronized (f3890) {
            if (f3889 == null) {
                f3889 = new C1268(context.getApplicationContext());
            }
            c1268 = f3889;
        }
        return c1268;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m11307() {
        synchronized (this.f3894) {
            Iterator it = new HashMap(this.f3894).keySet().iterator();
            while (it.hasNext()) {
                m11310((BroadcastReceiver) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m11308() {
        this.f3896 = false;
        m11307();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11309() {
        this.f3896 = true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11310(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f3894) {
            ArrayList arrayList = (ArrayList) this.f3894.remove(broadcastReceiver);
            if (arrayList == null) {
                return;
            }
            for (int i = 0; i < arrayList.size(); i++) {
                IntentFilter intentFilter = (IntentFilter) arrayList.get(i);
                for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                    String action = intentFilter.getAction(i2);
                    ArrayList arrayList2 = (ArrayList) this.f3893.get(action);
                    if (arrayList2 != null) {
                        if (arrayList2.size() <= 0) {
                            if (arrayList2.size() <= 0) {
                                this.f3893.remove(action);
                            }
                        } else {
                            if (arrayList2.get(0) != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    }
                }
            }
        }
    }
}
