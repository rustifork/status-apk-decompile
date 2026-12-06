package com.posthog.internal.errortracking;

import com.mbridge.msdk.foundation.entity.b;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ThrowableCoercer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J6\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007¨\u0006\u0014"}, d2 = {"Lcom/posthog/internal/errortracking/ThrowableCoercer;", "", "<init>", "()V", "isInApp", "", "className", "", "inAppIncludes", "", "getThreadId", "", "thread", "Ljava/lang/Thread;", "fromThrowableToPostHogProperties", "", "throwable", "", "releaseIdentifier", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ThrowableCoercer {
    public static final String EXCEPTION_LEVEL_ATTRIBUTE = "$exception_level";
    public static final String EXCEPTION_LEVEL_FATAL = "fatal";

    private final boolean isInApp(String className, List<String> inAppIncludes) {
        if (inAppIncludes.isEmpty()) {
            return true;
        }
        Iterator<T> it = inAppIncludes.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith$default(className, (String) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final long getThreadId(Thread thread) {
        return thread.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map fromThrowableToPostHogProperties$default(ThrowableCoercer throwableCoercer, Throwable th, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return throwableCoercer.fromThrowableToPostHogProperties(th, list, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final Map<String, Object> fromThrowableToPostHogProperties(Throwable throwable, List<String> inAppIncludes, String releaseIdentifier) {
        long threadId;
        String mechanism;
        boolean handled;
        boolean isFatal;
        ?? r21;
        boolean z;
        boolean z2;
        Throwable throwable2 = throwable;
        Intrinsics.checkNotNullParameter(throwable2, "throwable");
        Intrinsics.checkNotNullParameter(inAppIncludes, "inAppIncludes");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        if (throwable2 instanceof PostHogThrowable) {
            PostHogThrowable postHogThrowable = (PostHogThrowable) throwable2;
            handled = postHogThrowable.getHandled();
            isFatal = postHogThrowable.getIsFatal();
            mechanism = postHogThrowable.getMechanism();
            throwable2 = throwable2.getCause();
            threadId = getThreadId(postHogThrowable.getThread());
        } else {
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "currentThread(...)");
            threadId = getThreadId(threadCurrentThread);
            mechanism = "generic";
            handled = true;
            isFatal = false;
        }
        while (throwable2 != null && hashSet.add(throwable2)) {
            arrayList2.add(throwable2);
            throwable2 = throwable2.getCause();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            Package r6 = th.getClass().getPackage();
            String name = th.getClass().getName();
            if (r6 != null) {
                Intrinsics.checkNotNull(name);
                r21 = 0;
                name = StringsKt.replace$default(name, r6.getName() + '.', "", false, 4, (Object) null);
            } else {
                r21 = 0;
            }
            String name2 = r6 != null ? r6.getName() : null;
            StackTraceElement[] stackTrace = th.getStackTrace();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(stackTrace);
            Iterator it2 = it;
            if ((stackTrace.length == 0 ? 1 : r21) == 0) {
                ArrayList arrayList3 = new ArrayList();
                z = handled;
                int length = stackTrace.length;
                ?? r7 = r21;
                while (r7 < length) {
                    StackTraceElement stackTraceElement = stackTrace[r7];
                    ?? r23 = r7;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int i = length;
                    linkedHashMap2.put("module", stackTraceElement.getClassName());
                    boolean z3 = isFatal;
                    linkedHashMap2.put("function", stackTraceElement.getMethodName());
                    linkedHashMap2.put("platform", "java");
                    String str = releaseIdentifier;
                    if (str != null && str.length() != 0) {
                        linkedHashMap2.put("map_id", releaseIdentifier);
                    }
                    if (stackTraceElement.getLineNumber() >= 0) {
                        linkedHashMap2.put("lineno", Integer.valueOf(stackTraceElement.getLineNumber()));
                    }
                    String fileName = stackTraceElement.getFileName();
                    if (fileName != null && fileName.length() > 0) {
                        linkedHashMap2.put(ContentDisposition.Parameters.FileName, fileName);
                    }
                    String className = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                    linkedHashMap2.put("in_app", Boolean.valueOf(isInApp(className, inAppIncludes)));
                    arrayList3.add(linkedHashMap2);
                    length = i;
                    isFatal = z3;
                    r7 = (r23 == true ? 1 : 0) + 1;
                }
                z2 = isFatal;
                if (!arrayList3.isEmpty()) {
                    linkedHashMap.put(b.JSON_KEY_FRAME_ADS, arrayList3);
                    linkedHashMap.put("type", "raw");
                }
            } else {
                z = handled;
                z2 = isFatal;
            }
            Pair[] pairArr = new Pair[3];
            pairArr[r21] = TuplesKt.to("type", name);
            Pair[] pairArr2 = new Pair[3];
            pairArr2[r21] = TuplesKt.to("handled", Boolean.valueOf(z));
            pairArr2[1] = TuplesKt.to("synthetic", Boolean.valueOf((boolean) r21));
            pairArr2[2] = TuplesKt.to("type", mechanism);
            pairArr[1] = TuplesKt.to("mechanism", MapsKt.mapOf(pairArr2));
            pairArr[2] = TuplesKt.to("thread_id", Long.valueOf(threadId));
            Map mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
            String message = th.getMessage();
            if (message != null && message.length() > 0) {
                mapMutableMapOf.put("value", th.getMessage());
            }
            if (name2 != null && name2.length() > 0) {
                mapMutableMapOf.put("module", name2);
            }
            if (!linkedHashMap.isEmpty()) {
                mapMutableMapOf.put("stacktrace", linkedHashMap);
            }
            arrayList.add(mapMutableMapOf);
            it = it2;
            handled = z;
            isFatal = z2;
        }
        Pair[] pairArr3 = new Pair[1];
        pairArr3[0] = TuplesKt.to(EXCEPTION_LEVEL_ATTRIBUTE, isFatal ? EXCEPTION_LEVEL_FATAL : "error");
        Map<String, Object> mapMutableMapOf2 = MapsKt.mutableMapOf(pairArr3);
        if (!arrayList.isEmpty()) {
            mapMutableMapOf2.put("$exception_list", arrayList);
        }
        return mapMutableMapOf2;
    }
}
