package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1007 extends BroadcastReceiver {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f2923 = StringFog.decrypt("pKHmVAV9QaCepeZGOGpJloOy91E=\n", "6sSSI2oPKvM=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f2926;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public boolean f2925 = false;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final HashSet f2924 = new HashSet();

    public C1007(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f2926 = applicationContext;
        AbstractC0522.m10902(f2923, StringFog.decrypt("ckIBmL0E/09UV1WOpgX5C0JGBpj0GP0MRE4DiaZE\n", "ISd17NRqmG8=\n"));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(StringFog.decrypt("c7GkLdIy9gB8urRx3jT8QDycjxHzHtF6W4mJC+QE0WZTkYca\n", "Et/AX71bki4=\n"));
        applicationContext.registerReceiver(this, intentFilter);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11163(C1007 c1007, boolean z) {
        synchronized (c1007) {
            c1007.f2925 = z;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC5073n.m10819(new C1015(this, intent, context));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m11165() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f2924);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC0623) it.next()).getClass();
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m11164(C1007 c1007, Context context) {
        c1007.getClass();
        NetworkInfo activeNetworkInfo = context != null ? ((ConnectivityManager) context.getSystemService(StringFog.decrypt("SkjUyJrm4epfTs7f\n", "KSe6pv+FlYM=\n"))).getActiveNetworkInfo() : null;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        AbstractC0522.m10908(f2923, StringFog.decrypt("rgl3xR5nzaY=\n", "4GwDsnEVpoY=\n") + activeNetworkInfo.getTypeName() + StringFog.decrypt("pLtHKyxCFILhvAY=\n", "hNgoRUInd/Y=\n"));
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized boolean m11166() {
        return this.f2925;
    }
}
