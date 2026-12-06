package com.bytedance.sdk.component.lEW;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.ea;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private static AtomicInteger EO = new AtomicInteger(0);
    public static final String[] IlO = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] MY = {"tt_pangle", "bd_tracker"};
    private static int tV = 0;
    private static int Cc = 0;

    public static void IlO() {
        try {
            MY();
        } catch (Throwable unused) {
        }
    }

    private static void MY() {
        int i;
        String str;
        EO eoDmF = vCE.DmF();
        if (eoDmF == null) {
            return;
        }
        int i2 = 1;
        int iAddAndGet = EO.addAndGet(1);
        if (vCE.EO < 0 || iAddAndGet % vCE.EO != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap map = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean zIlO = ea.IlO();
        int size = allStackTraces.size();
        if (size > Cc) {
            Cc = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i4 += i2;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb = new StringBuilder("\n");
            if (zIlO) {
                sb.append("Thread Name is : " + key.getName());
                sb.append("\n");
            }
            int length = value.length;
            String str2 = null;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i2;
                String string = value[i5].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (zIlO) {
                    sb.append(string + "\n");
                }
                if (TextUtils.isEmpty(str2)) {
                    if (IlO(string, IlO)) {
                        str = string;
                    } else {
                        str = string;
                        if (IlO(key.getName(), MY)) {
                        }
                    }
                    i3++;
                    str2 = str;
                }
                i5++;
                it = it2;
                i2 = i6;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            int i7 = i2;
            if (zIlO) {
                if (TextUtils.isEmpty(str2)) {
                    i = i7;
                } else {
                    String str3 = str2 + "&" + key.getName();
                    IlO ilO = (IlO) map.get(str3);
                    if (ilO != null) {
                        ilO.IlO(ilO.IlO() + 1);
                        i = i7;
                    } else {
                        String string2 = sb.toString();
                        String name = key.getName();
                        i = i7;
                        ilO = new IlO(str3, i, string2, name);
                    }
                    map.put(str3, ilO);
                }
                if (!TextUtils.isEmpty(sb.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i4 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb.toString());
                }
            } else {
                i = i7;
            }
            i2 = i;
            it = it3;
        }
        if (i3 > tV) {
            tV = i3;
        }
        if (zIlO) {
            Log.e("PoolTaskStatistics", "SDK current threads=" + i3 + ", SDK Max threads=" + tV + ", Application threads = " + size + ", Application max threads = " + Cc);
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((IlO) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        eoDmF.IlO(new com.bytedance.sdk.component.lEW.MY.IlO(i3, tV, size, Cc));
    }

    private static boolean IlO(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static class IlO {
        public String EO;
        public int IlO;
        public String MY;
        public String tV;

        public IlO(String str, int i, String str2, String str3) {
            this.EO = str;
            this.IlO = i;
            this.tV = str2;
            this.MY = str3;
        }

        public void IlO(int i) {
            this.IlO = i;
        }

        public int IlO() {
            return this.IlO;
        }

        public String toString() {
            return "ThreadModel{times=" + this.IlO + ", name='" + this.MY + "', lastStackStack='" + this.EO + "'}";
        }
    }
}
