package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.f6;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes9.dex */
public abstract class k5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.l f4823a;
    protected final String b;
    protected final com.applovin.impl.sdk.p c;
    private final Context d;
    private String e;
    private boolean f;

    public k5(String str, com.applovin.impl.sdk.l lVar) {
        this(str, lVar, false, null);
    }

    public Context a() {
        return this.d;
    }

    public com.applovin.impl.sdk.l b() {
        return this.f4823a;
    }

    public String c() {
        return this.b;
    }

    public boolean d() {
        return this.f;
    }

    public k5(String str, com.applovin.impl.sdk.l lVar, boolean z) {
        this(str, lVar, z, null);
    }

    public void a(String str) {
        this.e = str;
    }

    public ScheduledFuture b(final Thread thread, final long j) {
        if (j <= 0) {
            return null;
        }
        return this.f4823a.s0().b(new u6(this.f4823a, "timeout:" + this.b, new Runnable() { // from class: com.applovin.impl.k5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(thread, j);
            }
        }), f6.b.TIMEOUT, j);
    }

    public k5(String str, com.applovin.impl.sdk.l lVar, String str2) {
        this(str, lVar, false, str2);
    }

    public void a(boolean z) {
        this.f = z;
    }

    public k5(String str, com.applovin.impl.sdk.l lVar, boolean z, String str2) {
        this.b = str;
        this.f4823a = lVar;
        this.c = lVar.Q();
        this.d = com.applovin.impl.sdk.l.p();
        this.f = z;
        this.e = str2;
    }

    public void a(Throwable th) {
        Map map = CollectionUtils.map("source", this.b);
        map.put("top_main_method", th.toString());
        map.put(ErrorBundle.DETAIL_ENTRY, StringUtils.emptyIfNull(this.e));
        this.f4823a.E().d(f2.e1, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Thread thread, long j) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("name", thread.getState().name());
        if (StringUtils.isValidString(this.e)) {
            mapHashMap.put(ErrorBundle.DETAIL_ENTRY, this.e);
        }
        this.f4823a.E().a(f2.f1, this.b, mapHashMap);
        if (com.applovin.impl.sdk.p.a()) {
            this.c.k(this.b, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds");
        }
    }
}
