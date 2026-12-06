package io.bidmachine;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import android.util.Size;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import com.explorestack.protobuf.adcom.OS;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.internal.C6218m;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.Device;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.conversion.StringTypeConversion;
import io.bidmachine.utils.BluetoothUtils;
import io.bidmachine.utils.DeviceUtils;
import io.bidmachine.utils.ProtoSerializerKt;
import io.bidmachine.utils.ProtoUtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006$"}, d2 = {"Lio/bidmachine/DeviceParams;", "", "Lio/bidmachine/DeviceConnectionParams;", "deviceConnectionParams", "<init>", "(Lio/bidmachine/DeviceConnectionParams;)V", "Landroid/content/Context;", "context", "Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;", "maskedSignalsBuilder", "Lio/bidmachine/internal/w;", "privacyGroupRestrictions", "Lio/bidmachine/internal/v;", "privacyDataMasker", "Lio/bidmachine/protobuf/sdk/Device$Builder;", "createDeviceBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/w;Lio/bidmachine/internal/v;)Lio/bidmachine/protobuf/sdk/Device$Builder;", "builder", "", "fillDeviceBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/Device$Builder;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/w;Lio/bidmachine/internal/v;)V", "Lcom/explorestack/protobuf/adcom/ConnectionType;", "connectionType", "Lcom/explorestack/protobuf/adcom/Context$Device$Builder;", "createDeviceContextBuilder", "(Landroid/content/Context;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/w;Lio/bidmachine/internal/v;Lcom/explorestack/protobuf/adcom/ConnectionType;)Lcom/explorestack/protobuf/adcom/Context$Device$Builder;", "fillDeviceContextBuilder", "(Landroid/content/Context;Lcom/explorestack/protobuf/adcom/Context$Device$Builder;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/w;Lio/bidmachine/internal/v;Lcom/explorestack/protobuf/adcom/ConnectionType;)V", "Lio/bidmachine/protobuf/RequestTokenPayload$Builder;", "requestTokenPayloadBuilder", "build", "(Landroid/content/Context;Lio/bidmachine/protobuf/RequestTokenPayload$Builder;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/w;Lio/bidmachine/internal/v;)V", "Lcom/explorestack/protobuf/adcom/Context$Builder;", "contextBuilder", "(Landroid/content/Context;Lcom/explorestack/protobuf/adcom/Context$Builder;Lio/bidmachine/internal/w;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lio/bidmachine/internal/v;Lcom/explorestack/protobuf/adcom/ConnectionType;)V", "Lio/bidmachine/DeviceConnectionParams;", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceParams {
    private final DeviceConnectionParams deviceConnectionParams;

    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.k f9966a;
        final /* synthetic */ Device.Builder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(io.bidmachine.k kVar, Device.Builder builder) {
            super(0);
            this.f9966a = kVar;
            this.b = builder;
        }

        public final void a() {
            String strG = this.f9966a.g();
            if (strG != null) {
                Device.Builder builder = this.b;
                if (!StringsKt.isBlank(strG)) {
                    builder.setIfv(strG);
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.k f9967a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.v c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(io.bidmachine.k kVar, MaskedSignals.Builder builder, io.bidmachine.internal.v vVar) {
            super(0);
            this.f9967a = kVar;
            this.b = builder;
            this.c = vVar;
        }

        public final void a() {
            String strG = this.f9967a.g();
            if (strG != null) {
                MaskedSignals.Builder builder = this.b;
                io.bidmachine.internal.v vVar = this.c;
                if (!StringsKt.isBlank(strG)) {
                    builder.setIfv(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(strG))));
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f9968a;
        final /* synthetic */ Device.Builder b;
        final /* synthetic */ io.bidmachine.k c;
        final /* synthetic */ DeviceInfo d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, Device.Builder builder, io.bidmachine.k kVar, DeviceInfo deviceInfo) {
            super(0);
            this.f9968a = context;
            this.b = builder;
            this.c = kVar;
            this.d = deviceInfo;
        }

        public final void a() {
            String str;
            Set<String> inputLanguageSet = DeviceUtils.getInputLanguageSet(this.f9968a);
            Intrinsics.checkNotNullExpressionValue(inputLanguageSet, "getInputLanguageSet(context)");
            if (!inputLanguageSet.isEmpty()) {
                this.b.addAllInputlanguage(inputLanguageSet);
            }
            Double batteryLevel = DeviceUtils.getBatteryLevel(this.f9968a);
            if (batteryLevel != null) {
                this.b.setBatterylevel((float) batteryLevel.doubleValue());
            }
            String deviceName = DeviceUtils.getDeviceName(this.f9968a);
            if (deviceName != null) {
                Device.Builder builder = this.b;
                if (!StringsKt.isBlank(deviceName)) {
                    builder.setDevicename(deviceName);
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
            Double screenBrightnessRatio = DeviceUtils.getScreenBrightnessRatio(this.f9968a);
            if (screenBrightnessRatio != null) {
                this.b.setScreenbright((float) screenBrightnessRatio.doubleValue());
            }
            this.b.setTime(TimeManager.currentTimeMillis());
            this.b.setLastbootup(SystemClock.elapsedRealtime());
            this.b.setLastbootupV2(this.c.i(this.f9968a));
            Set<String> connectedHeadsets = BluetoothUtils.getConnectedHeadsets(this.f9968a);
            if (connectedHeadsets != null) {
                if (connectedHeadsets.isEmpty()) {
                    connectedHeadsets = null;
                }
                if (connectedHeadsets != null && (str = (String) CollectionsKt.firstOrNull(connectedHeadsets)) != null) {
                    this.b.setHeadsetname(str);
                }
            }
            Long availableDiskSpaceInMB = this.d.getAvailableDiskSpaceInMB();
            if (availableDiskSpaceInMB != null) {
                this.b.setDiskspace(availableDiskSpaceInMB.longValue());
            }
            Long totalDiskSpaceInMB = this.d.getTotalDiskSpaceInMB();
            if (totalDiskSpaceInMB != null) {
                this.b.setTotaldisk(totalDiskSpaceInMB.longValue());
            }
            Long totalMemBytes = this.d.getRam().getTotalMemBytes();
            if (totalMemBytes != null) {
                this.b.setTotalmem(totalMemBytes.longValue());
            }
            Long freeMemBytes = this.d.getRam().getFreeMemBytes();
            if (freeMemBytes != null) {
                this.b.setFreemem(freeMemBytes.longValue());
            }
            String name = this.d.getCpu().getName();
            if (name != null) {
                if (name.length() <= 0) {
                    name = null;
                }
                if (name != null) {
                    this.b.setCpuname(name);
                }
            }
            String vendor = this.d.getCpu().getVendor();
            if (vendor != null) {
                if (vendor.length() <= 0) {
                    vendor = null;
                }
                if (vendor != null) {
                    this.b.setCpuvendor(vendor);
                }
            }
            String name2 = this.d.getGpu().getName();
            if (name2 != null) {
                if (name2.length() <= 0) {
                    name2 = null;
                }
                if (name2 != null) {
                    this.b.setGpuname(name2);
                }
            }
            String vendor2 = this.d.getGpu().getVendor();
            if (vendor2 != null) {
                if (vendor2.length() <= 0) {
                    vendor2 = null;
                }
                if (vendor2 != null) {
                    this.b.setGpuvendor(vendor2);
                }
            }
            String simCarrier = this.d.getSimCarrier();
            if (simCarrier != null) {
                String str2 = simCarrier.length() > 0 ? simCarrier : null;
                if (str2 != null) {
                    this.b.setSimCarrier(StringValue.of(str2));
                }
            }
            Float volumeLevel = this.d.getAudio().getVolumeLevel(this.f9968a);
            if (volumeLevel != null) {
                this.b.setAudioContext(Context.Device.AudioContext.newBuilder().setVolumelevel(volumeLevel.floatValue()).build());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f9969a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.v c;
        final /* synthetic */ io.bidmachine.k d;
        final /* synthetic */ DeviceInfo e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(android.content.Context context, MaskedSignals.Builder builder, io.bidmachine.internal.v vVar, io.bidmachine.k kVar, DeviceInfo deviceInfo) {
            super(0);
            this.f9969a = context;
            this.b = builder;
            this.c = vVar;
            this.d = kVar;
            this.e = deviceInfo;
        }

        public final void a() {
            String str;
            Set<String> inputLanguageSet = DeviceUtils.getInputLanguageSet(this.f9969a);
            Intrinsics.checkNotNullExpressionValue(inputLanguageSet, "getInputLanguageSet(context)");
            if (!inputLanguageSet.isEmpty()) {
                this.b.setInputlanguage(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(inputLanguageSet))));
            }
            Double batteryLevel = DeviceUtils.getBatteryLevel(this.f9969a);
            if (batteryLevel != null) {
                this.b.setBatterylevel(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize((float) batteryLevel.doubleValue()))));
            }
            String deviceName = DeviceUtils.getDeviceName(this.f9969a);
            if (deviceName != null) {
                MaskedSignals.Builder builder = this.b;
                io.bidmachine.internal.v vVar = this.c;
                if (!StringsKt.isBlank(deviceName)) {
                    builder.setDevicename(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(deviceName))));
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
            Double screenBrightnessRatio = DeviceUtils.getScreenBrightnessRatio(this.f9969a);
            if (screenBrightnessRatio != null) {
                this.b.setScreenbright(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize((float) screenBrightnessRatio.doubleValue()))));
            }
            this.b.setTime(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(TimeManager.currentTimeMillis()))));
            this.b.setLastbootup(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(SystemClock.elapsedRealtime()))));
            this.b.setLastbootupV2(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(this.d.i(this.f9969a)))));
            Set<String> connectedHeadsets = BluetoothUtils.getConnectedHeadsets(this.f9969a);
            if (connectedHeadsets != null) {
                if (connectedHeadsets.isEmpty()) {
                    connectedHeadsets = null;
                }
                if (connectedHeadsets != null && (str = (String) CollectionsKt.firstOrNull(connectedHeadsets)) != null) {
                    this.b.setHeadsetname(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(str))));
                }
            }
            Long availableDiskSpaceInMB = this.e.getAvailableDiskSpaceInMB();
            if (availableDiskSpaceInMB != null) {
                this.b.setDiskspace(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(availableDiskSpaceInMB.longValue()))));
            }
            Long totalDiskSpaceInMB = this.e.getTotalDiskSpaceInMB();
            if (totalDiskSpaceInMB != null) {
                this.b.setTotaldisk(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(totalDiskSpaceInMB.longValue()))));
            }
            Long totalMemBytes = this.e.getRam().getTotalMemBytes();
            if (totalMemBytes != null) {
                this.b.setTotalmem(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(totalMemBytes.longValue()))));
            }
            Long freeMemBytes = this.e.getRam().getFreeMemBytes();
            if (freeMemBytes != null) {
                this.b.setFreemem(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(freeMemBytes.longValue()))));
            }
            String name = this.e.getCpu().getName();
            if (name != null) {
                if (name.length() <= 0) {
                    name = null;
                }
                if (name != null) {
                    this.b.setCpuname(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(name))));
                }
            }
            String vendor = this.e.getCpu().getVendor();
            if (vendor != null) {
                if (vendor.length() <= 0) {
                    vendor = null;
                }
                if (vendor != null) {
                    this.b.setCpuvendor(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(vendor))));
                }
            }
            String name2 = this.e.getGpu().getName();
            if (name2 != null) {
                if (name2.length() <= 0) {
                    name2 = null;
                }
                if (name2 != null) {
                    this.b.setGpuname(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(name2))));
                }
            }
            String vendor2 = this.e.getGpu().getVendor();
            if (vendor2 != null) {
                if (vendor2.length() <= 0) {
                    vendor2 = null;
                }
                if (vendor2 != null) {
                    this.b.setGpuvendor(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(vendor2))));
                }
            }
            String simCarrier = this.e.getSimCarrier();
            if (simCarrier != null) {
                String str2 = simCarrier.length() > 0 ? simCarrier : null;
                if (str2 != null) {
                    this.b.setSimCarrier(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(str2))));
                }
            }
            Float volumeLevel = this.e.getAudio().getVolumeLevel(this.f9969a);
            if (volumeLevel != null) {
                this.b.setVolumeLevel(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(volumeLevel.floatValue()))));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class e extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context.Device.Builder f9970a;
        final /* synthetic */ DeviceInfo b;
        final /* synthetic */ android.content.Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context.Device.Builder builder, DeviceInfo deviceInfo, android.content.Context context) {
            super(0);
            this.f9970a = builder;
            this.b = deviceInfo;
            this.c = context;
        }

        public final void a() {
            this.f9970a.setPxratio(this.b.getScreenDensity());
            this.f9970a.setPpi(this.b.getScreenDpi());
            this.f9970a.setModel(this.b.getModel());
            String hwv = this.b.getHWV();
            if (hwv != null) {
                this.f9970a.setHwv(hwv);
            }
            String userAgent = UserAgentManager.getUserAgent(this.c);
            if (userAgent != null) {
                Context.Device.Builder builder = this.f9970a;
                if (!StringsKt.isBlank(userAgent)) {
                    builder.setUa(userAgent);
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaskedSignals.Builder f9971a;
        final /* synthetic */ io.bidmachine.internal.v b;
        final /* synthetic */ DeviceInfo c;
        final /* synthetic */ android.content.Context d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(MaskedSignals.Builder builder, io.bidmachine.internal.v vVar, DeviceInfo deviceInfo, android.content.Context context) {
            super(0);
            this.f9971a = builder;
            this.b = vVar;
            this.c = deviceInfo;
            this.d = context;
        }

        public final void a() {
            this.f9971a.setPxratio(ProtoUtilsKt.toProtoStringValue(this.b.a(ProtoSerializerKt.protoSerialize(this.c.getScreenDensity()))));
            this.f9971a.setPpi(ProtoUtilsKt.toProtoStringValue(this.b.a(ProtoSerializerKt.protoSerialize(this.c.getScreenDpi()))));
            this.f9971a.setModel(ProtoUtilsKt.toProtoStringValue(this.b.a(ProtoSerializerKt.protoSerialize(this.c.getModel()))));
            String hwv = this.c.getHWV();
            if (hwv != null) {
                this.f9971a.setHwv(ProtoUtilsKt.toProtoStringValue(this.b.a(ProtoSerializerKt.protoSerialize(hwv))));
            }
            String userAgent = UserAgentManager.getUserAgent(this.d);
            if (userAgent != null) {
                MaskedSignals.Builder builder = this.f9971a;
                io.bidmachine.internal.v vVar = this.b;
                if (!StringsKt.isBlank(userAgent)) {
                    builder.setUa(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(userAgent))));
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context.Device.Builder f9972a;
        final /* synthetic */ android.content.Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context.Device.Builder builder, android.content.Context context) {
            super(0);
            this.f9972a = builder;
            this.b = context;
        }

        public final void a() {
            this.f9972a.setIfa(AdvertisingDataManager.a(this.b));
            this.f9972a.setLmt(AdvertisingDataManager.a());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class h extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context.Device.Builder f9973a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.v c;
        final /* synthetic */ android.content.Context d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context.Device.Builder builder, MaskedSignals.Builder builder2, io.bidmachine.internal.v vVar, android.content.Context context) {
            super(0);
            this.f9973a = builder;
            this.b = builder2;
            this.c = vVar;
            this.d = context;
        }

        public final void a() {
            this.f9973a.setIfa("00000000-0000-0000-0000-000000000000");
            MaskedSignals.Builder builder = this.b;
            io.bidmachine.internal.v vVar = this.c;
            String strA = AdvertisingDataManager.a(this.d);
            Intrinsics.checkNotNullExpressionValue(strA, "getAdvertisingId(context)");
            builder.setIfa(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(strA))));
            this.b.setLmt(ProtoUtilsKt.toProtoStringValue(this.c.a(ProtoSerializerKt.protoSerialize(AdvertisingDataManager.a()))));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class i extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context.Device.Builder f9974a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Context.Device.Builder builder) {
            super(0);
            this.f9974a = builder;
        }

        public final void a() {
            this.f9974a.setIfa("00000000-0000-0000-0000-000000000000");
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class j extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceInfo f9975a;
        final /* synthetic */ Context.Device.Builder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(DeviceInfo deviceInfo, Context.Device.Builder builder) {
            super(0);
            this.f9975a = deviceInfo;
            this.b = builder;
        }

        public final void a() {
            String phoneMCCMNC = this.f9975a.getPhoneMCCMNC();
            if (phoneMCCMNC != null) {
                Context.Device.Builder builder = this.b;
                if (!StringsKt.isBlank(phoneMCCMNC)) {
                    builder.setMccmnc(phoneMCCMNC);
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
            String phoneCarrier = this.f9975a.getPhoneCarrier();
            if (phoneCarrier != null) {
                Context.Device.Builder builder2 = this.b;
                if (!StringsKt.isBlank(phoneCarrier)) {
                    builder2.setCarrier(phoneCarrier);
                }
                List listEmptyList2 = CollectionsKt.emptyList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listEmptyList2) {
                    if (obj2 instanceof StringTypeConversion) {
                        arrayList2.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class k extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceInfo f9976a;
        final /* synthetic */ MaskedSignals.Builder b;
        final /* synthetic */ io.bidmachine.internal.v c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(DeviceInfo deviceInfo, MaskedSignals.Builder builder, io.bidmachine.internal.v vVar) {
            super(0);
            this.f9976a = deviceInfo;
            this.b = builder;
            this.c = vVar;
        }

        public final void a() {
            String phoneMCCMNC = this.f9976a.getPhoneMCCMNC();
            if (phoneMCCMNC != null) {
                MaskedSignals.Builder builder = this.b;
                io.bidmachine.internal.v vVar = this.c;
                if (!StringsKt.isBlank(phoneMCCMNC)) {
                    builder.setMccmnc(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(phoneMCCMNC))));
                }
                List listEmptyList = CollectionsKt.emptyList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (obj instanceof StringTypeConversion) {
                        arrayList.add(obj);
                    }
                }
            }
            String phoneCarrier = this.f9976a.getPhoneCarrier();
            if (phoneCarrier != null) {
                MaskedSignals.Builder builder2 = this.b;
                io.bidmachine.internal.v vVar2 = this.c;
                if (!StringsKt.isBlank(phoneCarrier)) {
                    builder2.setCarrier(ProtoUtilsKt.toProtoStringValue(vVar2.a(ProtoSerializerKt.protoSerialize(phoneCarrier))));
                }
                List listEmptyList2 = CollectionsKt.emptyList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listEmptyList2) {
                    if (obj2 instanceof StringTypeConversion) {
                        arrayList2.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class l extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f9977a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(android.content.Context context) {
            super(0);
            this.f9977a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Location invoke() {
            return UtilsKt.getLocation(this.f9977a);
        }
    }

    public DeviceParams(DeviceConnectionParams deviceConnectionParams) {
        Intrinsics.checkNotNullParameter(deviceConnectionParams, "deviceConnectionParams");
        this.deviceConnectionParams = deviceConnectionParams;
    }

    private final Device.Builder createDeviceBuilder(android.content.Context context, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.w privacyGroupRestrictions, io.bidmachine.internal.v privacyDataMasker) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Device.Builder builderNewBuilder = Device.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "this");
            fillDeviceBuilder(context, builderNewBuilder, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker);
            objM15024constructorimpl = Result.m15024constructorimpl(builderNewBuilder);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = null;
        }
        return (Device.Builder) objM15024constructorimpl;
    }

    private final Context.Device.Builder createDeviceContextBuilder(android.content.Context context, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.w privacyGroupRestrictions, io.bidmachine.internal.v privacyDataMasker, ConnectionType connectionType) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Context.Device.Builder builderNewBuilder = Context.Device.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "this");
            fillDeviceContextBuilder(context, builderNewBuilder, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker, connectionType);
            objM15024constructorimpl = Result.m15024constructorimpl(builderNewBuilder);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = null;
        }
        return (Context.Device.Builder) objM15024constructorimpl;
    }

    private final void fillDeviceBuilder(android.content.Context context, Device.Builder builder, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.w privacyGroupRestrictions, io.bidmachine.internal.v privacyDataMasker) {
        io.bidmachine.k kVarB = io.bidmachine.k.b();
        Intrinsics.checkNotNullExpressionValue(kVarB, "get()");
        DeviceInfo deviceInfoObtain = DeviceInfo.INSTANCE.obtain(context);
        deviceInfoObtain.updateHwInfo(context);
        builder.setBmIfv(kVarB.g(context));
        io.bidmachine.internal.w.a(privacyGroupRestrictions, new a(kVarB, builder), new b(kVarB, maskedSignalsBuilder, privacyDataMasker), null, 4, null);
        privacyGroupRestrictions.b(new c(context, builder, kVarB, deviceInfoObtain), new d(context, maskedSignalsBuilder, privacyDataMasker, kVarB, deviceInfoObtain));
        Boolean boolIsCharging = DeviceUtils.isCharging(context);
        if (boolIsCharging != null) {
            builder.setCharging(boolIsCharging.booleanValue());
        }
        Boolean boolIsHeadsetConnected = BluetoothUtils.isHeadsetConnected(context);
        if (boolIsHeadsetConnected != null) {
            builder.setHeadset(boolIsHeadsetConnected.booleanValue());
        }
        Boolean boolIsBatterySaverEnabled = DeviceUtils.isBatterySaverEnabled(context);
        if (boolIsBatterySaverEnabled != null) {
            builder.setBatterysaver(boolIsBatterySaverEnabled.booleanValue());
        }
        builder.setDarkmode(DeviceUtils.isDarkModeEnabled(context));
        Boolean boolIsAirplaneModeOn = DeviceUtils.isAirplaneModeOn(context);
        if (boolIsAirplaneModeOn != null) {
            builder.setAirplane(boolIsAirplaneModeOn.booleanValue());
        }
        Boolean boolIsDoNotDisturbOn = DeviceUtils.isDoNotDisturbOn(context);
        if (boolIsDoNotDisturbOn != null) {
            builder.setDnd(boolIsDoNotDisturbOn.booleanValue());
        }
        ConnectionType connectionType = DeviceUtils.getConnectionType(context);
        Intrinsics.checkNotNullExpressionValue(connectionType, "getConnectionType(context)");
        this.deviceConnectionParams.build(context, builder, connectionType);
        builder.setApilevel(Build.VERSION.SDK_INT);
        String timezoneId = TimeManager.getTimezoneId();
        if (timezoneId != null) {
            if (timezoneId.length() <= 0) {
                timezoneId = null;
            }
            if (timezoneId != null) {
                builder.setTimezone(timezoneId);
            }
        }
        builder.setJailbreak(deviceInfoObtain.isDeviceRooted());
        Boolean boolIsRingMuted = deviceInfoObtain.getAudio().isRingMuted(context);
        if (boolIsRingMuted != null) {
            builder.setRingmute(boolIsRingMuted.booleanValue());
        }
        String simCountry = deviceInfoObtain.getSimCountry();
        if (simCountry != null) {
            if (!StringsKt.isBlank(simCountry)) {
                builder.setSimCountry(StringValue.of(simCountry));
            }
            List listEmptyList = CollectionsKt.emptyList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEmptyList) {
                if (obj instanceof StringTypeConversion) {
                    arrayList.add(obj);
                }
            }
        }
        Boolean boolIsNetworkInRoaming = deviceInfoObtain.isNetworkInRoaming();
        if (boolIsNetworkInRoaming != null) {
            builder.setNetworkRoaming(BoolValue.of(boolIsNetworkInRoaming.booleanValue()));
        }
    }

    private final void fillDeviceContextBuilder(android.content.Context context, Context.Device.Builder builder, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.w privacyGroupRestrictions, io.bidmachine.internal.v privacyDataMasker, ConnectionType connectionType) {
        DeviceInfo deviceInfoObtain = DeviceInfo.INSTANCE.obtain(context);
        builder.setType(DeviceInfoKt.toProtobufDeviceType(deviceInfoObtain.getDeviceType()));
        builder.setOs(OS.OS_ANDROID);
        builder.setOsv(DeviceUtils.getOsVersion());
        builder.setMake(DeviceUtils.getManufacturer());
        String language = Locale.getDefault().getLanguage();
        if (language != null && !StringsKt.isBlank(language)) {
            builder.setLang(language);
        }
        List listEmptyList = CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (obj instanceof StringTypeConversion) {
                arrayList.add(obj);
            }
        }
        if (connectionType == null) {
            connectionType = DeviceUtils.getConnectionType(context);
            Intrinsics.checkNotNullExpressionValue(connectionType, "getConnectionType(context)");
        }
        builder.setContype(connectionType);
        this.deviceConnectionParams.build(context, builder, connectionType);
        Size screenSize = Utils.getScreenSize(context);
        Intrinsics.checkNotNullExpressionValue(screenSize, "getScreenSize(context)");
        builder.setW(screenSize.getWidth());
        builder.setH(screenSize.getHeight());
        privacyGroupRestrictions.b(new e(builder, deviceInfoObtain, context), new f(maskedSignalsBuilder, privacyDataMasker, deviceInfoObtain, context));
        privacyGroupRestrictions.a(new g(builder, context), new h(builder, maskedSignalsBuilder, privacyDataMasker, context), new i(builder));
        privacyGroupRestrictions.c(new j(deviceInfoObtain, builder), new k(deviceInfoObtain, maskedSignalsBuilder, privacyDataMasker));
        builder.setGeo(C6218m.a(maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker, new l(context)).build());
    }

    public final void build(android.content.Context context, RequestTokenPayload.Builder requestTokenPayloadBuilder, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.w privacyGroupRestrictions, io.bidmachine.internal.v privacyDataMasker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTokenPayloadBuilder, "requestTokenPayloadBuilder");
        Intrinsics.checkNotNullParameter(maskedSignalsBuilder, "maskedSignalsBuilder");
        Intrinsics.checkNotNullParameter(privacyGroupRestrictions, "privacyGroupRestrictions");
        Intrinsics.checkNotNullParameter(privacyDataMasker, "privacyDataMasker");
        Device.Builder builderCreateDeviceBuilder = createDeviceBuilder(context, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker);
        if (builderCreateDeviceBuilder != null) {
            requestTokenPayloadBuilder.setDeviceData(builderCreateDeviceBuilder);
        }
    }

    public final void build(android.content.Context context, Context.Builder contextBuilder, io.bidmachine.internal.w privacyGroupRestrictions, MaskedSignals.Builder maskedSignalsBuilder, io.bidmachine.internal.v privacyDataMasker, ConnectionType connectionType) {
        Device deviceBuild;
        Any anyPack;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextBuilder, "contextBuilder");
        Intrinsics.checkNotNullParameter(privacyGroupRestrictions, "privacyGroupRestrictions");
        Intrinsics.checkNotNullParameter(maskedSignalsBuilder, "maskedSignalsBuilder");
        Intrinsics.checkNotNullParameter(privacyDataMasker, "privacyDataMasker");
        Context.Device.Builder builderCreateDeviceContextBuilder = createDeviceContextBuilder(context, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker, connectionType);
        if (builderCreateDeviceContextBuilder == null) {
            return;
        }
        Device.Builder builderCreateDeviceBuilder = createDeviceBuilder(context, maskedSignalsBuilder, privacyGroupRestrictions, privacyDataMasker);
        if (builderCreateDeviceBuilder != null && (deviceBuild = builderCreateDeviceBuilder.build()) != null && (anyPack = Any.pack(deviceBuild)) != null) {
            builderCreateDeviceContextBuilder.addExtProto(anyPack);
        }
        contextBuilder.setDevice(builderCreateDeviceContextBuilder.build());
    }
}
