package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.URLUtil;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes13.dex */
public final class Zk extends AbstractC4883u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6316a;
    public final Z9 b;
    public final String c;

    public Zk(Context context, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6316a = context;
        this.b = z9;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.c = "Static-Companion-" + string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Zk zk, String str, C4732ol c4732ol, ContinuationImpl continuationImpl) {
        Wk wk;
        zk.getClass();
        if (continuationImpl instanceof Wk) {
            wk = (Wk) continuationImpl;
            int i = wk.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wk.e = i - Integer.MIN_VALUE;
            } else {
                wk = new Wk(zk, continuationImpl);
            }
        }
        Object objWithContext = wk.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wk.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            Yk yk = new Yk(zk, null);
            wk.f6253a = str;
            wk.b = c4732ol;
            wk.e = 1;
            objWithContext = BuildersKt.withContext(main, yk, wk);
            if (objWithContext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
            return Unit.INSTANCE;
        }
        c4732ol = wk.b;
        str = wk.f6253a;
        ResultKt.throwOnFailure(objWithContext);
        CoroutineDispatcher io2 = Dispatchers.getIO();
        Xk xk = new Xk(c4732ol, zk, str, (Bitmap.Config) objWithContext, null);
        wk.f6253a = null;
        wk.b = null;
        wk.e = 2;
    }

    public final Object a(Xj xj, C4599k4 c4599k4) throws C4384cd {
        if (URLUtil.isNetworkUrl(xj.f6272a)) {
            return BuildersKt.withContext(Dispatchers.getMain(), new Vk(this, xj, null), c4599k4);
        }
        throw new C4384cd("Companion Invalid Resource Error");
    }
}
