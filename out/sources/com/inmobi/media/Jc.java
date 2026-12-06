package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public final class Jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5962a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final WeakReference f;
    public final AtomicBoolean g;

    public Jc(Context context, String url, long j, long j2, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f5962a = url;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        WeakReference weakReference = new WeakReference(context);
        this.f = weakReference;
        this.g = new AtomicBoolean(false);
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            CoroutineScope coroutineScope = Sc.f6162a;
            Rc.a(new Ic(this, context2, null));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r7 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, ContinuationImpl continuationImpl) {
        Fc fc;
        Context context2;
        Iterator it;
        if (continuationImpl instanceof Fc) {
            fc = (Fc) continuationImpl;
            int i = fc.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fc.e = i - Integer.MIN_VALUE;
            } else {
                fc = new Fc(this, continuationImpl);
            }
        }
        Object objA = fc.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fc.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (this.g.get()) {
                return Unit.INSTANCE;
            }
            C4973xc c4973xc = (C4973xc) AbstractC5000yc.f6838a.getValue();
            fc.f5867a = context;
            fc.e = 1;
            objA = c4973xc.a(fc);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = fc.b;
                context2 = fc.f5867a;
                ResultKt.throwOnFailure(objA);
                while (it.hasNext()) {
                    C4779qc c4779qc = (C4779qc) it.next();
                    String str = this.f5962a;
                    fc.f5867a = context2;
                    fc.b = it;
                    fc.e = 2;
                    if (b(str, c4779qc, fc) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            context = fc.f5867a;
            ResultKt.throwOnFailure(objA);
        }
        context2 = context;
        it = ((List) objA).iterator();
        while (it.hasNext()) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0115 -> B:55:0x011c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object b(java.lang.String r25, com.inmobi.media.C4779qc r26, kotlin.coroutines.jvm.internal.ContinuationImpl r27) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Jc.b(java.lang.String, com.inmobi.media.qc, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String url, C4779qc data, ContinuationImpl continuationImpl) {
        Gc gc;
        if (continuationImpl instanceof Gc) {
            gc = (Gc) continuationImpl;
            int i = gc.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gc.c = i - Integer.MIN_VALUE;
            } else {
                gc = new Gc(this, continuationImpl);
            }
        }
        Object obj = gc.f5893a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gc.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C4493ga c4493ga = (C4493ga) If.h.getValue();
            Intrinsics.checkNotNullParameter(url, "loggingUrl");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(url, "url");
            Mf mf = new Mf(url, null, null, new C4858t7(data.f6657a), null, 54);
            gc.c = 1;
            Object objA = c4493ga.f6446a.a(mf, gc);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r7.a(r6, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        if (r7 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b7 -> B:38:0x00ba). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4779qc c4779qc, ContinuationImpl continuationImpl) {
        Ec ec;
        List listEmptyList;
        Iterator it;
        String[] list;
        if (continuationImpl instanceof Ec) {
            ec = (Ec) continuationImpl;
            int i = ec.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ec.e = i - Integer.MIN_VALUE;
            } else {
                ec = new Ec(this, continuationImpl);
            }
        }
        Object objB = ec.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ec.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            Tc.a(c4779qc.f6657a);
            C4973xc c4973xc = (C4973xc) AbstractC5000yc.f6838a.getValue();
            String str = c4779qc.f6657a;
            ec.e = 1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = ec.b;
                it = ec.f5845a;
                ResultKt.throwOnFailure(objB);
                if (!((Boolean) objB).booleanValue()) {
                    Tc.a(str2);
                }
                if (it.hasNext()) {
                    str2 = (String) it.next();
                    C4973xc c4973xc2 = (C4973xc) AbstractC5000yc.f6838a.getValue();
                    ec.f5845a = it;
                    ec.b = str2;
                    ec.e = 2;
                    objB = c4973xc2.b(str2, ec);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objB);
        }
        Context context = (Context) this.f.get();
        if (context != null) {
            CoroutineScope coroutineScope = Sc.f6162a;
            String directoryPath = Rc.a(context);
            Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
            File file = new File(directoryPath);
            if (!file.exists() || !file.isDirectory() || (list = file.list()) == null || (listEmptyList = ArraysKt.toList(list)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            it = listEmptyList.iterator();
            if (it.hasNext()) {
            }
        }
        return Unit.INSTANCE;
    }
}
