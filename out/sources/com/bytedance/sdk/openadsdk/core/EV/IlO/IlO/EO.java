package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.core.EV.EO.IlO;
import com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Cc;
import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import com.google.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.datetime.internal.DateCalculationsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    public static void IlO(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.IlO ilO, int i, double d) throws XmlPullParserException, IOException {
        boolean z = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z && TextUtils.isEmpty(ilO.Bc())) {
                        Cc.IlO(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "VideoClicks":
                            IlO(xmlPullParser, ilO);
                            break;
                        case "Duration":
                            ilO.IlO(MY(xmlPullParser));
                            break;
                        case "MediaFiles":
                            IlO(xmlPullParser, i, d, ilO);
                            z = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.EV.MY myIlO = IlO(xmlPullParser);
                            if (myIlO != null && ilO.MY() == null) {
                                ilO.IlO(myIlO);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            IlO(xmlPullParser, ilO.IlO());
                            break;
                        default:
                            Cc.IlO(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    private static String IlO(XmlPullParser xmlPullParser, int i, double d, com.bytedance.sdk.openadsdk.core.EV.IlO ilO) throws XmlPullParserException, IOException {
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String attributeValue = xmlPullParser.getAttributeValue(Cc.Bc, "type");
                int iMY = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, "width"));
                int iMY2 = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, "height"));
                int iMY3 = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, VastAttributes.BITRATE));
                String strMY = Cc.MY(xmlPullParser, "MediaFile");
                if (iMY > 0 && iMY2 > 0 && com.bytedance.sdk.openadsdk.core.EV.EO.tV.IlO.contains(attributeValue) && !TextUtils.isEmpty(strMY)) {
                    double dIlO = com.bytedance.sdk.openadsdk.core.EV.EO.tV.IlO(i, d, iMY, iMY2, iMY3, attributeValue);
                    if (dIlO > d2) {
                        str = strMY;
                        i2 = iMY;
                        i3 = iMY2;
                        d2 = dIlO;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ilO.tV(str);
            ilO.IlO(i2);
            ilO.MY(i3);
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.sdk.openadsdk.core.EV.MY IlO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        com.bytedance.sdk.openadsdk.core.EV.MY my;
        com.bytedance.sdk.openadsdk.core.EV.MY my2;
        int i;
        int i2;
        int i3;
        IlO.EnumC0269IlO enumC0269IlO;
        com.bytedance.sdk.openadsdk.core.EV.MY my3 = null;
        while (true) {
            int i4 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(k.B)) {
                return my3;
            }
            xmlPullParser.next();
            int i5 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(k.C)) {
                int iMY = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, "width"));
                int iMY2 = Cc.MY(xmlPullParser.getAttributeValue(Cc.Bc, "height"));
                if (iMY <= 0 || iMY > 300 || iMY2 <= 0 || iMY2 > 300) {
                    my = my3;
                    Cc.IlO(xmlPullParser);
                    my3 = my;
                } else {
                    int iIlO = com.bytedance.sdk.openadsdk.core.EV.MY.IlO.IlO(xmlPullParser.getAttributeValue(Cc.Bc, "offset"));
                    int iIlO2 = com.bytedance.sdk.openadsdk.core.EV.MY.IlO.IlO(xmlPullParser.getAttributeValue(Cc.Bc, TypedValues.TransitionType.S_DURATION));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Cc.IlO ilO = null;
                    String strMY = null;
                    while (true) {
                        if (xmlPullParser.next() != i4 || !xmlPullParser.getName().equals(k.C)) {
                            ArrayList arrayList3 = arrayList;
                            ArrayList arrayList4 = arrayList2;
                            if (xmlPullParser.getEventType() == i5) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                my2 = my3;
                                i = iIlO;
                                switch (name) {
                                    case "IconViewTracking":
                                        i2 = 3;
                                        i3 = 2;
                                        arrayList4.add(new EO.IlO(Cc.MY(xmlPullParser, k.J)).IlO());
                                        break;
                                    case "IFrameResource":
                                        i2 = 3;
                                        i3 = 2;
                                        if (ilO == null) {
                                            ilO = new Cc.IlO(Cc.MY(xmlPullParser, "IFrameResource"), IlO.EnumC0269IlO.NONE, IlO.MY.IFRAME_RESOURCE);
                                            break;
                                        } else {
                                            Cc.IlO(xmlPullParser);
                                            break;
                                        }
                                        break;
                                    case "StaticResource":
                                        i2 = 3;
                                        i3 = 2;
                                        IlO.EnumC0269IlO enumC0269IlO2 = IlO.EnumC0269IlO.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(Cc.Bc, "creativeType").toLowerCase();
                                        String strMY2 = (com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.contains(lowerCase)) ? Cc.MY(xmlPullParser, "StaticResource") : null;
                                        if (com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.contains(lowerCase)) {
                                            enumC0269IlO = IlO.EnumC0269IlO.IMAGE;
                                        } else {
                                            enumC0269IlO = IlO.EnumC0269IlO.JAVASCRIPT;
                                        }
                                        ilO = new Cc.IlO(strMY2, enumC0269IlO, IlO.MY.STATIC_RESOURCE);
                                        break;
                                    case "IconClicks":
                                        while (true) {
                                            i2 = 3;
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals(k.G)) {
                                                i3 = 2;
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals(k.H)) {
                                                    strMY = Cc.MY(xmlPullParser, k.H);
                                                } else if (xmlPullParser.getName().equals(k.I)) {
                                                    arrayList3.add(new EO.IlO(Cc.MY(xmlPullParser, k.I)).IlO());
                                                }
                                            }
                                        }
                                        break;
                                    case "HTMLResource":
                                        if (ilO == null || ilO.EO == IlO.MY.IFRAME_RESOURCE) {
                                            ilO = new Cc.IlO(Cc.MY(xmlPullParser, "HTMLResource"), IlO.EnumC0269IlO.NONE, IlO.MY.HTML_RESOURCE);
                                            arrayList = arrayList3;
                                            my3 = my2;
                                            iIlO = i;
                                            i4 = 3;
                                            i5 = 2;
                                            break;
                                        }
                                        i2 = 3;
                                        i3 = 2;
                                        Cc.IlO(xmlPullParser);
                                        break;
                                    default:
                                        i2 = 3;
                                        i3 = 2;
                                        Cc.IlO(xmlPullParser);
                                        break;
                                }
                                arrayList2 = arrayList4;
                            } else {
                                my2 = my3;
                                i = iIlO;
                                i2 = i4;
                                i3 = i5;
                            }
                            arrayList = arrayList3;
                            i4 = i2;
                            i5 = i3;
                            my3 = my2;
                            iIlO = i;
                            arrayList2 = arrayList4;
                        } else if (ilO != null && (my3 == null || TextUtils.isEmpty(my3.vCE()))) {
                            my3 = new com.bytedance.sdk.openadsdk.core.EV.MY(iMY, iMY2, iIlO, iIlO2, ilO.MY, ilO.EO, ilO.IlO, arrayList, arrayList2, strMY);
                            Cc.IlO(xmlPullParser, k.B, i4);
                        }
                    }
                }
            } else {
                my = my3;
                my3 = my;
            }
        }
    }

    public static double MY(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (Cc.MY(xmlPullParser, "Duration").split(":").length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(r2[0].trim()) * DateCalculationsKt.SECONDS_PER_HOUR) + (Integer.parseInt(r2[1].trim()) * 60) + Float.parseFloat(r2[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void IlO(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.tV tVVar) throws XmlPullParserException, IOException {
        while (true) {
            byte b = 3;
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(Cc.Bc, "event");
                    if (TextUtils.isEmpty(attributeValue)) {
                        Cc.IlO(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.hashCode();
                        switch (attributeValue.hashCode()) {
                            case -1638835128:
                                b = !attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT) ? (byte) -1 : (byte) 0;
                                break;
                            case -1337830390:
                                b = !attributeValue.equals("thirdQuartile") ? (byte) -1 : (byte) 1;
                                break;
                            case -934426579:
                                b = !attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_RESUME) ? (byte) -1 : (byte) 2;
                                break;
                            case -840405966:
                                if (!attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE)) {
                                    b = -1;
                                }
                                break;
                            case -599445191:
                                b = !attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) ? (byte) -1 : (byte) 4;
                                break;
                            case 3363353:
                                b = !attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MUTE) ? (byte) -1 : (byte) 5;
                                break;
                            case 3532159:
                                b = !attributeValue.equals("skip") ? (byte) -1 : (byte) 6;
                                break;
                            case 94756344:
                                b = !attributeValue.equals("close") ? (byte) -1 : (byte) 7;
                                break;
                            case 106440182:
                                b = !attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_PAUSE) ? (byte) -1 : (byte) 8;
                                break;
                            case 109757538:
                                b = !attributeValue.equals("start") ? (byte) -1 : (byte) 9;
                                break;
                            case 560220243:
                                b = !attributeValue.equals("firstQuartile") ? (byte) -1 : (byte) 10;
                                break;
                            case 1778167540:
                                b = !attributeValue.equals("creativeView") ? (byte) -1 : Ascii.VT;
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        switch (b) {
                            case 0:
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case 1:
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case 2:
                                tVVar.EO(EO(xmlPullParser));
                                break;
                            case 3:
                                tVVar.rp(EO(xmlPullParser));
                                break;
                            case 4:
                                tVVar.tV(EO(xmlPullParser));
                                break;
                            case 5:
                                tVVar.EV(EO(xmlPullParser));
                                break;
                            case 6:
                                tVVar.vCE(EO(xmlPullParser));
                                break;
                            case 7:
                                tVVar.Cc(EO(xmlPullParser));
                                break;
                            case 8:
                                tVVar.MY(EO(xmlPullParser));
                                break;
                            case 9:
                            case 11:
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0L);
                                break;
                            case 10:
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    Cc.IlO(xmlPullParser);
                }
            }
        }
    }

    private static void IlO(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.IlO ilO) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("ClickThrough")) {
                    ilO.EO(Cc.MY(xmlPullParser, "ClickThrough"));
                } else if (name.equals("ClickTracking")) {
                    ilO.IlO().Bc(Cc.IlO(xmlPullParser, "ClickTracking"));
                } else {
                    Cc.IlO(xmlPullParser);
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> EO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return Cc.IlO(xmlPullParser, "Tracking");
    }
}
