package app.notifee.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import n.o.t.i.f.e.e.f;

/* JADX INFO: loaded from: classes8.dex */
public class RebootBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i("RebootReceiver", "Received reboot event");
        if (f.f11308a == null) {
            f.a(context.getApplicationContext());
        }
        new b().b();
    }
}
