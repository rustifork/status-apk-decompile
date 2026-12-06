package com.google.android.play.core.review;

import com.tiktok.open.sdk.share.constants.ShareErrorCodes;
import io.bidmachine.Framework;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzj {
    private static final Map zza;

    static {
        new HashSet(Arrays.asList("native", Framework.UNITY));
        zza = new HashMap();
        new com.google.android.play.core.review.internal.zzi("PlayCoreVersion");
    }

    public static synchronized Map zza() {
        Map map;
        map = zza;
        map.put("java", Integer.valueOf(ShareErrorCodes.PARAMETER_PARSE_ERR));
        return map;
    }
}
