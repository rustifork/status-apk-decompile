package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.EV.EO.IlO;
import com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Cc;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    /* JADX WARN: Failed to find 'out' block for switch in B:63:0x011e. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.sdk.openadsdk.core.EV.EO IlO(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        float f;
        com.bytedance.sdk.openadsdk.core.EV.EO eo;
        Cc.IlO ilO;
        IlO.EnumC0269IlO enumC0269IlO;
        int i;
        byte b;
        if (context == null) {
            Cc.IlO(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        int i4 = (int) (i2 / displayMetrics.density);
        int i5 = (int) (i3 / displayMetrics.density);
        float f2 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.EV.EO eo2 = null;
        while (true) {
            int i6 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return eo2;
            }
            xmlPullParser.next();
            int i7 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Companion")) {
                int iMY = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, "width"));
                int iMY2 = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, "height"));
                if (iMY < 300 || iMY2 < 250) {
                    f = f2;
                    eo = eo2;
                    Cc.IlO(xmlPullParser);
                    f2 = f;
                    eo2 = eo;
                } else {
                    Cc.IlO ilO2 = new Cc.IlO();
                    while (true) {
                        if (xmlPullParser.getEventType() != i6 || !xmlPullParser.getName().equals("Companion")) {
                            int i8 = iMY2;
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == i7) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                float f3 = f2;
                                com.bytedance.sdk.openadsdk.core.EV.EO eo3 = eo2;
                                byte b2 = -1;
                                switch (name.hashCode()) {
                                    case -375340334:
                                        if (name.equals("IFrameResource")) {
                                            b = 0;
                                            b2 = b;
                                        }
                                        break;
                                    case -348198615:
                                        if (name.equals("CompanionClickThrough")) {
                                            b = 1;
                                            b2 = b;
                                        }
                                        break;
                                    case 611554000:
                                        if (name.equals("TrackingEvents")) {
                                            b2 = 2;
                                        }
                                        break;
                                    case 676623548:
                                        if (name.equals("StaticResource")) {
                                            b2 = 3;
                                        }
                                        break;
                                    case 1877773523:
                                        if (name.equals("CompanionClickTracking")) {
                                            b = 4;
                                            b2 = b;
                                        }
                                        break;
                                    case 1928285401:
                                        if (name.equals("HTMLResource")) {
                                            b = 5;
                                            b2 = b;
                                        }
                                        break;
                                }
                                switch (b2) {
                                    case 0:
                                        Cc.IlO ilO3 = ilO2;
                                        i = 2;
                                        Point pointIlO = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO(context, iMY, i8, IlO.MY.HTML_RESOURCE);
                                        float fIlO = com.bytedance.sdk.openadsdk.core.EV.EO.IlO(i4, i5, pointIlO.x, pointIlO.y, IlO.MY.IFRAME_RESOURCE, IlO.EnumC0269IlO.NONE);
                                        String strMY = Cc.MY(xmlPullParser, "IFrameResource");
                                        if (TextUtils.isEmpty(strMY) || fIlO <= ilO3.Bc || fIlO <= f3) {
                                            Cc.IlO(xmlPullParser, "IFrameResource", 3);
                                            ilO2 = ilO3;
                                            i7 = 2;
                                            f2 = f3;
                                            eo2 = eo3;
                                            i6 = 3;
                                        } else {
                                            ilO3.Bc = fIlO;
                                            ilO3.IlO(strMY, IlO.EnumC0269IlO.NONE, IlO.MY.IFRAME_RESOURCE);
                                            ilO2 = ilO3;
                                            i7 = i;
                                            iMY2 = i8;
                                            f2 = f3;
                                            eo2 = eo3;
                                            i6 = 3;
                                        }
                                        break;
                                    case 1:
                                        i = 2;
                                        ilO2.tV = Cc.MY(xmlPullParser, "CompanionClickThrough");
                                        i7 = i;
                                        iMY2 = i8;
                                        f2 = f3;
                                        eo2 = eo3;
                                        i6 = 3;
                                        break;
                                    case 2:
                                        ilO = ilO2;
                                        while (true) {
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                ilO2 = ilO;
                                                iMY2 = i8;
                                                f2 = f3;
                                                eo2 = eo3;
                                                i6 = 3;
                                                i7 = 2;
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                ilO.MY(Cc.MY(xmlPullParser, "Tracking"));
                                            }
                                        }
                                        break;
                                    case 3:
                                        ilO = ilO2;
                                        IlO.EnumC0269IlO enumC0269IlO2 = IlO.EnumC0269IlO.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(Cc.Bc, "creativeType").toLowerCase();
                                        if (com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.contains(lowerCase)) {
                                            enumC0269IlO = IlO.EnumC0269IlO.IMAGE;
                                        } else {
                                            enumC0269IlO = IlO.EnumC0269IlO.JAVASCRIPT;
                                        }
                                        IlO.EnumC0269IlO enumC0269IlO3 = enumC0269IlO;
                                        Point pointIlO2 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO(context, iMY, i8, IlO.MY.STATIC_RESOURCE);
                                        float fIlO2 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO(i4, i5, pointIlO2.x, pointIlO2.y, IlO.MY.STATIC_RESOURCE, enumC0269IlO3);
                                        String strMY2 = (com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.contains(lowerCase)) ? Cc.MY(xmlPullParser, "StaticResource") : null;
                                        if (fIlO2 < ilO.Bc || fIlO2 <= f3 || TextUtils.isEmpty(strMY2)) {
                                            Cc.IlO(xmlPullParser, "StaticResource", 3);
                                            ilO2 = ilO;
                                            i6 = 3;
                                            iMY2 = i8;
                                            f2 = f3;
                                            eo2 = eo3;
                                            i7 = 2;
                                        } else {
                                            ilO.Bc = fIlO2;
                                            ilO.IlO(strMY2, enumC0269IlO3, IlO.MY.STATIC_RESOURCE);
                                            ilO2 = ilO;
                                            iMY2 = i8;
                                            f2 = f3;
                                            eo2 = eo3;
                                            i6 = 3;
                                            i7 = 2;
                                        }
                                        break;
                                    case 4:
                                        ilO2.IlO(Cc.MY(xmlPullParser, "CompanionClickTracking"));
                                        iMY2 = i8;
                                        f2 = f3;
                                        eo2 = eo3;
                                        i6 = 3;
                                        i7 = 2;
                                        break;
                                    case 5:
                                        Point pointIlO3 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO(context, iMY, i8, IlO.MY.HTML_RESOURCE);
                                        ilO = ilO2;
                                        float fIlO3 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO(i4, i5, pointIlO3.x, pointIlO3.y, IlO.MY.HTML_RESOURCE, IlO.EnumC0269IlO.NONE);
                                        String strMY3 = Cc.MY(xmlPullParser, "HTMLResource");
                                        if (TextUtils.isEmpty(strMY3) || fIlO3 <= ilO.Bc || fIlO3 <= f3) {
                                            Cc.IlO(xmlPullParser, "HTMLResource", 3);
                                            i6 = 3;
                                            ilO2 = ilO;
                                            iMY2 = i8;
                                            f2 = f3;
                                            eo2 = eo3;
                                            i7 = 2;
                                        } else {
                                            ilO.Bc = fIlO3;
                                            ilO.IlO(strMY3, IlO.EnumC0269IlO.NONE, IlO.MY.HTML_RESOURCE);
                                            ilO2 = ilO;
                                            iMY2 = i8;
                                            f2 = f3;
                                            eo2 = eo3;
                                            i6 = 3;
                                            i7 = 2;
                                        }
                                        break;
                                    default:
                                        Cc.IlO(xmlPullParser);
                                        ilO = ilO2;
                                        ilO2 = ilO;
                                        iMY2 = i8;
                                        f2 = f3;
                                        eo2 = eo3;
                                        i6 = 3;
                                        i7 = 2;
                                        break;
                                }
                            }
                            iMY2 = i8;
                        } else if (!TextUtils.isEmpty(ilO2.IlO) && ilO2.Bc >= f2) {
                            com.bytedance.sdk.openadsdk.core.EV.EO eo4 = new com.bytedance.sdk.openadsdk.core.EV.EO(iMY, iMY2, ilO2.MY, ilO2.EO, ilO2.IlO, ilO2.Cc, ilO2.vCE, ilO2.tV);
                            f2 = ilO2.Bc;
                            eo2 = eo4;
                        }
                    }
                }
            } else {
                f = f2;
                eo = eo2;
                f2 = f;
                eo2 = eo;
            }
        }
    }
}
