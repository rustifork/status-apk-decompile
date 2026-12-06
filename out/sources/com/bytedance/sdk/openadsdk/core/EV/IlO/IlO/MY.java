package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.content.Context;
import android.text.TextUtils;
import io.bidmachine.iab.vast.tags.VastTagName;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static com.bytedance.sdk.openadsdk.core.EV.IlO IlO(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list, int i, double d) throws XmlPullParserException, IOException {
        String name;
        xmlPullParser.require(2, Cc.Bc, "InLine");
        com.bytedance.sdk.openadsdk.core.EV.IlO ilO = new com.bytedance.sdk.openadsdk.core.EV.IlO();
        while (true) {
            if (xmlPullParser.next() != 3 || !"InLine".equals(xmlPullParser.getName())) {
                if (xmlPullParser.getEventType() == 2) {
                    name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "AdVerifications":
                            ilO.IlO(tV.IlO(xmlPullParser));
                            context = context;
                            break;
                        case "Creatives":
                            if (TextUtils.isEmpty(ilO.Bc()) || ilO.EO() == null) {
                                while (xmlPullParser.next() != 3) {
                                    if (xmlPullParser.getEventType() == 2) {
                                        if ("Creative".equals(xmlPullParser.getName())) {
                                            IlO(context, xmlPullParser, ilO, i, d);
                                        } else {
                                            Cc.IlO(xmlPullParser);
                                        }
                                    }
                                }
                            } else {
                                Cc.IlO(xmlPullParser);
                            }
                            context = context;
                            xmlPullParser = xmlPullParser;
                            i = i;
                            d = d;
                            break;
                        case "Description":
                            ilO.MY(Cc.MY(xmlPullParser, name));
                            break;
                        case "Error":
                            list.addAll(Cc.IlO(xmlPullParser, name));
                            break;
                        case "Extensions":
                            while (true) {
                                if (xmlPullParser.getEventType() == 3 && VastTagName.EXTENSIONS.equals(xmlPullParser.getName())) {
                                    context = context;
                                    xmlPullParser = xmlPullParser;
                                    i = i;
                                    d = d;
                                    break;
                                } else {
                                    xmlPullParser.next();
                                    if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                        ilO.IlO(tV.IlO(xmlPullParser));
                                    }
                                }
                            }
                            break;
                        case "AdTitle":
                            ilO.IlO(Cc.MY(xmlPullParser, name));
                            break;
                        case "Impression":
                            ilO.IlO().IlO(Cc.IlO(xmlPullParser, name));
                            break;
                        default:
                            Cc.IlO(xmlPullParser);
                            context = context;
                            xmlPullParser = xmlPullParser;
                            i = i;
                            d = d;
                            break;
                    }
                }
            } else {
                ilO.IlO().NV(list);
                return ilO;
            }
        }
    }

    public static void IlO(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.IlO ilO, int i, double d) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(ilO.Bc())) {
                    EO.IlO(xmlPullParser, ilO, i, d);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && ilO.EO() == null) {
                    ilO.IlO(IlO.IlO(context, xmlPullParser));
                } else {
                    Cc.IlO(xmlPullParser);
                }
            }
        }
    }
}
