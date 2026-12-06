package com.inmobi.media;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class D3 implements M3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H3 f5814a;

    public D3(H3 h3) {
        this.f5814a = h3;
    }

    @Override // com.inmobi.media.M3
    public final void a(C4826s3 click) {
        Intrinsics.checkNotNullParameter(click, "click");
        H3 h3 = this.f5814a;
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = click;
        h3.sendMessage(messageObtain);
    }

    @Override // com.inmobi.media.M3
    public final void a(C4826s3 click, B6 b6) throws InterruptedException {
        B6 errorCode = B6.d;
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        X3 x3 = X3.f6258a;
        Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
        String str = "Pinging click (" + click.b + ") via WebView failed ...";
        X3.b(click);
        this.f5814a.b(click);
    }
}
