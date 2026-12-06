package com.bytedance.sdk.openadsdk.core.EV.MY;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends EO implements Comparable<IlO> {
    public long IlO;

    protected IlO(long j, String str, EO.EnumC0270EO enumC0270EO, Boolean bool) {
        super(str, enumC0270EO, bool);
        this.IlO = j;
    }

    public static int IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Integer.parseInt(strArrSplit[0]) * 3600000) + (Integer.parseInt(strArrSplit[1]) * 60000) + (Float.parseFloat(strArrSplit[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public boolean IlO(long j) {
        return this.IlO <= j && !Cc();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(IlO ilO) {
        if (ilO == null) {
            return 1;
        }
        long j = this.IlO;
        long j2 = ilO.IlO;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.EV.MY.IlO$IlO, reason: collision with other inner class name */
    public static class C0271IlO {
        private final String IlO;
        private final long MY;
        private EO.EnumC0270EO EO = EO.EnumC0270EO.TRACKING_URL;
        private boolean tV = false;

        public C0271IlO(String str, long j) {
            this.IlO = str;
            this.MY = j;
        }

        public IlO IlO() {
            return new IlO(this.MY, this.IlO, this.EO, Boolean.valueOf(this.tV));
        }
    }

    public JSONObject IlO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", EO());
        jSONObject.put("trackingMilliseconds", this.IlO);
        return jSONObject;
    }
}
