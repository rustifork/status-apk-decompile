package io.bidmachine.analytics.internal.A;

import android.util.Base64;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.b.C6093a;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.Flushable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final C1746a e = new C1746a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.A.c f10087a;
    private final String b;
    private final f c;
    private final C6093a d;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.A.a$a, reason: collision with other inner class name */
    public static final class C1746a {
        public /* synthetic */ C1746a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1746a() {
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f10088a;
        int c;

        b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f10088a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a(this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class c extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10089a;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.A.a$c$a, reason: collision with other inner class name */
        static final class C1747a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10090a;
            final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1747a(a aVar, Continuation continuation) {
                super(2, continuation);
                this.b = aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C1747a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C1747a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10090a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a aVar = this.b;
                return aVar.a(aVar.d, this.b.b());
            }
        }

        c(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM15024constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10089a;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (a.this.d == null) {
                            Result.Companion companion = Result.INSTANCE;
                            return Result.m15023boximpl(Result.m15024constructorimpl(a.this.a()));
                        }
                        CoroutineDispatcher coroutineDispatcherB = a.this.c.b();
                        C1747a c1747a = new C1747a(a.this, null);
                        this.f10089a = 1;
                        obj = BuildersKt.withContext(coroutineDispatcherB, c1747a, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    byte[] bArr = (byte[]) obj;
                    a aVar = a.this;
                    aVar.a(aVar.b, bArr);
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(a.this.a());
                } catch (Throwable unused) {
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m15023boximpl(Result.m15024constructorimpl(a.this.a()));
                }
            } catch (Throwable th) {
                Result.Companion companion4 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m15023boximpl(objM15024constructorimpl);
        }
    }

    public a(io.bidmachine.analytics.internal.A.c cVar, String str, f fVar, C6093a c6093a) {
        this.f10087a = cVar;
        this.b = str;
        this.c = fVar;
        this.d = c6093a;
    }

    public abstract a a();

    public abstract byte[] b();

    private final int b(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.c = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objWithContext = bVar.f10088a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            c cVar = new c(null);
            bVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, cVar, bVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] a(C6093a c6093a, byte[] bArr) {
        if (bArr != null) {
            return io.bidmachine.analytics.internal.b.b.a(bArr, c6093a);
        }
        return null;
    }

    public /* synthetic */ a(io.bidmachine.analytics.internal.A.c cVar, String str, f fVar, C6093a c6093a, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, str, fVar, (i & 8) != 0 ? BidMachineAnalytics.INSTANCE.getEncryptionManager$bidmachine_android_sdk_j_3_7_1() : c6093a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[Catch: all -> 0x00bb, TryCatch #2 {all -> 0x00bb, blocks: (B:4:0x0013, B:6:0x0029, B:8:0x003d, B:11:0x0041, B:14:0x0051, B:19:0x005e, B:21:0x0067, B:22:0x006e, B:23:0x006f, B:33:0x0087, B:42:0x00a0, B:43:0x00b6, B:35:0x008b, B:37:0x0093, B:39:0x0099), top: B:55:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, byte[] bArr) throws Throwable {
        URLConnection uRLConnection = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                this.f10087a.a(httpURLConnection);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(40000);
                httpURLConnection.setReadTimeout(40000);
                C6093a c6093a = this.d;
                if (c6093a != null) {
                    httpURLConnection.setRequestProperty("bm-data", Base64.encodeToString(c6093a.a().b(), 2));
                }
                if (bArr != null && bArr.length != 0) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        try {
                            bufferedOutputStream2.write(bArr);
                            g.a((Flushable) bufferedOutputStream2);
                            g.a((Closeable) bufferedOutputStream2);
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                Result.m15023boximpl(g.a((Flushable) bufferedOutputStream));
                            }
                            if (bufferedOutputStream != null) {
                                Result.m15023boximpl(g.a((Closeable) bufferedOutputStream));
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                int iB = b(httpURLConnection);
                if (iB != 200 && iB != 204) {
                    if (iB == 305 || iB == 307 || iB == 308) {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField != null && headerField.length() > 0) {
                            a(headerField, bArr);
                            a(httpURLConnection);
                            return;
                        }
                    } else {
                        switch (iB) {
                        }
                    }
                    throw new IllegalStateException(("Invalid response code: " + iB).toString());
                }
                a(httpURLConnection);
            } catch (Throwable th3) {
                th = th3;
                uRLConnection = httpURLConnection;
                a(uRLConnection);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private final Object a(URLConnection uRLConnection) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).disconnect();
            }
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }
}
