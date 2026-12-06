package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.inmobi.media.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4993y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6831a;
    public final String b;
    public final String c;

    public AbstractC4993y5(String str) {
        this.f6831a = str + CampaignEx.JSON_KEY_ST_TS;
        this.b = str + "ivl";
        this.c = str + "count";
    }
}
