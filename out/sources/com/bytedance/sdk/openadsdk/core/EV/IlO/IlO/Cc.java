package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import com.bytedance.sdk.openadsdk.core.EV.EO.IlO;
import com.bytedance.sdk.openadsdk.core.EV.IlO.MY;
import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import io.bidmachine.iab.vast.tags.VastTagName;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends com.bytedance.sdk.openadsdk.core.EV.IlO.MY {
    public static final String Bc = null;

    public Cc(Context context, int i, int i2) {
        super(context, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.EV.IlO.MY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.sdk.openadsdk.core.EV.IlO IlO(String str, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        this.Cc = 0;
        ByteArrayInputStream byteArrayInputStream2 = null;
        if (this.MY == null) {
            this.Cc = -1;
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            this.Cc = -2;
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                    xmlPullParserNewPullParser.setInput(byteArrayInputStream, "UTF-8");
                    xmlPullParserNewPullParser.nextTag();
                    com.bytedance.sdk.openadsdk.core.EV.IlO IlO2 = IlO(xmlPullParserNewPullParser, list);
                    IlO(IlO2);
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException unused) {
                    }
                    return IlO2;
                } catch (Exception unused2) {
                    this.Cc = -3;
                    IlO((com.bytedance.sdk.openadsdk.core.EV.IlO) null);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            byteArrayInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (byteArrayInputStream2 != null) {
            }
            throw th;
        }
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.EV.IlO ilO) {
        if (this.vCE == null) {
            this.vCE = new MY.IlO();
        }
        this.vCE.IlO = this.Cc;
        this.vCE.MY = this.IlO;
        if (ilO != null) {
            this.vCE.EO = ilO.IlO().MY.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.EV.IlO IlO(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list) throws Throwable {
        XmlPullParser xmlPullParser2;
        List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list2;
        XmlPullParser xmlPullParser3;
        List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list3;
        xmlPullParser.require(2, Bc, VastTagName.VAST);
        boolean z = false;
        String strMY = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strMY = MY(xmlPullParser, name);
                } else {
                    if ("Ad".equals(name)) {
                        if (IlO(xmlPullParser.getAttributeValue(Bc, "sequence"))) {
                            while (true) {
                                if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                    xmlPullParser2 = xmlPullParser;
                                    list2 = list;
                                    z = true;
                                    break;
                                }
                                if (xmlPullParser.getEventType() == 2) {
                                    String name2 = xmlPullParser.getName();
                                    if ("InLine".equals(name2)) {
                                        xmlPullParser3 = xmlPullParser;
                                        list3 = list;
                                        com.bytedance.sdk.openadsdk.core.EV.IlO IlO2 = MY.IlO(this.MY, xmlPullParser3, list3, this.EO, this.tV);
                                        if (IlO2 != null) {
                                            if (!TextUtils.isEmpty(IlO2.Bc())) {
                                                return IlO2;
                                            }
                                            this.Cc = -6;
                                            return null;
                                        }
                                    } else {
                                        xmlPullParser3 = xmlPullParser;
                                        list3 = list;
                                        if ("Wrapper".equals(name2)) {
                                            com.bytedance.sdk.openadsdk.core.EV.IlO ilOMY = MY(xmlPullParser3, list3);
                                            if (ilOMY != null) {
                                                return ilOMY;
                                            }
                                        } else {
                                            IlO(xmlPullParser3);
                                        }
                                    }
                                    xmlPullParser = xmlPullParser3;
                                    list = list3;
                                }
                            }
                        } else {
                            IlO(xmlPullParser);
                            z = true;
                        }
                    } else {
                        xmlPullParser2 = xmlPullParser;
                        list2 = list;
                        IlO(xmlPullParser2);
                    }
                    xmlPullParser = xmlPullParser2;
                    list = list2;
                }
            }
        }
        if (!z) {
            this.Cc = -4;
            EO(strMY);
        }
        if (this.Cc == 0) {
            this.Cc = -5;
        }
        return null;
    }

    private void EO(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(Collections.singletonList(new EO.IlO(str).IlO()), this.IlO > 0 ? com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.NO_ADS_VAST_RESPONSE : com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.UNDEFINED_ERROR, -1L, null), (EO.MY) null);
    }

    static class IlO {
        IlO.MY EO;
        String IlO;
        IlO.EnumC0269IlO MY;
        String tV;
        final List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> Cc = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> vCE = new ArrayList();
        float Bc = Float.MIN_VALUE;

        public IlO() {
        }

        public IlO(String str, IlO.EnumC0269IlO enumC0269IlO, IlO.MY my) {
            IlO(str, enumC0269IlO, my);
        }

        public void IlO(String str, IlO.EnumC0269IlO enumC0269IlO, IlO.MY my) {
            this.IlO = str;
            this.MY = enumC0269IlO;
            this.EO = my;
        }

        public void IlO(String str) {
            this.Cc.add(new EO.IlO(str).IlO());
        }

        public void MY(String str) {
            this.vCE.add(new EO.IlO(str).IlO());
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> IlO(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return tV(MY(xmlPullParser, str));
    }

    public static int MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    public static String MY(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = Bc;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() != 4) {
            strTrim = "";
        } else {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    public static void IlO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static void IlO(XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0017, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.bytedance.sdk.openadsdk.core.EV.IlO MY(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list) throws Throwable {
        String name;
        if (this.IlO >= 5) {
            IlO(xmlPullParser);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.EV.tV tVVar = new com.bytedance.sdk.openadsdk.core.EV.tV(null);
        String strMY = null;
        com.bytedance.sdk.openadsdk.core.EV.EO eoIlO = null;
        while (true) {
            if (xmlPullParser.getEventType() != 3 || !"Wrapper".equals(xmlPullParser.getName())) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "VASTAdTagURI":
                            strMY = MY(MY(xmlPullParser, "VASTAdTagURI"), list);
                            if (!TextUtils.isEmpty(strMY)) {
                                break;
                            } else {
                                IlO(xmlPullParser, "Wrapper", 3);
                                this.Cc = -2;
                                return null;
                            }
                            break;
                        case "Error":
                            list.add(new EO.IlO(MY(xmlPullParser, "Error")).IlO());
                            break;
                        case "TrackingEvents":
                            EO.IlO(xmlPullParser, tVVar);
                            break;
                        case "CompanionAds":
                            eoIlO = com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.IlO.IlO(this.MY, xmlPullParser);
                            break;
                        case "ClickTracking":
                            tVVar.Bc(IlO(xmlPullParser, "ClickTracking"));
                            break;
                        case "Impression":
                            tVVar.IlO(IlO(xmlPullParser, name));
                            break;
                    }
                }
            } else {
                com.bytedance.sdk.openadsdk.core.EV.IlO IlO2 = IlO(strMY, list);
                if (IlO2 != null) {
                    if (IlO2.EO() == null) {
                        IlO2.IlO(eoIlO);
                    }
                    IlO2.IlO().IlO(tVVar);
                }
                return IlO2;
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> IlO(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new EO.IlO(str).IlO(z).IlO());
    }

    private static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> tV(String str) {
        return IlO(str, false);
    }
}
