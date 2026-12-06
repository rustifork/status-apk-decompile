package com.mbridge.msdk.config.component.common.express.operator;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: OperatorSharePreferences.java */
/* JADX INFO: loaded from: classes13.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f7026a;

    public q(com.mbridge.msdk.config.component.common.express.operator.parts.c cVar) {
        this.f7026a = cVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String str, Object obj, List<Object> list) {
        String strValueOf;
        int iIntValue;
        byte b;
        byte b2;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        if (!str.equals(com.mbridge.msdk.config.component.common.util.c.c("879"))) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        Object string = "";
        String string2 = list.get(0) != null ? list.get(0).toString() : "";
        if (list.size() >= 2) {
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                iIntValue = ((Integer) obj2).intValue();
            } else if (obj2 != null) {
                try {
                    iIntValue = Integer.parseInt(obj2.toString());
                } catch (NumberFormatException unused) {
                    iIntValue = 1;
                }
            } else {
                iIntValue = 1;
            }
            if (list.size() == 3) {
                Object obj3 = list.get(2);
                strValueOf = obj3 instanceof String ? String.valueOf(obj3) : "STRING";
            }
        } else {
            strValueOf = "STRING";
            iIntValue = 1;
        }
        if (TextUtils.isEmpty(string2)) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        }
        if (iIntValue == 1) {
            try {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.mbridge.msdk.foundation.controller.c.n().d());
                switch (strValueOf.hashCode()) {
                    case -1838656495:
                        b = !strValueOf.equals("STRING") ? (byte) -1 : (byte) 4;
                        break;
                    case 72655:
                        if (strValueOf.equals("INT")) {
                            b = 0;
                            break;
                        }
                        break;
                    case 2342524:
                        if (strValueOf.equals("LONG")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 66988604:
                        if (strValueOf.equals("FLOAT")) {
                            b = 2;
                            break;
                        }
                        break;
                    case 782694408:
                        if (strValueOf.equals("BOOLEAN")) {
                            b = 3;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                string = b != 0 ? b != 1 ? b != 2 ? b != 3 ? defaultSharedPreferences.getString(string2, "") : Boolean.valueOf(defaultSharedPreferences.getBoolean(string2, false)) : Float.valueOf(defaultSharedPreferences.getFloat(string2, 0.0f)) : Long.valueOf(defaultSharedPreferences.getLong(string2, 0L)) : Integer.valueOf(defaultSharedPreferences.getInt(string2, 0));
            } catch (Exception unused2) {
            }
        } else {
            switch (strValueOf.hashCode()) {
                case -1838656495:
                    b2 = !strValueOf.equals("STRING") ? (byte) -1 : (byte) 4;
                    break;
                case 72655:
                    b2 = !strValueOf.equals("INT") ? (byte) -1 : (byte) 0;
                    break;
                case 2342524:
                    b2 = !strValueOf.equals("LONG") ? (byte) -1 : (byte) 1;
                    break;
                case 66988604:
                    b2 = !strValueOf.equals("FLOAT") ? (byte) -1 : (byte) 2;
                    break;
                case 782694408:
                    b2 = !strValueOf.equals("BOOLEAN") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            string = b2 != 0 ? b2 != 1 ? b2 != 2 ? b2 != 3 ? com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(string2, "") : Boolean.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(string2, false)) : Float.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(string2, 0.0f)) : Long.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(string2, 0L)) : Integer.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(string2, 0));
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(string);
    }
}
