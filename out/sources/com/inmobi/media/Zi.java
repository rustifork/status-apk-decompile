package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import expo.modules.updates.codesigning.CodeSigningAlgorithmKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
public final class Zi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4493ga f6314a;
    public final String b;
    public final P4 c;

    public Zi(C4493ga configClient) {
        Intrinsics.checkNotNullParameter(configClient, "configClient");
        this.f6314a = configClient;
        this.b = "Zi";
        this.c = new P4();
    }

    public static final boolean a(Set set, N4 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it.b.getType());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Q4 a(O4 o4, N4 n4) {
        D2 d2B;
        String configType = n4.b.getType();
        Intrinsics.checkNotNullParameter(o4, "<this>");
        Intrinsics.checkNotNullParameter(configType, "configType");
        switch (configType.hashCode()) {
            case -60641721:
                d2B = !configType.equals("crashReporting") ? null : o4.b();
                break;
            case 96432:
                if (configType.equals(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS)) {
                    d2B = o4.a();
                    break;
                }
                break;
            case 3506402:
                if (configType.equals(CodeSigningAlgorithmKt.CODE_SIGNING_METADATA_DEFAULT_KEY_ID)) {
                    d2B = o4.c();
                    break;
                }
                break;
            case 780346297:
                if (configType.equals("telemetry")) {
                    d2B = o4.e();
                    break;
                }
                break;
            case 2088265419:
                if (configType.equals("signals")) {
                    d2B = o4.d();
                    break;
                }
                break;
        }
        if (d2B == null) {
            return new C4(5, n4.b.getLastUpdateTimeStamp(), n4.b.getType());
        }
        C4930vn c4930vnA = this.c.a(d2B, n4);
        int i = c4930vnA.f6780a;
        if (i == 200) {
            Config config = c4930vnA.b;
            config.setLastUpdateTimeStamp(System.currentTimeMillis());
            String tag = this.b;
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            String str = "Config cached successfully: " + n4.b.getType();
            return new R4(200, config);
        }
        if (i != 304) {
            return new C4(c4930vnA.f6780a, n4.b.getLastUpdateTimeStamp(), n4.b.getType());
        }
        Config config2 = c4930vnA.b;
        config2.setLastUpdateTimeStamp(System.currentTimeMillis());
        String tag2 = this.b;
        Intrinsics.checkNotNullExpressionValue(tag2, "tag");
        String str2 = "Config cached successfully: " + n4.b.getType();
        return new R4(304, config2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:27:0x00e5, B:38:0x0129], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:66:0x01f4, B:54:0x01bd], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:76:0x0256, B:78:0x025a], limit reached: 176 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03f1 A[LOOP:4: B:127:0x03eb->B:129:0x03f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0262  */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x04a4 -> B:148:0x04ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:150:0x04d5
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object a(java.lang.String r28, java.lang.String r29, com.inmobi.media.core.config.models.RootConfig r30, java.util.List r31, kotlinx.coroutines.channels.ProducerScope r32, kotlin.coroutines.jvm.internal.ContinuationImpl r33) {
        /*
            Method dump skipped, instruction units count: 1261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Zi.a(java.lang.String, java.lang.String, com.inmobi.media.core.config.models.RootConfig, java.util.List, kotlinx.coroutines.channels.ProducerScope, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[Catch: ClassCastException -> 0x0074, JSONException -> 0x0079, TryCatch #3 {ClassCastException -> 0x0074, JSONException -> 0x0079, blocks: (B:12:0x002a, B:21:0x004e, B:23:0x0052, B:24:0x0056, B:26:0x005c, B:28:0x006b, B:29:0x0072), top: B:39:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[Catch: ClassCastException -> 0x0074, JSONException -> 0x0079, TryCatch #3 {ClassCastException -> 0x0074, JSONException -> 0x0079, blocks: (B:12:0x002a, B:21:0x004e, B:23:0x0052, B:24:0x0056, B:26:0x005c, B:28:0x006b, B:29:0x0072), top: B:39:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Of of, List list, ContinuationImpl continuationImpl) {
        Yi yi;
        ArrayList arrayList;
        O4 o4;
        if (continuationImpl instanceof Yi) {
            yi = (Yi) continuationImpl;
            int i = yi.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yi.e = i - Integer.MIN_VALUE;
            } else {
                yi = new Yi(this, continuationImpl);
            }
        }
        Object obj = yi.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = yi.e;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = yi.b;
            list = yi.f6295a;
            try {
                ResultKt.throwOnFailure(obj);
                o4 = (O4) obj;
                if (o4 == null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(a(o4, (N4) it.next()));
                    }
                    return arrayList;
                }
                throw new JSONException("Error parsing config response");
            } catch (ClassCastException unused) {
                a(list, 2);
                return arrayList;
            } catch (JSONException unused2) {
                a(list, 2);
                return arrayList;
            }
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList2 = new ArrayList();
        try {
            yi.f6295a = list;
            yi.b = arrayList2;
            yi.e = 1;
            Object objA = of.a();
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objA;
            arrayList = arrayList2;
            o4 = (O4) obj;
            if (o4 == null) {
            }
        } catch (ClassCastException unused3) {
            arrayList = arrayList2;
            a(list, 2);
            return arrayList;
        } catch (JSONException unused4) {
            arrayList = arrayList2;
            a(list, 2);
            return arrayList;
        }
        return arrayList;
    }

    public static void a(int i, List list, List list2) {
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("errorCode", Integer.valueOf(i)), TuplesKt.to("name", list), TuplesKt.to("lts", list2), TuplesKt.to("networkType", Y5.o()));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("InvalidConfig", mapMutableMapOf, EnumC4704nm.f6602a);
    }

    public static void a(List list, int i) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((N4) it.next()).b.getType());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((N4) it2.next()).b.getLastUpdateTimeStamp()));
        }
        a(i, arrayList, arrayList2);
    }
}
