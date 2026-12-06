package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends com.bytedance.adsdk.ugeno.DmF.EO.IlO {
    public EO(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.EO.IlO
    public String Bc(String str) {
        str.hashCode();
        switch (str) {
            case "unmuted":
                return "tt_reward_full_unmute";
            case "feedback":
                return "tt_reward_full_feedback";
            case "right_arrow":
                return "tt_skip_btn";
            case "logo":
                return "tt_ad_logo";
            case "close":
                return "tt_close_btn";
            case "muted":
                return "tt_reward_full_mute";
            default:
                return null;
        }
    }
}
