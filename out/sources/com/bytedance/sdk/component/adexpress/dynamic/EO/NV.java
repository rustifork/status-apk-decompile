package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Bc IlO(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc, com.bytedance.sdk.component.adexpress.dynamic.tV.NV nv, com.bytedance.sdk.component.adexpress.MY.hp hpVar) {
        if (context == null || cc == null || bc == null) {
            return null;
        }
        String strGQ = bc.gQ();
        String strKBB = hpVar.kBB();
        strGQ.hashCode();
        byte b = -1;
        switch (strGQ.hashCode()) {
            case 48:
                if (strGQ.equals("0")) {
                    b = 0;
                }
                break;
            case 49:
                if (strGQ.equals("1")) {
                    b = 1;
                }
                break;
            case 50:
                if (strGQ.equals("2")) {
                    b = 2;
                }
                break;
            case 53:
                if (strGQ.equals(CampaignEx.CLICKMODE_ON)) {
                    b = 3;
                }
                break;
            case 54:
                if (strGQ.equals("6")) {
                    b = 4;
                }
                break;
            case 55:
                if (strGQ.equals("7")) {
                    b = 5;
                }
                break;
            case 56:
                if (strGQ.equals("8")) {
                    b = 6;
                }
                break;
            case 57:
                if (strGQ.equals("9")) {
                    b = 7;
                }
                break;
            case 1567:
                if (strGQ.equals("10")) {
                    b = 8;
                }
                break;
            case 1568:
                if (strGQ.equals("11")) {
                    b = 9;
                }
                break;
            case 1569:
                if (strGQ.equals("12")) {
                    b = 10;
                }
                break;
            case 1570:
                if (strGQ.equals("13")) {
                    b = Ascii.VT;
                }
                break;
            case 1571:
                if (strGQ.equals("14")) {
                    b = Ascii.FF;
                }
                break;
            case 1573:
                if (strGQ.equals("16")) {
                    b = Ascii.CR;
                }
                break;
            case 1574:
                if (strGQ.equals("17")) {
                    b = Ascii.SO;
                }
                break;
            case 1575:
                if (strGQ.equals("18")) {
                    b = Ascii.SI;
                }
                break;
            case 1598:
                if (strGQ.equals("20")) {
                    b = Ascii.DLE;
                }
                break;
            case 1600:
                if (strGQ.equals("22")) {
                    b = 17;
                }
                break;
            case 1601:
                if (strGQ.equals("23")) {
                    b = Ascii.DC2;
                }
                break;
            case 1602:
                if (strGQ.equals("24")) {
                    b = 19;
                }
                break;
            case 1603:
                if (strGQ.equals("25")) {
                    b = Ascii.DC4;
                }
                break;
            case 1607:
                if (strGQ.equals("29")) {
                    b = Ascii.NAK;
                }
                break;
        }
        switch (b) {
            case 0:
                return new Cc(context, cc, bc);
            case 1:
                return new EO(context, cc, bc);
            case 2:
                return new MY(context, cc, bc);
            case 3:
                if (bc.AK() == 1) {
                    return new cl(context, cc, bc, bc.HTA());
                }
                return new zPa(context, cc, bc);
            case 4:
            case 9:
                return new bWL(context, cc, bc);
            case 5:
            case 12:
                return new rp(context, cc, bc);
            case 6:
                return new hp(context, cc, bc);
            case 7:
            case 13:
                return new ea(context, cc, bc, strGQ, nv.IlO(), nv.MY(), nv.tV(), nv.Bc());
            case 8:
                return new tV(context, cc, bc);
            case 10:
                return new zPa(context, cc, bc);
            case 11:
                return new cl(context, cc, bc);
            case 14:
            case 15:
                return new xF(context, cc, bc, strGQ, nv);
            case 16:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new EV(context, cc, bc, strKBB + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                return new EV(context, cc, bc, TextUtils.isEmpty(strKBB) ? null : strKBB + "brush_mask.json", "20");
            case 17:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new EV(context, cc, bc, strKBB + "static/lotties/202327swiper-up-star/index.json", "22");
                }
                return new es(context, cc, bc);
            case 18:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new EV(context, cc, bc, strKBB + "static/lotties/202327swiper-up-star/click.json", "23");
                }
                return null;
            case 19:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new IlO(context, cc, bc);
                }
                return new EV(context, cc, bc, TextUtils.isEmpty(strKBB) ? null : strKBB + "swiper_up_star.json", "24");
            case 20:
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return new EV(context, cc, bc, strKBB + "static/lotties/gesture-slide.json", "25");
                }
                return null;
            case 21:
                return new vCE(context, cc, bc, nv.IlO(), nv.MY(), nv.tV(), nv.Bc());
            default:
                return null;
        }
    }
}
