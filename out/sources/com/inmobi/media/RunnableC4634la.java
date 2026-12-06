package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC4634la implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f6550a;

    public RunnableC4634la(JSONObject jSONObject) {
        this.f6550a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC4366bn.c()) {
            return;
        }
        AbstractC4805ra.a(this.f6550a);
    }
}
