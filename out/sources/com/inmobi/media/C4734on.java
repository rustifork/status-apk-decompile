package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;

/* JADX INFO: renamed from: com.inmobi.media.on, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4734on implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Call f6624a;

    public C4734on(Call call) {
        this.f6624a = call;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f6624a.cancel();
        return Unit.INSTANCE;
    }
}
