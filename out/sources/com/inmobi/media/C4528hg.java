package com.inmobi.media;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4528hg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6471a;
    public final Z9 b;
    public String c;
    public boolean d;
    public final SignalsConfig.NovatiqConfig e;

    public C4528hg(Context context, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6471a = context;
        this.b = z9;
        this.c = "";
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        this.e = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getNovatiqConfig();
        b();
    }

    public final C4471fg a() {
        if (this.d) {
            return new C4471fg(MapsKt.hashMapOf(TuplesKt.to("n-h-id", this.c)));
        }
        Z9 z9 = this.b;
        if (z9 != null) {
            z9.a("NovatiqDataHandler", "Novatiq disabled. skip");
        }
        return new C4471fg(MapsKt.emptyMap());
    }

    public final void b() {
        String networkOperatorName;
        Context context = this.f6471a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.e.getIsNovatiqEnabled()) {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
                networkOperatorName = "";
            }
            List<String> carrierNames = this.e.getCarrierNames();
            if (!(carrierNames instanceof Collection) || !carrierNames.isEmpty()) {
                Iterator<T> it = carrierNames.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains((CharSequence) networkOperatorName, (CharSequence) it.next(), true)) {
                        try {
                            String strA = a(this.f6471a);
                            this.d = true;
                            StringBuilder sb = new StringBuilder();
                            Random random = new Random();
                            for (int i = 0; i < 40; i++) {
                                char cCharAt = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxxxxxx".charAt(i);
                                if (cCharAt == 'x') {
                                    sb.append(Character.forDigit(random.nextInt(16), 16));
                                } else {
                                    sb.append(cCharAt);
                                }
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            this.c = string;
                            ((C4493ga) If.c.getValue()).a(new C4555ig(this.e, new C4499gg(string, strA), this.b).a()).invokeOnCompletion(new Function1() { // from class: com.inmobi.media.hg$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C4528hg.a(this.f$0, (Throwable) obj);
                                }
                            });
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }
        }
        Z9 z9 = this.b;
        if (z9 != null) {
            z9.a("NovatiqDataHandler", "Novatiq disabled.. skipping");
        }
    }

    public static final Unit a(C4528hg c4528hg, Throwable th) {
        if (th == null) {
            Z9 z9 = c4528hg.b;
            if (z9 != null) {
                z9.a("NovatiqDataHandler", "Novatiq data sync successful");
            }
        } else {
            Z9 z92 = c4528hg.b;
            if (z92 != null) {
                z92.a("NovatiqDataHandler", "Error: " + th);
            }
        }
        return Unit.INSTANCE;
    }

    public static String a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return StringsKt.replace$default(context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString(), ' ', '_', false, 4, (Object) null) + "_app";
    }
}
