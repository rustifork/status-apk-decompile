package com.inmobi.media;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.facebook.react.devsupport.StackTraceHelper;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.core.config.models.CrashConfig;
import com.inmobi.sdk.InMobiSdk;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4903un {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineScope f6756a;
    public static final Regex b;
    public static final Set c;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f6756a = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceNewSingleThreadExecutor).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        b = new Regex("com\\.inmobi\\.(adquality|ads|commons|compliance|constants|logging|media|sdk|signals|unification|unifiedId)");
        Method[] declaredMethods = PublisherCallbacks.class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            arrayList.add(method.getName());
        }
        c = CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00be A[Catch: all -> 0x00cd, TryCatch #3 {all -> 0x00cd, blocks: (B:27:0x00a2, B:29:0x00be, B:30:0x00c5), top: B:38:0x00a2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(Thread thread, Throwable error) {
        String strA;
        Intrinsics.checkNotNullParameter(error, "error");
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("name", error.getClass().getSimpleName());
                jSONObject.put("message", error.getMessage());
                if (thread != null) {
                    jSONObject.put("thread", thread.getName());
                }
                StackTraceElement[] stackTrace = error.getStackTrace();
                Intrinsics.checkNotNull(stackTrace);
                boolean zB = b(stackTrace);
                if (zB) {
                    int maxStackFrames = Ba.a().getCrashConfig().getMaxStackFrames();
                    if (maxStackFrames < 1 || maxStackFrames > 1024) {
                        maxStackFrames = 64;
                    }
                    strA = a(stackTrace, maxStackFrames);
                } else {
                    strA = "";
                }
                jSONObject.put(StackTraceHelper.STACK_KEY, strA);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ba.a(jSONObject, zB, jCurrentTimeMillis);
                CrashConfig crashConfig = AbstractC4583jg.f6512a;
                AbstractC4583jg.a(jSONObject, error instanceof OutOfMemoryError, zB, jCurrentTimeMillis);
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            } catch (Throwable unused) {
                return "{\"name\":\"unknown\",\"message\":\"crash report serialization failed\",\"stack\":\"[unavailable]\"}";
            }
        } catch (OutOfMemoryError unused2) {
            String string2 = jSONObject.toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        } catch (JSONException e) {
            String str = "JSONException: " + e;
            if (jSONObject.has("name") && jSONObject.has("message")) {
                try {
                    String string3 = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    return string3;
                } catch (Throwable unused3) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", error.getClass().getSimpleName());
                    jSONObject2.put("message", error.getMessage());
                    jSONObject2.put(StackTraceHelper.STACK_KEY, "[unavailable]");
                    if (thread != null) {
                        jSONObject2.put("thread", thread.getName());
                    }
                    String string4 = jSONObject2.toString();
                    Intrinsics.checkNotNull(string4);
                    return string4;
                }
            }
            try {
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("name", error.getClass().getSimpleName());
                jSONObject22.put("message", error.getMessage());
                jSONObject22.put(StackTraceHelper.STACK_KEY, "[unavailable]");
                if (thread != null) {
                }
                String string42 = jSONObject22.toString();
                Intrinsics.checkNotNull(string42);
                return string42;
            } catch (Throwable unused4) {
                return "{\"name\":\"unknown\",\"message\":\"crash report serialization failed\",\"stack\":\"[unavailable]\"}";
            }
        }
    }

    public static final boolean b(StackTraceElement[] stackTraceElementArr) {
        Intrinsics.checkNotNullParameter(stackTraceElementArr, "<this>");
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length && !a(stackTraceElementArr[i], InMobiInterstitial.a.class.getSuperclass()) && !a(stackTraceElementArr[i], InMobiInterstitial.a.class) && !a(stackTraceElementArr[i], Hd.class) && !a(stackTraceElementArr[i], InMobiBanner.a.class) && !a(stackTraceElementArr[i], InMobiBanner.a.class.getSuperclass()) && (!Intrinsics.areEqual(stackTraceElementArr[i].getClassName(), InMobiSdk.class.getName()) || !Intrinsics.areEqual(stackTraceElementArr[i].getMethodName(), "fireListener")); i++) {
            String className = stackTraceElementArr[i].getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            String name = C4856t5.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.contains$default((CharSequence) className, (CharSequence) name, false, 2, (Object) null)) {
                break;
            }
            String className2 = stackTraceElementArr[i].getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
            if (b.containsMatchIn(className2)) {
                return true;
            }
        }
        return false;
    }

    public static final String a(String message, String trace) {
        Intrinsics.checkNotNullParameter("AppExitEvent", "name");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(trace, "trace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "AppExitEvent");
            jSONObject.put("message", message);
            jSONObject.put(StackTraceHelper.STACK_KEY, trace);
        } catch (JSONException e) {
            String str = "JSONException: " + e;
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String a(StackTraceElement[] stackTrace) {
        Intrinsics.checkNotNullParameter("Blocked", "name");
        Intrinsics.checkNotNullParameter("MainThreadBlocked", "message");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "Blocked");
            jSONObject.put("message", "MainThreadBlocked");
            int maxStackFrames = Ba.a().getCrashConfig().getMaxStackFrames();
            if (maxStackFrames < 1 || maxStackFrames > 1024) {
                maxStackFrames = 64;
            }
            jSONObject.put(StackTraceHelper.STACK_KEY, a(stackTrace, maxStackFrames));
        } catch (JSONException e) {
            String str = "JSONException: " + e;
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String a(StackTraceElement[] stackTraceElementArr, int i) {
        Intrinsics.checkNotNullParameter(stackTraceElementArr, "<this>");
        if (i > 0 && stackTraceElementArr.length != 0) {
            int length = stackTraceElementArr.length;
            int iMin = Math.min(i, length);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(stackTraceElementArr[i2].toString()).append('\n');
            }
            if (iMin < length) {
                sb.append("...[truncated: " + iMin + DomExceptionUtils.SEPARATOR + length + " frames shown]");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static final boolean a(Ca ca) {
        Intrinsics.checkNotNullParameter(ca, "<this>");
        if (ca instanceof C4884u5) {
            StackTraceElement[] stackTraceElementArr = ((C4884u5) ca).g;
            if (stackTraceElementArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stackTrace");
                stackTraceElementArr = null;
            }
            return b(stackTraceElementArr);
        }
        if (ca instanceof T1) {
            T1 t1 = (T1) ca;
            if (t1.g != 6) {
                return false;
            }
            return b.containsMatchIn(t1.h);
        }
        if (ca instanceof C4652lq) {
            return b(((C4652lq) ca).g);
        }
        return false;
    }

    public static final boolean a(StackTraceElement stackTraceElement, Class cls) {
        Intrinsics.checkNotNullParameter(stackTraceElement, "<this>");
        return cls != null && Intrinsics.areEqual(stackTraceElement.getClassName(), cls.getName()) && c.contains(stackTraceElement.getMethodName());
    }

    public static final void a(Function1 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        BuildersKt__Builders_commonKt.launch$default(f6756a, null, null, new C4790qn(runnable, null), 3, null);
    }
}
