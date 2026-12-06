package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes13.dex */
public final class H3 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5907a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H3(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    public final void a(C4826s3 c4826s3) throws InterruptedException {
        X3 x3 = X3.f6258a;
        Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
        String str = "Retry attemps exhausted for click (" + c4826s3.b + ")";
        b(c4826s3);
        X3 x32 = X3.f6258a;
        X3.a(c4826s3, "RETRY_EXHAUSTED");
        BuildersKt__BuildersKt.runBlocking$default(null, new F3(c4826s3, null), 1, null);
        X3.f.remove(c4826s3);
        if (X3.f.isEmpty()) {
            BuildersKt__BuildersKt.runBlocking$default(null, new G3(this, null), 1, null);
        }
    }

    public final void b(C4826s3 c4826s3) {
        int iIndexOf = CollectionsKt.indexOf((List<? extends C4826s3>) X3.f, c4826s3);
        if (-1 != iIndexOf) {
            C4826s3 c4826s32 = (C4826s3) X3.f.get(iIndexOf == X3.f.size() + (-1) ? 0 : iIndexOf + 1);
            Message messageObtain = Message.obtain();
            messageObtain.what = c4826s32.e ? 3 : 2;
            messageObtain.obj = c4826s32;
            X3 x3 = X3.f6258a;
            long pingInterval = X3.c().getPingInterval() * 1000;
            if (System.currentTimeMillis() - c4826s32.g < pingInterval) {
                sendMessageDelayed(messageObtain, pingInterval);
            } else {
                sendMessage(messageObtain);
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (X3.h.get()) {
            try {
                int i = msg.what;
                int i2 = 3;
                if (i == 1) {
                    X3 x3 = X3.f6258a;
                    if (X3.e()) {
                        AdConfig.ImaiConfig imaiConfigC = X3.c();
                        C4937w3 c4937w3 = (C4937w3) X3.b.getValue();
                        List list = (List) BuildersKt__BuildersKt.runBlocking$default(null, new A3(c4937w3, imaiConfigC, null), 1, null);
                        X3.f = list;
                        if (list.isEmpty()) {
                            BuildersKt__BuildersKt.runBlocking$default(null, new B3(c4937w3, this, imaiConfigC, null), 1, null);
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                        for (C4826s3 c4826s3 : X3.f) {
                            X3 x32 = X3.f6258a;
                            Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                            String str = c4826s3.b;
                        }
                        C4826s3 c4826s32 = (C4826s3) X3.f.get(0);
                        Message messageObtain = Message.obtain();
                        if (!c4826s32.e) {
                            i2 = 2;
                        }
                        messageObtain.what = i2;
                        messageObtain.obj = c4826s32;
                        long jCurrentTimeMillis = System.currentTimeMillis() - c4826s32.g;
                        if (jCurrentTimeMillis < imaiConfigC.getPingInterval() * 1000) {
                            sendMessageDelayed(messageObtain, ((long) (imaiConfigC.getPingInterval() * 1000)) - jCurrentTimeMillis);
                            return;
                        } else {
                            sendMessage(messageObtain);
                            return;
                        }
                    }
                    return;
                }
                if (i == 2) {
                    if (Sf.a() != null) {
                        X3.g.set(false);
                        X3 x33 = X3.f6258a;
                        X3.g();
                        return;
                    }
                    Object obj = msg.obj;
                    X3 x34 = X3.f6258a;
                    AdConfig.ImaiConfig imaiConfigC2 = X3.c();
                    if (!(obj instanceof C4826s3)) {
                        Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                        return;
                    }
                    if (((C4826s3) obj).f != 0) {
                        C4826s3 c4826s33 = (C4826s3) obj;
                        long pingCacheExpiry = imaiConfigC2.getPingCacheExpiry();
                        c4826s33.getClass();
                        if (System.currentTimeMillis() - c4826s33.h <= pingCacheExpiry * ((long) 1000)) {
                            int maxRetries = (imaiConfigC2.getMaxRetries() - ((C4826s3) obj).f) + 1;
                            if (maxRetries == 0) {
                                Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                                String str2 = "Pinging click (" + ((C4826s3) obj).b + ") over HTTP";
                            } else {
                                Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                                String str3 = "Retry attempt #" + maxRetries + " for click (" + ((C4826s3) obj).b + ") over HTTP";
                            }
                            BuildersKt__BuildersKt.runBlocking$default(null, new C3((C4826s3) obj, this, null), 1, null);
                            return;
                        }
                    }
                    a((C4826s3) obj);
                    return;
                }
                if (i != 3) {
                    if (i != 4) {
                        Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                        String str4 = "Unhandled message ( " + msg.what + " ) in pingHandler";
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    Object obj2 = msg.obj;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.inmobi.ads.core.Click");
                    C4826s3 click = (C4826s3) obj2;
                    Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                    String str5 = "Processing click (" + click.b + ") completed";
                    LinkedHashMap linkedHashMap = X3.j;
                    C4342b0 c4342b0 = (C4342b0) linkedHashMap.get(Integer.valueOf(click.f6700a));
                    if (c4342b0 != null) {
                        Intrinsics.checkNotNullParameter(click, "click");
                        c4342b0.f6345a.a(c4342b0.b);
                    }
                    linkedHashMap.remove(Integer.valueOf(click.f6700a));
                    BuildersKt__BuildersKt.runBlocking$default(null, new E3(click, this, null), 1, null);
                    return;
                }
                if (Sf.a() != null) {
                    X3.g.set(false);
                    X3 x35 = X3.f6258a;
                    X3.g();
                    return;
                }
                Object obj3 = msg.obj;
                X3 x36 = X3.f6258a;
                AdConfig.ImaiConfig imaiConfigC3 = X3.c();
                if (!(obj3 instanceof C4826s3)) {
                    Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                    return;
                }
                if (((C4826s3) obj3).f != 0) {
                    C4826s3 c4826s34 = (C4826s3) obj3;
                    long pingCacheExpiry2 = imaiConfigC3.getPingCacheExpiry();
                    c4826s34.getClass();
                    if (System.currentTimeMillis() - c4826s34.h <= pingCacheExpiry2 * ((long) 1000)) {
                        int maxRetries2 = (imaiConfigC3.getMaxRetries() - ((C4826s3) obj3).f) + 1;
                        if (maxRetries2 == 0) {
                            Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                            String str6 = "Pinging click (" + ((C4826s3) obj3).b + ") in WebView";
                        } else {
                            Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                            String str7 = "Retry attempt #" + maxRetries2 + " for click (" + ((C4826s3) obj3).b + ") using WebView";
                        }
                        new J3(new D3(this)).a((C4826s3) obj3);
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                }
                a((C4826s3) obj3);
            } catch (Exception e) {
                X3 x37 = X3.f6258a;
                Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
                String str8 = "SDK encountered unexpected error in processing ping; " + e.getMessage();
            }
        }
    }
}
