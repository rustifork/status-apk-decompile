package com.posthog.internal;

import com.posthog.PostHogConfig;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0003H\u0007\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0014\u0010\r\u001a\u00020\b*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0014\u0010\u0011\u001a\u00020\b*\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\f\u0010\u0013\u001a\u00020\b*\u00020\u0014H\u0007\u001a,\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00162\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001aH\u0000\u001a\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0002¨\u0006\u001d"}, d2 = {"isRequestCanceled", "", "throwable", "", "noInternetAvailable", "isConnectionTimeout", "isNetworkingError", "deleteSafely", "", "Ljava/io/File;", "config", "Lcom/posthog/PostHogConfig;", "existsSafely", "submitSyncSafely", "Ljava/util/concurrent/ExecutorService;", "run", "Ljava/lang/Runnable;", "executeSafely", "Ljava/util/concurrent/Executor;", "interruptSafely", "Ljava/lang/Thread;", "sortMapRecursively", "Ljava/util/SortedMap;", "", "", "map", "", "sortValueRecursively", "value", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogUtilsKt {
    private static final boolean isRequestCanceled(Throwable th) {
        if (th instanceof IOException) {
            String message = th.getMessage();
            if (message != null ? message.contentEquals("Canceled") : false) {
                return true;
            }
        }
        return th instanceof InterruptedIOException;
    }

    private static final boolean noInternetAvailable(Throwable th) {
        return th instanceof UnknownHostException;
    }

    private static final boolean isConnectionTimeout(Throwable th) {
        return th instanceof SocketTimeoutException;
    }

    public static final boolean isNetworkingError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return isConnectionTimeout(th) || noInternetAvailable(th) || isRequestCanceled(th);
    }

    public static final void deleteSafely(File file, PostHogConfig config) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            file.delete();
        } catch (Throwable th) {
            config.getLogger().log("Error deleting the file " + file.getName() + ": " + th + '.');
        }
    }

    public static final boolean existsSafely(File file, PostHogConfig config) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            return file.exists();
        } catch (Throwable th) {
            config.getLogger().log("Error deleting the file " + file.getName() + ": " + th + '.');
            return false;
        }
    }

    public static final void submitSyncSafely(ExecutorService executorService, Runnable run) {
        Intrinsics.checkNotNullParameter(executorService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        try {
            executorService.submit(run).get();
        } catch (Throwable unused) {
        }
    }

    public static final void executeSafely(Executor executor, Runnable run) {
        Intrinsics.checkNotNullParameter(executor, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        try {
            executor.execute(run);
        } catch (Throwable unused) {
        }
    }

    public static final void interruptSafely(Thread thread) {
        Intrinsics.checkNotNullParameter(thread, "<this>");
        try {
            thread.interrupt();
        } catch (Throwable unused) {
        }
    }

    public static final SortedMap<String, Object> sortMapRecursively(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        SortedMap<String, Object> sortedMapSortedMapOf = MapsKt.sortedMapOf(new Pair[0]);
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            sortedMapSortedMapOf.put(entry.getKey(), sortValueRecursively(entry.getValue()));
        }
        return sortedMapSortedMapOf;
    }

    private static final Object sortValueRecursively(Object obj) {
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                if (!(obj instanceof Object[])) {
                    return obj;
                }
                Object[] objArr = (Object[]) obj;
                ArrayList arrayList = new ArrayList(objArr.length);
                for (Object obj2 : objArr) {
                    arrayList.add(sortValueRecursively(obj2));
                }
                return arrayList;
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(sortValueRecursively(it.next()));
            }
            return arrayList2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            if (entry.getKey() instanceof String) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return sortMapRecursively(linkedHashMap);
    }
}
