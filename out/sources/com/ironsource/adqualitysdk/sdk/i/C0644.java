package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ױ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0644 extends AbstractC1111 {
    static {
        StringFog.decrypt("fK4MXY5eKvVIvwpyiUs=\n", "G8t4G+csWYE=\n");
        StringFog.decrypt("LEvpnxgjMOcuS++WKCMFwDpQ4JoJNA==\n", "TzmM/mxGY4I=\n");
        StringFog.decrypt("Vl9PT8ajCs1F\n", "MTo7AKTJb64=\n");
        StringFog.decrypt("etVLWkxMMPlpww==\n", "HbA/FS4mVZo=\n");
        StringFog.decrypt("JCMidH4jNwM3AD9ecC0=\n", "Q0ZWOxxJUmA=\n");
        StringFog.decrypt("MWoJuHyk+9EiWRyba6s=\n", "Vg999x7OnrI=\n");
        StringFog.decrypt("1uL8FVu7KpbFweE/VbU8\n", "sYeIWjnRT/U=\n");
        StringFog.decrypt("ilQZbLNeHH2ZZwxPpFEK\n", "7TFtI9E0eR4=\n");
        StringFog.decrypt("kTJnWh9g+uWyMmtKClL68p85bg==\n", "9lcJP20BjoA=\n");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static ArrayList m10970(ArrayList arrayList) {
        Object objM11219;
        C0774 c0774;
        Class<?> cls;
        int size = arrayList.size();
        Class<?> cls2 = null;
        cls2 = null;
        Object objM112192 = null;
        if (size == 2) {
            if (arrayList.get(0) instanceof Class) {
                cls2 = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
                objM11219 = null;
            } else {
                objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
                if (objM11219 != null) {
                    cls2 = objM11219.getClass();
                }
            }
            c0774 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
        } else if (size != 3) {
            c0774 = null;
            objM11219 = null;
        } else {
            if (arrayList.get(0) instanceof Class) {
                cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
                if (arrayList.get(1) instanceof C0774) {
                    c0774 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
                } else {
                    objM112192 = AbstractC1111.m11219(arrayList, 1, Object.class);
                    c0774 = (C0774) AbstractC1111.m11219(arrayList, 2, C0774.class);
                }
            } else {
                objM112192 = AbstractC1111.m11219(arrayList, 0, Object.class);
                cls = objM112192.getClass();
                c0774 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
            }
            Object obj = objM112192;
            cls2 = cls;
            objM11219 = obj;
        }
        C0692 c0692 = C0904.m11061().f2481;
        c0692.getClass();
        ArrayList arrayList2 = new ArrayList();
        try {
            C0757 c0757 = C0904.m11061().f2482;
            ArrayList arrayList3 = new ArrayList();
            c0757.m11010(cls2, c0774, arrayList3);
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Field) it.next()).get(objM11219));
            }
            return arrayList2;
        } catch (Throwable unused) {
            AbstractC0522.m10901(c0692.f1831, StringFog.decrypt("SRJuys8Shsl4FHXL2hI=\n", "DGAcpb0y4aw=\n") + c0774.f2102 + StringFog.decrypt("W8vqRuqNUQoU0rM=\n", "e7+TNo+tN3g=\n") + cls2 + StringFog.decrypt("MCQUsW3l\n", "EEd40B6W/WI=\n"));
            return arrayList2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:27:0x00c3, B:29:0x00cf), top: B:33:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m10971(ArrayList arrayList) {
        Object obj;
        Class<?> cls;
        Object objM11219;
        C0774 c0774;
        Object objM112192;
        C0692 c0692;
        int size = arrayList.size();
        try {
            if (size != 2) {
                if (size != 3) {
                    if (size != 4) {
                        objM112192 = null;
                        cls = null;
                        objM11219 = null;
                        c0774 = null;
                    } else {
                        cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
                        objM11219 = AbstractC1111.m11219(arrayList, 1, Object.class);
                        c0774 = (C0774) AbstractC1111.m11219(arrayList, 2, C0774.class);
                        objM112192 = AbstractC1111.m11219(arrayList, 3, Object.class);
                    }
                } else if (arrayList.get(0) instanceof Class) {
                    cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
                    if (arrayList.get(1) instanceof C0774) {
                        c0774 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
                        objM112192 = AbstractC1111.m11219(arrayList, 2, Object.class);
                        objM11219 = null;
                    } else {
                        objM11219 = AbstractC1111.m11219(arrayList, 1, Object.class);
                        c0774 = (C0774) AbstractC1111.m11219(arrayList, 2, C0774.class);
                    }
                } else {
                    Object objM112193 = AbstractC1111.m11219(arrayList, 0, Object.class);
                    Class<?> cls2 = objM112193.getClass();
                    C0774 c07742 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
                    objM112192 = AbstractC1111.m11219(arrayList, 2, Object.class);
                    objM11219 = objM112193;
                    cls = cls2;
                    c0774 = c07742;
                }
                c0692 = C0904.m11061().f2481;
                c0692.getClass();
                Field fieldM11008 = C0904.m11061().f2482.m11008(cls, c0774);
                return fieldM11008 == null ? fieldM11008.get(objM11219) : objM112192;
            }
            if (arrayList.get(0) instanceof Class) {
                cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
                obj = null;
            } else {
                Object objM112194 = AbstractC1111.m11219(arrayList, 0, Object.class);
                if (objM112194 != null) {
                    obj = objM112194;
                    cls = objM112194.getClass();
                } else {
                    obj = objM112194;
                    cls = null;
                }
            }
            objM11219 = obj;
            c0774 = (C0774) AbstractC1111.m11219(arrayList, 1, C0774.class);
            Field fieldM110082 = C0904.m11061().f2482.m11008(cls, c0774);
            if (fieldM110082 == null) {
            }
        } catch (Throwable unused) {
            AbstractC0522.m10901(c0692.f1831, StringFog.decrypt("bnTfmV4HQxBfcsSYSwc=\n", "Kwat9iwnJHU=\n") + c0774.f2102 + StringFog.decrypt("u6SAQ2KqAnj0vdk=\n", "m9D5MweKZAo=\n") + cls + StringFog.decrypt("/WOuFrv/\n", "3QDCd8iM/rA=\n"));
            return null;
        }
        objM112192 = null;
        c0692 = C0904.m11061().f2481;
        c0692.getClass();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static ArrayList m10973(C1212 c1212, C0903 c0903, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC0880 interfaceC0880 : m10977(c1212, c0903, arrayList)) {
            if (interfaceC0880 != null) {
                arrayList2.add(((C0873) interfaceC0880).m11046());
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m10974(C1212 c1212, C0903 c0903, ArrayList arrayList) {
        InterfaceC0880 interfaceC0880M10988;
        Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
        C1263 c1263 = (C1263) AbstractC1111.m11219(arrayList, 1, C1263.class);
        List listM11220 = AbstractC1111.m11220(arrayList, 2);
        if (c1263 != null) {
            interfaceC0880M10988 = C0904.m11061().f2481.m10988(objM11219, c1263.f3867.m11043(new C0674(c1263, c0903, c1212, listM11220), null, c1263.f3865, c1263.f3864));
        } else {
            interfaceC0880M10988 = null;
        }
        if (interfaceC0880M10988 != null) {
            return ((C0873) interfaceC0880M10988).m11046();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C1264 m10976(ArrayList arrayList) {
        return new C1264((List) AbstractC1111.m11219(arrayList, 0, List.class), ((Integer) AbstractC1111.m11219(arrayList, 1, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ArrayList m10977(C1212 c1212, C0903 c0903, ArrayList arrayList) {
        Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
        C1263 c1263 = (C1263) AbstractC1111.m11219(arrayList, 1, C1263.class);
        List listM11220 = AbstractC1111.m11220(arrayList, 2);
        if (c1263 == null) {
            return null;
        }
        C0771 c0771M11043 = c1263.f3867.m11043(new C0673(c1263, c0903, c1212, listM11220), null, c1263.f3865, c1263.f3864);
        C0692 c0692 = C0904.m11061().f2481;
        c0692.getClass();
        C0763 c0763 = new C0763(c0771M11043);
        c0763.f2078 = true;
        c0692.m10987(objM11219, c0763, 0, (C0873) null);
        return new ArrayList(c0763.f2076);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m10972(ArrayList arrayList) {
        int i = 0;
        if (arrayList.get(0) instanceof Class) {
            Class cls = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
            String str = (String) AbstractC1111.m11219(arrayList, 1, String.class);
            C0904.m11061().f2481.getClass();
            return C0692.m10983((Object) null, cls, str);
        }
        Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
        if (arrayList.get(1) instanceof List) {
            JSONArray jSONArray = new JSONArray((Collection) AbstractC1111.m11219(arrayList, 1, List.class));
            C0904.m11061().f2481.getClass();
            while (i < jSONArray.length()) {
                String strM10983 = C0692.m10983(objM11219, objM11219.getClass(), jSONArray.optString(i));
                if (strM10983 != null) {
                    return strM10983;
                }
                i++;
            }
            return null;
        }
        if (arrayList.get(1) instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) AbstractC1111.m11219(arrayList, 1, JSONArray.class);
            C0904.m11061().f2481.getClass();
            if (jSONArray2 != null) {
                while (i < jSONArray2.length()) {
                    String strM109832 = C0692.m10983(objM11219, objM11219.getClass(), jSONArray2.optString(i));
                    if (strM109832 != null) {
                        return strM109832;
                    }
                    i++;
                }
            }
            return null;
        }
        String str2 = (String) AbstractC1111.m11219(arrayList, 1, String.class);
        C0904.m11061().f2481.getClass();
        return C0692.m10983(objM11219, objM11219.getClass(), str2);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m10975(ArrayList arrayList) {
        Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
        List list = (List) AbstractC1111.m11219(arrayList, 1, List.class);
        int iIntValue = ((Integer) AbstractC1111.m11219(arrayList, 2, Integer.class)).intValue();
        C0904.m11061().f2481.getClass();
        return new C1369(list, iIntValue).m11391(objM11219);
    }
}
