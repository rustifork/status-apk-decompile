package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.webkit.WebResourceResponse;
import android.widget.RelativeLayout;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: renamed from: com.inmobi.media.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4487g4 {
    public static final boolean a(String str) {
        return str != null && str.length() > 0;
    }

    public static final int b(float f) {
        try {
            return MathKt.roundToInt(f);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final int c(float f) {
        try {
            return (int) (f / AbstractC4601k6.b());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final WebResourceResponse a(InputStream inputStream, String mimeType) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "*"));
        Y5.f6284a.getClass();
        return Y5.x() ? new WebResourceResponse(mimeType, "UTF-8", 200, "OK", mapMapOf, inputStream) : new WebResourceResponse(mimeType, "UTF-8", inputStream);
    }

    public static final int a(int i) {
        try {
            return (int) (i / AbstractC4601k6.b());
        } catch (Exception unused) {
            return i;
        }
    }

    public static final float a(float f) {
        return b(f * 10.0f) / 10.0f;
    }

    public static final String a(BufferedSource bufferedSource, int i) {
        Intrinsics.checkNotNullParameter("\"main\"", "startMarker");
        Intrinsics.checkNotNullParameter("ZygoteInit.java", "endMarker");
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (bufferedSource != null) {
                int i2 = i;
                boolean z = false;
                do {
                    try {
                        String utf8Line = bufferedSource.readUtf8Line();
                        if (utf8Line == null) {
                            break;
                        }
                        if (i > 0 && !z) {
                            sb2.append(utf8Line).append("\n");
                            i--;
                        }
                        if (StringsKt.startsWith$default(utf8Line, "\"main\"", false, 2, (Object) null)) {
                            StringsKt.clear(sb2);
                            z = true;
                        }
                        if (z) {
                            i2--;
                            sb.append(utf8Line).append("\n");
                        }
                        if (StringsKt.contains$default((CharSequence) utf8Line, (CharSequence) "ZygoteInit.java", false, 2, (Object) null)) {
                            break;
                        }
                    } catch (IOException e) {
                        Log.e("CommonExt", "Error reading from input stream", e);
                    }
                } while (i2 > 0);
            }
            if (sb.length() == 0) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (bufferedSource != null) {
                    try {
                        bufferedSource.close();
                    } catch (IOException unused) {
                    }
                }
                return string;
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (bufferedSource != null) {
                Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
                try {
                    bufferedSource.close();
                } catch (IOException unused2) {
                }
            }
            return string2;
        } finally {
            if (bufferedSource != null) {
                Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
                try {
                    bufferedSource.close();
                } catch (IOException unused3) {
                }
            }
        }
    }

    public static final boolean a(Context context) {
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Y5.f6284a.getClass();
        if (Build.VERSION.SDK_INT < 35) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
            applicationInfo = packageInfo.applicationInfo;
        } catch (Exception unused) {
        }
        int i = applicationInfo != null ? applicationInfo.targetSdkVersion : -1;
        return i >= 35;
    }

    public static final void a(Kq kq, RelativeLayout.LayoutParams layoutParams, Hg orientation) {
        Intrinsics.checkNotNullParameter(kq, "<this>");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        kq.getClass();
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Jq jq = (Jq) kq.f5995a.get(orientation);
        int i = jq != null ? jq.f5971a : 0;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Jq jq2 = (Jq) kq.f5995a.get(orientation);
        int i2 = jq2 != null ? jq2.c : 0;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Jq jq3 = (Jq) kq.f5995a.get(orientation);
        layoutParams.setMargins(i, 0, i2, jq3 != null ? jq3.d : 0);
    }

    public static final String a(HashMap map) {
        String strEncode;
        String strEncode2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String string = StringsKt.trim((CharSequence) entry.getValue()).toString();
            if (string.length() != 0) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Locale locale = Locale.US;
                try {
                    strEncode = URLEncoder.encode(str, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                } catch (UnsupportedEncodingException unused) {
                    strEncode = "";
                }
                try {
                    strEncode2 = URLEncoder.encode(string, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
                } catch (UnsupportedEncodingException unused2) {
                    strEncode2 = "";
                }
                String str2 = String.format(locale, "%s=%s", Arrays.copyOf(new Object[]{strEncode, strEncode2}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb.append(str2);
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static final String a(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        String strEncodeToString = Base64.encodeToString(buffer.readByteArray(), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static final void a(CoroutineScope coroutineScope) {
        if (coroutineScope == null || coroutineScope.getCoroutineContext().get(Job.INSTANCE) == null) {
            return;
        }
        try {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        } catch (Exception unused) {
        }
    }

    public static final Job a(CoroutineScope coroutineScope, long j, long j2, Function1 action) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C4375c4(j, action, j2, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Oi oi, Function1 function1, Continuation continuation) {
        C4430e4 c4430e4;
        if (continuation instanceof C4430e4) {
            c4430e4 = (C4430e4) continuation;
            int i = c4430e4.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4430e4.b = i - Integer.MIN_VALUE;
            } else {
                c4430e4 = new C4430e4(continuation);
            }
        }
        Object obj = c4430e4.f6406a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4430e4.b;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                C4459f4 c4459f4 = new C4459f4(function1, null);
                c4430e4.b = 1;
                if (oi.a(c4459f4, c4430e4) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (IllegalStateException e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
        }
        return Unit.INSTANCE;
    }

    public static final Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter filter) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(filter, "filter");
        try {
            Y5.f6284a.getClass();
            if (Build.VERSION.SDK_INT >= 33) {
                return context.registerReceiver(broadcastReceiver, filter, 2);
            }
            return context.registerReceiver(broadcastReceiver, filter);
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
            return null;
        }
    }
}
