package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Calendar;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ḟ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1051 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1005 f3109;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ MotionEvent f3110;

    public C1051(C1005 c1005, MotionEvent motionEvent) {
        this.f3109 = c1005;
        this.f3110 = motionEvent;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        try {
            int iRound = Math.round(this.f3110.getRawX());
            int iRound2 = Math.round(this.f3110.getRawY());
            String str = AbstractC1347.f4092;
            if (iRound < 0 || iRound2 < 0 || iRound > AbstractC1138.m11246(AbstractC1347.m11383(), false).optInt(AbstractC1347.f4085) || iRound2 > AbstractC1138.m11246(AbstractC1347.m11383(), false).optInt(AbstractC1347.f4084)) {
                AbstractC0522.m10901(StringFog.decrypt("mxHFCxfThdKpHsIlH8yl2LIY2DoTzafUvxg=\n", "3H2qaXa/0b0=\n"), StringFog.decrypt("8CyXPaS1kZfBLZZ+vvCXhM01hzrs+oGVhCyEfq76gY/AMMI9o/qGhc0tgyqp5s7B3w==\n", "pEPiXsyV9OE=\n") + iRound + StringFog.decrypt("D5c=\n", "I7dP7/fX0C0=\n") + iRound2 + StringFog.decrypt("Cw==\n", "dmkU6Fdx484=\n"));
                return;
            }
            String str2 = AbstractC0401.f905;
            C5090w c5090w = new C5090w(iRound, iRound2, Calendar.getInstance().getTimeInMillis(), SystemClock.elapsedRealtime());
            C1005 c1005 = this.f3109;
            synchronized (c1005) {
                c1005.f2919 = c5090w;
            }
        } catch (Throwable th) {
            AbstractC1303.m11318(StringFog.decrypt("TqFO1nW9mpt8rkn4faK6kWeoU+dxo7idaqg=\n", "Cc0htBTRzvQ=\n"), StringFog.decrypt("MqTtMuqUPztXufEJ98E1PQ==\n", "d9afXZi0VlU=\n"), th, false);
        }
    }
}
