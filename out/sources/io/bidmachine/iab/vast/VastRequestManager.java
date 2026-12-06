package io.bidmachine.iab.vast;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class VastRequestManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f10704a = new WeakHashMap();

    static synchronized void a(VastRequest vastRequest) {
        if (vastRequest == null) {
            return;
        }
        f10704a.remove(vastRequest);
    }

    public static synchronized VastRequest get(String vastRequestId) {
        if (TextUtils.isEmpty(vastRequestId)) {
            return null;
        }
        Iterator it = f10704a.entrySet().iterator();
        while (it.hasNext()) {
            VastRequest vastRequest = (VastRequest) ((Map.Entry) it.next()).getKey();
            if (vastRequest.getId().equals(vastRequestId)) {
                return vastRequest;
            }
        }
        return null;
    }

    public static synchronized void store(VastRequest vastRequest) {
        if (vastRequest == null) {
            return;
        }
        f10704a.put(vastRequest, Boolean.TRUE);
    }
}
