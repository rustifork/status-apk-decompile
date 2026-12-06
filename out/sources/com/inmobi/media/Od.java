package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Od {
    public static final String a(String str, Md nativeBeaconModel, Map extraMacros) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(nativeBeaconModel, "nativeBeaconModel");
        Intrinsics.checkNotNullParameter(extraMacros, "extraMacros");
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "$TS", String.valueOf(System.currentTimeMillis()), false, 4, (Object) null), "$LTS", String.valueOf(nativeBeaconModel.f6029a.g), false, 4, (Object) null), "$STS", String.valueOf(nativeBeaconModel.f6029a.d), false, 4, (Object) null);
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int iNextInt = 0;
        while (iNextInt == 0) {
            iNextInt = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb.append(iNextInt);
        for (int i = 1; i < 8; i++) {
            sb.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default2 = StringsKt.replace$default(strReplace$default, "[CACHEBUSTING]", string, false, 4, (Object) null);
        String str2 = nativeBeaconModel.b;
        if (str2 != null) {
            strReplace$default2 = StringsKt.replace$default(strReplace$default2, "[UNIVERSALADID]", str2, false, 4, (Object) null);
        }
        String strReplace$default3 = strReplace$default2;
        String str3 = nativeBeaconModel.c;
        if (str3 != null) {
            strReplace$default3 = StringsKt.replace$default(strReplace$default3, "[ADSERVINGID]", str3, false, 4, (Object) null);
        }
        String strReplace$default4 = strReplace$default3;
        String str4 = nativeBeaconModel.d;
        if (str4 != null) {
            strReplace$default4 = StringsKt.replace$default(strReplace$default4, "[ASSETURI]", str4, false, 4, (Object) null);
        }
        int i2 = nativeBeaconModel.e;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = i2;
        String str5 = String.format(locale, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))), Long.valueOf(j - (timeUnit.toSeconds(j) * ((long) 1000)))}, 4));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        String strReplace$default5 = StringsKt.replace$default(strReplace$default4, "[CONTENTPLAYHEAD]", str5, false, 4, (Object) null);
        String strReplace$default6 = strReplace$default5;
        for (Map.Entry entry : extraMacros.entrySet()) {
            strReplace$default6 = StringsKt.replace$default(strReplace$default6, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
        }
        return strReplace$default6;
    }

    public static final boolean a(C4399d0 c4399d0) {
        Intrinsics.checkNotNullParameter(c4399d0, "<this>");
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        return !((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getNative().getInteraction().getBlockBeaconsOnExpiry() || c4399d0.h <= 0 || System.currentTimeMillis() < c4399d0.h;
    }
}
