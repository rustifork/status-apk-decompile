package com.inmobi.media;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4860t9 implements InterfaceC4857t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4916v9 f6725a;

    public C4860t9(C4916v9 c4916v9) {
        this.f6725a = c4916v9;
    }

    public final void a(String expandInput, EnumC4829s6 inputType, float f, boolean z, long j, Yb yb) {
        String adType;
        String str;
        String str2;
        EnumC4829s6 enumC4829s6;
        boolean z2;
        Yb yb2;
        long j2;
        String creativeId;
        String impressionId;
        C4801r6 c4801r6;
        Intrinsics.checkNotNullParameter(expandInput, "expandInput");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        C4916v9 c4916v9 = this.f6725a;
        Activity activity = (Activity) c4916v9.f6768a.get();
        if (activity == null) {
            return;
        }
        if (c4916v9.e == null) {
            C4801r6 c4801r62 = new C4801r6(activity);
            Y9 y9 = c4916v9.h;
            if (y9 != null) {
                c4801r62.setLogger(y9);
            }
            c4801r62.setId(65518);
            c4801r62.setEmbeddedBrowserUpdateListener(c4916v9.i);
            c4916v9.e = c4801r62;
        }
        D d = c4916v9.b;
        if ((d instanceof Ej) && (c4801r6 = c4916v9.e) != null) {
            c4801r6.setUserLeftApplicationListener(((Ej) d).getListener());
        }
        C4801r6 c4801r63 = c4916v9.e;
        if (c4801r63 != null) {
            D d2 = c4916v9.b;
            if (d2 == null || (adType = ((Ej) d2).getAdType()) == null) {
                adType = "banner";
            }
            String str3 = adType;
            D d3 = c4916v9.b;
            String str4 = (d3 == null || (impressionId = ((Ej) d3).getImpressionId()) == null) ? "" : impressionId;
            D d4 = c4916v9.b;
            if (d4 == null || (creativeId = ((Ej) d4).getCreativeId()) == null) {
                str = "";
                str2 = expandInput;
                enumC4829s6 = inputType;
                z2 = z;
                yb2 = yb;
                j2 = j;
            } else {
                str = creativeId;
                str2 = expandInput;
                enumC4829s6 = inputType;
                j2 = j;
                yb2 = yb;
                z2 = z;
            }
            c4801r63.a(str2, enumC4829s6, z2, j2, str3, str4, str, yb2);
        }
        float f2 = 1 - f;
        c4916v9.g = f2;
        U7 u7 = c4916v9.c;
        if (u7 != null) {
            u7.c = f2;
            u7.c();
        }
        c4916v9.b();
    }
}
