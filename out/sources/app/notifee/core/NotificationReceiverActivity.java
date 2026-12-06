package app.notifee.core;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import n.o.t.i.f.e.e.o;

/* JADX INFO: loaded from: classes8.dex */
public class NotificationReceiverActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o.a(this, getIntent());
        finish();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        o.a(this, intent);
        finish();
    }
}
