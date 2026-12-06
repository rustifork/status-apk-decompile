package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import io.bidmachine.core.UtilsKt;
import io.bidmachine.internal.C6219n;
import io.bidmachine.internal.S;
import io.bidmachine.internal.T;
import io.bidmachine.protobuf.Extras;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.util.MathUtils;
import io.bidmachine.util.SharedPreferenceUtilsKt;
import io.bidmachine.utils.DeviceUtils;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final T f10867a = new T();
    private static SharedPreferences b;

    static void A(Context context) {
        g(context, u(context) + 1);
    }

    static Boolean B(Context context) {
        return UtilsKt.convertToBooleanOrNull(Integer.valueOf(SharedPreferenceUtilsKt.optInt(E(context), "is_google_play_instant", -1)));
    }

    static long C(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        long jOptLong = SharedPreferenceUtilsKt.optLong(sharedPreferencesE, "first_app_launch_ms", 0L);
        if (jOptLong != 0) {
            return jOptLong;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferenceUtilsKt.putLongOrRemove(sharedPreferencesE, "first_app_launch_ms", Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis;
    }

    static long D(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        long jOptLong = SharedPreferenceUtilsKt.optLong(sharedPreferencesE, "last_bootup_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        if (Math.abs(jOptLong - jCurrentTimeMillis) <= 3000) {
            return jOptLong;
        }
        SharedPreferenceUtilsKt.putLongOrRemove(sharedPreferencesE, "last_bootup_time", Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis;
    }

    static SharedPreferences E(Context context) {
        if (b == null) {
            b = context.getSharedPreferences("BidMachinePref", 0);
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(String str, int i, SharedPreferences.Editor editor) {
        SharedPreferenceUtilsKt.putStringOrRemove(editor, "bid_machine_ifv", str);
        SharedPreferenceUtilsKt.putIntOrRemove(editor, "bid_machine_ifv_ttl_session_count_remaining", Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    static String b(Context context, final int i) {
        final String string = UUID.randomUUID().toString();
        SharedPreferenceUtilsKt.edit(E(context), new Function1() { // from class: io.bidmachine.n$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n.a(string, i, (SharedPreferences.Editor) obj);
            }
        });
        return string;
    }

    static void c(Context context, int i) {
        if (i == 0) {
            return;
        }
        e(context, d(context) + i);
    }

    static String d(Context context, int i) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "bid_machine_ifv", null);
        return !TextUtils.isEmpty(strOptStringOrNull) ? strOptStringOrNull : b(context, i);
    }

    static void e(Context context, int i) {
        SharedPreferenceUtilsKt.putIntOrRemove(E(context), "bid_machine_ifv_ttl_session_count_remaining", Integer.valueOf(MathUtils.nonNegative(i)));
    }

    static void f(Context context, int i) {
        SharedPreferenceUtilsKt.putIntOrRemove(E(context), "bid_machine_ifv_last_ttl_session_count", Integer.valueOf(MathUtils.nonNegative(i)));
    }

    static void g(Context context, int i) {
        SharedPreferenceUtilsKt.putIntOrRemove(E(context), "session_count", Integer.valueOf(i));
    }

    static Extras h(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        try {
            return Extras.parseFrom(Base64.decode(SharedPreferenceUtilsKt.optStringOrNull(sharedPreferencesE, "init_extras", null), 0));
        } catch (Exception unused) {
            SharedPreferenceUtilsKt.remove(sharedPreferencesE, "init_extras");
            return null;
        }
    }

    static InitResponse i(Context context) {
        SharedPreferences sharedPreferencesE = E(context);
        try {
            return InitResponse.parseFrom(Base64.decode(sharedPreferencesE.getString("initData", null), 0));
        } catch (Exception unused) {
            SharedPreferenceUtilsKt.remove(sharedPreferencesE, "initData");
            return null;
        }
    }

    static String j(Context context) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "init_data_session_id", null);
        return strOptStringOrNull != null ? strOptStringOrNull : "";
    }

    static Long k(Context context) {
        return a(E(context), "install_begin_sec");
    }

    static Long l(Context context) {
        return a(E(context), "install_begin_server_sec");
    }

    static Long m(Context context) {
        return a(E(context), "install_referrer_click_sec");
    }

    static Long n(Context context) {
        return a(E(context), "install_referrer_click_server_sec");
    }

    static String o(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "install_referrer_url", null);
    }

    static String p(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "install_version", null);
    }

    static int q(Context context) {
        return E(context).getInt("bid_machine_ifv_last_ttl_session_count", 0);
    }

    static long r(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "last_session_duration", 0L);
    }

    static io.bidmachine.internal.y s(Context context) {
        return io.bidmachine.internal.y.a(Integer.valueOf(SharedPreferenceUtilsKt.optInt(E(context), "restriction_mode", -1)));
    }

    static long t(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "sdk_install_time", 0L);
    }

    static int u(Context context) {
        return SharedPreferenceUtilsKt.optInt(E(context), "session_count", 0);
    }

    static String v(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "ua", null);
    }

    static String w(Context context) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "ua_device_os", null);
    }

    static long x(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "ua_exp", -1L);
    }

    static String y(Context context) {
        String strV = v(context);
        if (TextUtils.isEmpty(strV) || !DeviceUtils.getOsVersion().equals(w(context)) || x(context) <= System.currentTimeMillis()) {
            return null;
        }
        return strV;
    }

    static boolean z(Context context) {
        return E(context).contains("bid_machine_ifv");
    }

    static void c(Context context, long j) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "current_session_duration", Long.valueOf(j));
    }

    static List g(Context context) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "history_version_milestone_list", null);
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            return Collections.emptyList();
        }
        try {
            return f10867a.a(new JSONArray(strOptStringOrNull));
        } catch (Throwable unused) {
            return Collections.emptyList();
        }
    }

    static void b(Context context, String str) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "ua", str);
    }

    static void a(Context context, int i) {
        int iD;
        if (i != 0 && (iD = d(context)) > 0) {
            e(context, MathUtils.nonNegative(iD - i));
        }
    }

    static void b(Context context, long j) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "ua_exp", Long.valueOf(j));
    }

    static long e(Context context) {
        return SharedPreferenceUtilsKt.optLong(E(context), "current_session_duration", 0L);
    }

    static S f(Context context) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(E(context), "current_version_milestone", null);
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            return null;
        }
        try {
            return f10867a.a(new JSONObject(strOptStringOrNull));
        } catch (Throwable unused) {
            return null;
        }
    }

    static void c(Context context) {
        SharedPreferenceUtilsKt.remove(E(context), "init_extras");
    }

    static void c(Context context, String str) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "ua_device_os", str);
    }

    static int d(Context context) {
        return E(context).getInt("bid_machine_ifv_ttl_session_count_remaining", 0);
    }

    static void b(Context context) {
        SharedPreferenceUtilsKt.clear(E(context));
    }

    static void d(Context context, long j) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "last_session_duration", Long.valueOf(j));
    }

    static void a(Context context) {
        d(context, e(context));
    }

    static void a(Context context, InitResponse initResponse, String str) {
        try {
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "initData", Base64.encodeToString(initResponse.toByteArray(), 0));
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "init_data_session_id", str);
        } catch (Exception unused) {
        }
    }

    static void a(Context context, Extras extras) {
        try {
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "init_extras", Base64.encodeToString(extras.toByteArray(), 0));
        } catch (Exception unused) {
        }
    }

    static void a(Context context, String str, long j) {
        b(context, str);
        c(context, DeviceUtils.getOsVersion());
        b(context, j);
    }

    static String a(Context context, String str) {
        return SharedPreferenceUtilsKt.optStringOrNull(E(context), "hw_info_" + str, null);
    }

    static void a(Context context, String str, String str2) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "hw_info_" + str, str2);
    }

    static void a(Context context, long j) {
        SharedPreferenceUtilsKt.putLongOrRemove(E(context), "sdk_install_time", Long.valueOf(j));
    }

    static void a(Context context, S s) {
        SharedPreferenceUtilsKt.putStringOrRemove(E(context), "current_version_milestone", s != null ? f10867a.a(s).toString() : null);
    }

    static void a(Context context, List list) {
        if (list.isEmpty()) {
            SharedPreferenceUtilsKt.remove(E(context), "history_version_milestone_list");
        } else {
            SharedPreferenceUtilsKt.putStringOrRemove(E(context), "history_version_milestone_list", f10867a.a(list).toString());
        }
    }

    static void a(Context context, final C6219n c6219n) {
        SharedPreferenceUtilsKt.edit(E(context), new Function1() { // from class: io.bidmachine.n$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n.a(c6219n, (SharedPreferences.Editor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a(C6219n c6219n, SharedPreferences.Editor editor) {
        SharedPreferenceUtilsKt.putStringOrRemove(editor, "install_referrer_url", c6219n.e());
        SharedPreferenceUtilsKt.putStringOrRemove(editor, "install_version", c6219n.f());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_referrer_click_sec", c6219n.c());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_begin_sec", c6219n.a());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_referrer_click_server_sec", c6219n.d());
        SharedPreferenceUtilsKt.putLongOrRemove(editor, "install_begin_server_sec", c6219n.b());
        SharedPreferenceUtilsKt.putIntOrRemove(editor, "is_google_play_instant", UtilsKt.convertToIntOrNull(c6219n.i()));
        return Unit.INSTANCE;
    }

    static void a(Context context, io.bidmachine.internal.y yVar) {
        if (yVar == null) {
            SharedPreferenceUtilsKt.remove(E(context), "restriction_mode");
        } else {
            SharedPreferenceUtilsKt.putIntOrRemove(E(context), "restriction_mode", Integer.valueOf(yVar.b()));
        }
    }

    private static Long a(SharedPreferences sharedPreferences, String str) {
        long jOptLong = SharedPreferenceUtilsKt.optLong(sharedPreferences, str, -1L);
        if (jOptLong != -1) {
            return Long.valueOf(jOptLong);
        }
        return null;
    }
}
