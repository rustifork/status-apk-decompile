package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import androidx.compose.material3.internal.CalendarModelKt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vAh {
    private static final AtomicInteger EO;
    private static final AtomicInteger IlO;
    private static final AtomicInteger MY;
    private static final AtomicInteger tV;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        IlO = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        MY = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        EO = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        tV = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static void IlO() {
        try {
            long jIlO = com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "upload_time_key", 0L);
            if (jIlO <= 0 || System.currentTimeMillis() - jIlO < CalendarModelKt.MillisecondsIn24Hours) {
                if (jIlO <= 0 || jIlO > System.currentTimeMillis()) {
                    com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            MY();
            synchronized (vAh.class) {
                IlO.set(0);
                MY.set(0);
                EO.set(0);
                tV.set(0);
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file");
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    private static void MY() {
        final int i = IlO.get();
        final int i2 = MY.get();
        final int i3 = EO.get();
        final int i4 = tV.get();
        com.bytedance.sdk.openadsdk.ea.EO.IlO("crypt_v4_statistics", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.vAh.1
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i);
                    jSONObject.put("encrypt_fail_count", i2);
                    jSONObject.put("decrypt_success_count", i3);
                    jSONObject.put("decrypt_fail_count", i4);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("crypt_v4_statistics").MY(jSONObject.toString());
            }
        });
    }

    public static void IlO(final int i, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i2) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("crypt_v4_fail", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.vAh.2
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i2);
                    if (i2 == 6) {
                        jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
                        jSONObject.put(VastAttributes.VENDOR, Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("crypt_v4_fail").MY(jSONObject.toString());
            }
        });
    }

    public static synchronized void IlO(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(EO.incrementAndGet()));
        } else {
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(EO.incrementAndGet()));
        }
    }

    public static void IlO(JSONObject jSONObject) {
        MY(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }

    public static synchronized void MY(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(IlO.incrementAndGet()));
        } else {
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(MY.incrementAndGet()));
        }
    }
}
