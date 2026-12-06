package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC4423dp {
    public static final /* synthetic */ EnumC4423dp[] b;
    public static final /* synthetic */ EnumEntries c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6402a;

    static {
        EnumC4423dp[] enumC4423dpArr = {new EnumC4423dp("SHOW_VIDEO", 0, "show"), new EnumC4423dp("HIDE_VIDEO", 1, "hide"), new EnumC4423dp("PLAY_VIDEO", 2, CampaignEx.JSON_NATIVE_VIDEO_RESUME), new EnumC4423dp("PAUSE_VIDEO", 3, CampaignEx.JSON_NATIVE_VIDEO_PAUSE), new EnumC4423dp("MUTE_VIDEO", 4, CampaignEx.JSON_NATIVE_VIDEO_MUTE), new EnumC4423dp("UNMUTE_VIDEO", 5, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE), new EnumC4423dp("SKIP_VIDEO", 6, "skip")};
        b = enumC4423dpArr;
        c = EnumEntriesKt.enumEntries(enumC4423dpArr);
    }

    public EnumC4423dp(String str, int i, String str2) {
        this.f6402a = str2;
    }

    public static EnumC4423dp valueOf(String str) {
        return (EnumC4423dp) Enum.valueOf(EnumC4423dp.class, str);
    }

    public static EnumC4423dp[] values() {
        return (EnumC4423dp[]) b.clone();
    }
}
