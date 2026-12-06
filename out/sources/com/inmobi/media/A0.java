package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Buffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class A0 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdConfig f5753a;
    public C0 b;
    public Iterator c;
    public AdQualityResult d;
    public int e;
    public final /* synthetic */ C0 f;
    public final /* synthetic */ AdConfig g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(C0 c0, AdConfig adConfig, Continuation continuation) {
        super(2, continuation);
        this.f = c0;
        this.g = adConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new A0(this.f, this.g, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new A0(this.f, this.g, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:35|(1:100)|36|(2:98|38)|39|(1:41)|42|43|96|44|(1:46)|47|66) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:90|58|94|59|(1:61)|62|(0)(0)|66) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r2 == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a0, code lost:
    
        if (r4 != r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a2, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x0102, B:62:0x015b], limit reached: 106 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01a0 -> B:69:0x01a3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        C0 c0;
        AdConfig adConfig;
        Iterator it;
        Ab ab;
        Bitmap bitmap;
        Bitmap bitmapDecodeFile;
        C4730oj c4730oj;
        C4730oj c4730oj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.e;
        char c = 2;
        char c2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            J0 j0 = (J0) G0.f5881a.getValue();
            this.e = 1;
            objA = j0.a(this);
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            objA = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AdQualityResult result = this.d;
            it = this.c;
            c0 = this.b;
            adConfig = this.f5753a;
            ResultKt.throwOnFailure(obj);
            char c3 = 1;
            Object objA2 = obj;
            Of of = (Of) objA2;
            C5022z6 c5022z6 = B6.b;
            if (of.c() == 0) {
                return Unit.INSTANCE;
            }
            c0.getClass();
            if (AbstractC4846sn.a(of)) {
                WeakReference weakReference = (WeakReference) c0.c.get(result.getBeaconUrl());
                if (weakReference != null && (c4730oj2 = (C4730oj) weakReference.get()) != null) {
                    c4730oj2.f6621a.h("window.mraidview.broadcastEvent('AdReportSuccess')");
                }
            } else {
                WeakReference weakReference2 = (WeakReference) c0.c.get(result.getBeaconUrl());
                if (weakReference2 != null && (c4730oj = (C4730oj) weakReference2.get()) != null) {
                    c4730oj.f6621a.h("window.mraidview.broadcastEvent('AdReportFailed')");
                }
            }
            C0.a(result);
            c2 = c3;
            if (it.hasNext()) {
                this.f.b.set(c2);
                return Unit.INSTANCE;
            }
            result = (AdQualityResult) it.next();
            C4493ga c4493ga = (C4493ga) If.e.getValue();
            AdConfig.AdQualityConfig config = adConfig.getAdQuality();
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(config, "config");
            String url = result.getBeaconUrl();
            Intrinsics.checkNotNullParameter(url, "url");
            String beaconUrl = result.getBeaconUrl();
            JSONObject jSONObject = new JSONObject();
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            if (Ki.f5988a) {
                Pair pair = TuplesKt.to("d-build-v", Build.ID);
                Pair pair2 = TuplesKt.to("os-v", Build.VERSION.RELEASE);
                c3 = c2;
                Pair pair3 = TuplesKt.to("d-build-model", Build.MODEL);
                Pair[] pairArr = new Pair[3];
                pairArr[0] = pair;
                pairArr[c3] = pair2;
                pairArr[c] = pair3;
                Map mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
                String strB = Ki.b();
                if (strB != null) {
                    if (StringsKt.isBlank(strB)) {
                        strB = null;
                    }
                    if (strB != null) {
                        mapMutableMapOf.put("d-wv-v", strB);
                    }
                }
                for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!jSONObject.has(str)) {
                        jSONObject.put(str, str2);
                    }
                }
            } else {
                c3 = c2;
            }
            if (result.getImageLocation().length() > 0) {
                Buffer buffer = new Buffer();
                try {
                } catch (FileNotFoundException unused) {
                    bitmapDecodeFile = null;
                } catch (Throwable th) {
                    th = th;
                    bitmap = null;
                }
                bitmapDecodeFile = BitmapFactory.decodeFile(result.getImageLocation());
                if (bitmapDecodeFile != null) {
                    try {
                    } catch (FileNotFoundException unused2) {
                        Intrinsics.checkNotNullParameter(buffer, "<this>");
                        buffer.close();
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile.recycle();
                        }
                        if (jSONObject.length() <= 0) {
                        }
                        Mf mf = new Mf(beaconUrl, null, new Cm(2000L, 2000L, 5000L), ab, new C4391ck(config.getRetryInterval(), config.getMaxRetries()), 2);
                        this.f5753a = adConfig;
                        this.b = c0;
                        this.c = it;
                        this.d = result;
                        c = 2;
                        this.e = 2;
                        objA2 = c4493ga.f6446a.a(mf, this);
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = bitmapDecodeFile;
                        Intrinsics.checkNotNullParameter(buffer, "<this>");
                        try {
                            buffer.close();
                        } catch (IOException unused3) {
                        }
                        if (bitmap == null) {
                            throw th;
                        }
                        bitmap.recycle();
                        throw th;
                    }
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, buffer.outputStream());
                }
                if (!buffer.exhausted()) {
                    jSONObject.put("screenshotImageByte", AbstractC4487g4.a(buffer));
                }
                Ab ab2 = new Ab(jSONObject);
                Intrinsics.checkNotNullParameter(buffer, "<this>");
                buffer.close();
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.recycle();
                }
                ab = ab2;
                Mf mf2 = new Mf(beaconUrl, null, new Cm(2000L, 2000L, 5000L), ab, new C4391ck(config.getRetryInterval(), config.getMaxRetries()), 2);
                this.f5753a = adConfig;
                this.b = c0;
                this.c = it;
                this.d = result;
                c = 2;
                this.e = 2;
                objA2 = c4493ga.f6446a.a(mf2, this);
            }
            ab = jSONObject.length() <= 0 ? new Ab(jSONObject) : null;
            Mf mf22 = new Mf(beaconUrl, null, new Cm(2000L, 2000L, 5000L), ab, new C4391ck(config.getRetryInterval(), config.getMaxRetries()), 2);
            this.f5753a = adConfig;
            this.b = c0;
            this.c = it;
            this.d = result;
            c = 2;
            this.e = 2;
            objA2 = c4493ga.f6446a.a(mf22, this);
        }
        AdConfig adConfig2 = this.g;
        c0 = this.f;
        adConfig = adConfig2;
        it = ((List) objA).iterator();
        if (it.hasNext()) {
        }
    }
}
