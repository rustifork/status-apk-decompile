package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.hermes.intl.Constants;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4590jn extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6517a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4590jn(Context context, Continuation continuation) {
        super(2, continuation);
        this.b = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4590jn(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4590jn(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (com.inmobi.media.C4589jm.b(r18) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0252  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        Context context;
        String string;
        String string2;
        String string3;
        String string4;
        int i;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.f6517a;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            C4619kn c4619kn = C4619kn.f6536a;
            Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "access$getTAG$p(...)");
            if (C4619kn.b) {
                Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "access$getTAG$p(...)");
                return Unit.INSTANCE;
            }
            J4 j4 = AbstractC5020z4.f6856a;
            this.f6517a = 1;
            Object objB = AbstractC5020z4.f6856a.b(this);
            if (objB != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objB = Unit.INSTANCE;
            }
            if (objB != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Mm.a();
            AppSetIdInfo appSetIdInfo = V1.f6219a;
            String str2 = AbstractC4408d9.f6393a;
            Y5 y5 = Y5.f6284a;
            y5.getClass();
            Y5.h();
            Y5.q();
            ((Boolean) Y5.q.getValue()).getClass();
            ((Number) Y5.f.getValue(y5, Y5.b[0])).intValue();
            C4995y7 c4995y7 = C4995y7.f6833a;
            c4995y7.getClass();
            SignalsConfig.FraudSignals config = C4995y7.b();
            C4995y7.c = config;
            if (config.getJailBrokenEnabled()) {
                Intrinsics.checkNotNullParameter(config, "config");
                if (config.getJailBrokenEnabled()) {
                    ((Boolean) C4995y7.d.getValue(c4995y7, C4995y7.b[0])).booleanValue();
                }
            }
            if (config.getDebuggerAttachedEnabled()) {
                Intrinsics.checkNotNullParameter(config, "config");
                if (config.getDebuggerAttachedEnabled()) {
                    ((Boolean) C4995y7.e.getValue(c4995y7, C4995y7.b[1])).booleanValue();
                }
            }
            if (config.getHookEnabled()) {
                Intrinsics.checkNotNullParameter(config, "config");
                if (config.getHookEnabled()) {
                    ((Boolean) C4995y7.f.getValue(c4995y7, C4995y7.b[2])).booleanValue();
                }
            }
            if (config.getAppInstallTimeEnabled()) {
                Intrinsics.checkNotNullParameter(config, "config");
                if (config.getAppInstallTimeEnabled()) {
                    ((Number) C4995y7.g.getValue(c4995y7, C4995y7.b[3])).longValue();
                }
            }
            if (config.getInstallSourceEnabled()) {
                Intrinsics.checkNotNullParameter(config, "config");
                if (config.getInstallSourceEnabled()) {
                }
            }
            int i3 = AbstractC4700ni.f6598a;
            Context context2 = AbstractC4674mk.f6581a;
            if (i3 != Integer.MIN_VALUE) {
                AbstractC4700ni.f6598a = i3;
                if (context2 != null) {
                    ConcurrentHashMap concurrentHashMap = Db.b;
                    Cb.a(context2, "user_info_store").a("user_age", i3, false);
                }
            }
            String str3 = AbstractC4700ni.c;
            Context context3 = AbstractC4674mk.f6581a;
            if (str3 != null) {
                AbstractC4700ni.c = str3;
                if (context3 != null) {
                    ConcurrentHashMap concurrentHashMap2 = Db.b;
                    Cb.a(context3, "user_info_store").a("user_age_group", str3, false);
                }
            }
            String str4 = AbstractC4700ni.d;
            Context context4 = AbstractC4674mk.f6581a;
            AbstractC4700ni.d = str4;
            if (context4 != null && str4 != null) {
                ConcurrentHashMap concurrentHashMap3 = Db.b;
                Cb.a(context4, "user_info_store").a("user_area_code", str4, false);
            }
            String str5 = AbstractC4700ni.e;
            Context context5 = AbstractC4674mk.f6581a;
            if (str5 != null) {
                AbstractC4700ni.e = str5;
                if (context5 != null) {
                    ConcurrentHashMap concurrentHashMap4 = Db.b;
                    Cb.a(context5, "user_info_store").a("user_post_code", str5, false);
                }
            }
            String str6 = AbstractC4700ni.f;
            Context context6 = AbstractC4674mk.f6581a;
            if (str6 != null) {
                AbstractC4700ni.f = str6;
                if (context6 != null) {
                    ConcurrentHashMap concurrentHashMap5 = Db.b;
                    Cb.a(context6, "user_info_store").a("user_city_code", str6, false);
                }
            }
            String str7 = AbstractC4700ni.g;
            Context context7 = AbstractC4674mk.f6581a;
            if (str7 != null) {
                AbstractC4700ni.g = str7;
                if (context7 != null) {
                    ConcurrentHashMap concurrentHashMap6 = Db.b;
                    Cb.a(context7, "user_info_store").a("user_state_code", str7, false);
                }
            }
            String str8 = AbstractC4700ni.h;
            Context context8 = AbstractC4674mk.f6581a;
            if (str8 != null) {
                AbstractC4700ni.h = str8;
                if (context8 != null) {
                    ConcurrentHashMap concurrentHashMap7 = Db.b;
                    Cb.a(context8, "user_info_store").a("user_country_code", str8, false);
                }
            }
            int i4 = AbstractC4700ni.i;
            Context context9 = AbstractC4674mk.f6581a;
            if (i4 != Integer.MIN_VALUE) {
                AbstractC4700ni.i = i4;
                if (context9 != null) {
                    ConcurrentHashMap concurrentHashMap8 = Db.b;
                    Cb.a(context9, "user_info_store").a("user_yob", i4, false);
                }
            }
            String str9 = AbstractC4700ni.j;
            Context context10 = AbstractC4674mk.f6581a;
            if (str9 != null) {
                AbstractC4700ni.j = str9;
                if (context10 != null) {
                    ConcurrentHashMap concurrentHashMap9 = Db.b;
                    Cb.a(context10, "user_info_store").a(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, str9, false);
                }
            }
            String str10 = AbstractC4700ni.k;
            Context context11 = AbstractC4674mk.f6581a;
            if (str10 != null) {
                AbstractC4700ni.k = str10;
                if (context11 != null) {
                    ConcurrentHashMap concurrentHashMap10 = Db.b;
                    Cb.a(context11, "user_info_store").a("user_education", str10, false);
                }
            }
            String str11 = AbstractC4700ni.l;
            Context context12 = AbstractC4674mk.f6581a;
            if (str11 != null) {
                AbstractC4700ni.l = str11;
                if (context12 != null) {
                    ConcurrentHashMap concurrentHashMap11 = Db.b;
                    Cb.a(context12, "user_info_store").a("user_language", str11, false);
                }
            }
            String str12 = AbstractC4700ni.m;
            Context context13 = AbstractC4674mk.f6581a;
            if (str12 != null) {
                AbstractC4700ni.m = str12;
                if (context13 != null) {
                    ConcurrentHashMap concurrentHashMap12 = Db.b;
                    Cb.a(context13, "user_info_store").a("user_interest", str12, false);
                }
            }
            Location location = AbstractC4700ni.f6599n;
            Context context14 = AbstractC4674mk.f6581a;
            if (location != null) {
                AbstractC4700ni.f6599n = location;
                if (context14 != null) {
                    String strA = AbstractC4700ni.a(location);
                    ConcurrentHashMap concurrentHashMap13 = Db.b;
                    str = "user_interest";
                    Cb.a(context14, "user_info_store").a(AuthenticationTokenClaims.JSON_KEY_USER_LOCATION, strA, false);
                } else {
                    str = "user_interest";
                }
            }
            int i5 = Integer.MIN_VALUE;
            if (AbstractC4700ni.f6598a == Integer.MIN_VALUE) {
                Context context15 = AbstractC4674mk.f6581a;
                if (context15 != null) {
                    ConcurrentHashMap concurrentHashMap14 = Db.b;
                    Db dbA = Cb.a(context15, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_age", "key");
                    i5 = dbA.f5821a.getInt("user_age", Integer.MIN_VALUE);
                }
                AbstractC4700ni.f6598a = i5;
            }
            if (AbstractC4700ni.c == null) {
                Context context16 = AbstractC4674mk.f6581a;
                if (context16 == null) {
                    string10 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap15 = Db.b;
                    Db dbA2 = Cb.a(context16, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_age_group", "key");
                    string10 = dbA2.f5821a.getString("user_age_group", null);
                }
                AbstractC4700ni.c = string10;
            }
            if (AbstractC4700ni.d == null) {
                Context context17 = AbstractC4674mk.f6581a;
                if (context17 == null) {
                    string9 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap16 = Db.b;
                    Db dbA3 = Cb.a(context17, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_area_code", "key");
                    string9 = dbA3.f5821a.getString("user_area_code", null);
                }
                AbstractC4700ni.d = string9;
            }
            if (AbstractC4700ni.e == null) {
                Context context18 = AbstractC4674mk.f6581a;
                if (context18 == null) {
                    string8 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap17 = Db.b;
                    Db dbA4 = Cb.a(context18, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_post_code", "key");
                    string8 = dbA4.f5821a.getString("user_post_code", null);
                }
                AbstractC4700ni.e = string8;
            }
            if (AbstractC4700ni.f == null) {
                Context context19 = AbstractC4674mk.f6581a;
                if (context19 == null) {
                    string7 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap18 = Db.b;
                    Db dbA5 = Cb.a(context19, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_city_code", "key");
                    string7 = dbA5.f5821a.getString("user_city_code", null);
                }
                AbstractC4700ni.f = string7;
            }
            if (AbstractC4700ni.g == null) {
                Context context20 = AbstractC4674mk.f6581a;
                if (context20 == null) {
                    string6 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap19 = Db.b;
                    Db dbA6 = Cb.a(context20, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_state_code", "key");
                    string6 = dbA6.f5821a.getString("user_state_code", null);
                }
                AbstractC4700ni.g = string6;
            }
            if (AbstractC4700ni.h == null) {
                Context context21 = AbstractC4674mk.f6581a;
                if (context21 == null) {
                    string5 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap20 = Db.b;
                    Db dbA7 = Cb.a(context21, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_country_code", "key");
                    string5 = dbA7.f5821a.getString("user_country_code", null);
                }
                AbstractC4700ni.h = string5;
            }
            if (AbstractC4700ni.i == Integer.MIN_VALUE) {
                Context context22 = AbstractC4674mk.f6581a;
                if (context22 == null) {
                    i = Integer.MIN_VALUE;
                } else {
                    ConcurrentHashMap concurrentHashMap21 = Db.b;
                    Db dbA8 = Cb.a(context22, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_yob", "key");
                    i = dbA8.f5821a.getInt("user_yob", Integer.MIN_VALUE);
                }
                AbstractC4700ni.i = i;
            }
            if (AbstractC4700ni.j == null) {
                Context context23 = AbstractC4674mk.f6581a;
                if (context23 == null) {
                    string4 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap22 = Db.b;
                    Db dbA9 = Cb.a(context23, "user_info_store");
                    Intrinsics.checkNotNullParameter(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, "key");
                    string4 = dbA9.f5821a.getString(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, null);
                }
                AbstractC4700ni.j = string4;
            }
            if (AbstractC4700ni.k == null) {
                Context context24 = AbstractC4674mk.f6581a;
                if (context24 == null) {
                    string3 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap23 = Db.b;
                    Db dbA10 = Cb.a(context24, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_education", "key");
                    string3 = dbA10.f5821a.getString("user_education", null);
                }
                AbstractC4700ni.k = string3;
            }
            if (AbstractC4700ni.l == null) {
                Context context25 = AbstractC4674mk.f6581a;
                if (context25 == null) {
                    string2 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap24 = Db.b;
                    Db dbA11 = Cb.a(context25, "user_info_store");
                    Intrinsics.checkNotNullParameter("user_language", "key");
                    string2 = dbA11.f5821a.getString("user_language", null);
                }
                AbstractC4700ni.l = string2;
            }
            if (AbstractC4700ni.m == null) {
                Context context26 = AbstractC4674mk.f6581a;
                if (context26 == null) {
                    string = null;
                } else {
                    ConcurrentHashMap concurrentHashMap25 = Db.b;
                    Db dbA12 = Cb.a(context26, "user_info_store");
                    String key = str;
                    Intrinsics.checkNotNullParameter(key, "key");
                    string = dbA12.f5821a.getString(key, null);
                }
                AbstractC4700ni.m = string;
            }
            AbstractC4700ni.b();
            if (AbstractC4700ni.b == null && (context = AbstractC4674mk.f6581a) != null) {
                ConcurrentHashMap concurrentHashMap26 = Db.b;
                Db dbA13 = Cb.a(context, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                AbstractC4700ni.b = Boolean.valueOf(dbA13.f5821a.getBoolean("user_age_restricted", false));
            }
            C4562in runnable = new C4562in(this.b, null);
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            BuildersKt__Builders_commonKt.launch$default(AbstractC4674mk.i, null, null, new C4646lk(runnable, null), 3, null);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.f6517a = 2;
    }
}
