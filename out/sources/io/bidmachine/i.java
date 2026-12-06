package io.bidmachine;

import android.content.Context;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.internal.C6211f;
import io.bidmachine.protobuf.InitResponse;

/* JADX INFO: loaded from: classes4.dex */
class i {
    i() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context) {
        try {
            BidMachineAnalytics.initialize(context);
        } catch (Throwable unused) {
        }
    }

    void a(Context context, String str, InitResponse initResponse, String str2) {
        C6211f.a(context, str, initResponse, str2);
    }
}
