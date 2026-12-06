package com.inmobi.media;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4657m3 {
    public static HashMap a() {
        String networkOperatorName;
        HashMap map = new HashMap();
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return map;
        }
        int cellOperatorFlag = Kk.a().getCellOperatorFlag();
        boolean z = (cellOperatorFlag & 2) == 2;
        boolean z2 = (cellOperatorFlag & 1) == 1;
        C4598k3 c4598k3 = new C4598k3();
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (!z) {
            int[] iArrA = a(telephonyManager.getNetworkOperator());
            c4598k3.f6522a = iArrA[0];
            c4598k3.b = iArrA[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = networkCountryIso.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                c4598k3.e = lowerCase;
            }
        }
        if (!z2) {
            int[] iArrA2 = a(telephonyManager.getSimOperator());
            c4598k3.c = iArrA2[0];
            c4598k3.d = iArrA2[1];
        }
        String strB = c4598k3.b();
        if (strB != null) {
            map.put("s-ho", strB);
        }
        String strA = c4598k3.a();
        if (strA != null) {
            map.put("s-co", strA);
        }
        String str = c4598k3.e;
        if (str != null) {
            map.put("s-iso", str);
        }
        Y5.f6284a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService2 = context.getSystemService("phone");
        TelephonyManager telephonyManager2 = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
        if (telephonyManager2 == null || (networkOperatorName = telephonyManager2.getNetworkOperatorName()) == null) {
            networkOperatorName = "";
        }
        map.put("s-cn", networkOperatorName);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashMap b() {
        String string;
        Context context;
        Oi oi = Kk.f5990a;
        Context context2 = AbstractC4674mk.f6581a;
        C4627l3 c4627l3 = null;
        if (context2 != null) {
            Intrinsics.checkNotNullParameter(context2, "context");
            ConcurrentHashMap concurrentHashMap = Db.b;
            Db dbA = Cb.a(context2, "coppa_store");
            Intrinsics.checkNotNullParameter("im_accid", "key");
            string = dbA.f5821a.getString("im_accid", null);
        } else {
            string = null;
        }
        if ((string == null || Kk.a().isConnectedCellTowerEnabled()) && d() && e() && (context = AbstractC4674mk.f6581a) != null) {
            Object systemService = context.getSystemService("phone");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            int[] iArrA = a(telephonyManager.getNetworkOperator());
            String strValueOf = String.valueOf(iArrA[0]);
            String strValueOf2 = String.valueOf(iArrA[1]);
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo != null) {
                int size = allCellInfo.size();
                CellInfo cellInfo = null;
                for (int i = 0; i < size; i++) {
                    cellInfo = allCellInfo.get(i);
                    if (cellInfo.isRegistered()) {
                        break;
                    }
                }
                if (cellInfo != null) {
                    c4627l3 = new C4627l3(cellInfo, strValueOf, strValueOf2, Build.VERSION.SDK_INT >= 30 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType());
                } else {
                    CellLocation cellLocation = telephonyManager.getCellLocation();
                    if (cellLocation != null && iArrA[0] != -1) {
                        c4627l3 = new C4627l3();
                        if (cellLocation instanceof CdmaCellLocation) {
                            c4627l3.b = Integer.MAX_VALUE;
                            c4627l3.c = Build.VERSION.SDK_INT >= 30 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType();
                            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                            c4627l3.f6543a = C4627l3.a(strValueOf, cdmaCellLocation.getSystemId(), cdmaCellLocation.getNetworkId(), cdmaCellLocation.getBaseStationId());
                        } else {
                            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                            c4627l3.b = Integer.MAX_VALUE;
                            c4627l3.c = Build.VERSION.SDK_INT >= 30 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType();
                            c4627l3.f6543a = C4627l3.a(strValueOf, strValueOf2, gsmCellLocation.getLac(), gsmCellLocation.getCid(), gsmCellLocation.getPsc(), Integer.MAX_VALUE);
                        }
                    }
                }
            }
        }
        HashMap map = new HashMap();
        if (c4627l3 != null) {
            map.put("c-sc", c4627l3.a().toString());
        }
        return map;
    }

    public static HashMap c() {
        ArrayList arrayList;
        Context context;
        if (AbstractC4674mk.c() && d() && e()) {
            Oi oi = Kk.f5990a;
            Context context2 = AbstractC4674mk.f6581a;
            String string = null;
            if (context2 != null) {
                Intrinsics.checkNotNullParameter(context2, "context");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context2, "coppa_store");
                Intrinsics.checkNotNullParameter("im_accid", "key");
                string = dbA.f5821a.getString("im_accid", null);
            }
            if ((string == null || Kk.a().isVisibleCellTowerEnabled()) && (context = AbstractC4674mk.f6581a) != null) {
                Object systemService = context.getSystemService("phone");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                TelephonyManager telephonyManager = (TelephonyManager) systemService;
                ArrayList arrayList2 = new ArrayList();
                int[] iArrA = a(telephonyManager.getNetworkOperator());
                String strValueOf = String.valueOf(iArrA[0]);
                String strValueOf2 = String.valueOf(iArrA[1]);
                List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                if (allCellInfo != null) {
                    for (CellInfo cellInfo : allCellInfo) {
                        if (!cellInfo.isRegistered()) {
                            arrayList2.add(new C4627l3(cellInfo, strValueOf, strValueOf2, Build.VERSION.SDK_INT >= 30 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType()));
                        }
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = new ArrayList();
            }
        } else {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(((C4627l3) arrayList.get(arrayList.size() - 1)).a());
            map.put("v-sc", jSONArray.toString());
        }
        return map;
    }

    public static boolean d() {
        if (!AbstractC4674mk.c()) {
            return false;
        }
        boolean zA = Og.a(AbstractC4674mk.f6581a, "android.permission.READ_PHONE_STATE");
        boolean zA2 = Og.a(AbstractC4674mk.f6581a, "android.permission.ACCESS_FINE_LOCATION");
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            if (!zA2) {
                Intrinsics.checkNotNullExpressionValue("m3", "TAG");
            }
            return zA2;
        }
        if (i >= 30) {
            if (!zA2 || !zA) {
                Intrinsics.checkNotNullExpressionValue("m3", "TAG");
            }
            return zA2 && zA;
        }
        boolean zA3 = Og.a(AbstractC4674mk.f6581a, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zA3 && !zA2) {
            Intrinsics.checkNotNullExpressionValue("m3", "TAG");
        }
        return zA3 || zA2;
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        Context context = AbstractC4674mk.f6581a;
        Object systemService = context != null ? context.getSystemService(FirebaseAnalytics.Param.LOCATION) : null;
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        return locationManager != null && locationManager.isLocationEnabled();
    }

    public static int[] a(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !Intrinsics.areEqual("", str)) {
            try {
                String strSubstring = str.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int i = Integer.parseInt(strSubstring);
                String strSubstring2 = str.substring(3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                int i2 = Integer.parseInt(strSubstring2);
                iArr[0] = i;
                iArr[1] = i2;
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            }
        }
        return iArr;
    }
}
