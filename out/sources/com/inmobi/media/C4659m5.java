package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: com.inmobi.media.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4659m5 {
    public static final List j;
    public long b;
    public int d;
    public int g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6568a = "";
    public long c = -1;
    public long e = -1;
    public int f = -1;

    static {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, BidResponsed.KEY_BID_ID, "its", "vtm", "plid", "catid", "hcd", "hsv", "hcv"});
        j = listListOf;
        listListOf.size();
    }
}
