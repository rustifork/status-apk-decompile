package com.moloco.sdk.internal.ortb.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.moloco.sdk.internal.ortb.model.B;
import com.moloco.sdk.internal.ortb.model.D;
import com.moloco.sdk.internal.ortb.model.y;
import com.moloco.sdk.internal.ortb.model.z;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0001\u0018\u0000 /2\u00020\u0001:\u0002\u0019 BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b \u0010\u001f\u001a\u0004\b\u0019\u0010'R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u001f\u001a\u0004\b*\u0010+R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010-\u0012\u0004\b(\u0010\u001f\u001a\u0004\b%\u0010.¨\u00060"}, d2 = {"Lcom/moloco/sdk/internal/ortb/model/f;", "", "Lcom/moloco/sdk/internal/ortb/model/B;", "player", "", "mtid", "Lcom/moloco/sdk/internal/ortb/model/z;", "configs", "Lcom/moloco/sdk/internal/ortb/model/D;", "sdkEvents", "Lcom/moloco/sdk/internal/ortb/model/y;", "molocoSdkClickMetaData", "<init>", "(Lcom/moloco/sdk/internal/ortb/model/B;Ljava/lang/String;Lcom/moloco/sdk/internal/ortb/model/z;Lcom/moloco/sdk/internal/ortb/model/D;Lcom/moloco/sdk/internal/ortb/model/y;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/moloco/sdk/internal/ortb/model/B;Ljava/lang/String;Lcom/moloco/sdk/internal/ortb/model/z;Lcom/moloco/sdk/internal/ortb/model/D;Lcom/moloco/sdk/internal/ortb/model/y;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/moloco/sdk/internal/ortb/model/f;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/moloco/sdk/internal/ortb/model/B;", "g", "()Lcom/moloco/sdk/internal/ortb/model/B;", "h", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "f", "c", "Lcom/moloco/sdk/internal/ortb/model/z;", "()Lcom/moloco/sdk/internal/ortb/model/z;", "d", "Lcom/moloco/sdk/internal/ortb/model/D;", "i", "()Lcom/moloco/sdk/internal/ortb/model/D;", "j", "Lcom/moloco/sdk/internal/ortb/model/y;", "()Lcom/moloco/sdk/internal/ortb/model/y;", "Companion", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
@Serializable
public final class C5108f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final B player;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String mtid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final z configs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final D sdkEvents;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final y molocoSdkClickMetaData;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.f$a */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements GeneratedSerializer<C5108f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8744a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f8744a = aVar;
            b = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.BidExt", aVar, 5);
            pluginGeneratedSerialDescriptor.addElement("player", true);
            pluginGeneratedSerialDescriptor.addElement("mtid", true);
            pluginGeneratedSerialDescriptor.addElement("moloco_sdk_configs", true);
            pluginGeneratedSerialDescriptor.addElement("moloco_sdk_events", true);
            pluginGeneratedSerialDescriptor.addElement("moloco_sdk_click_metadata", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C5108f deserialize(Decoder decoder) {
            int i;
            B b2;
            String str;
            z zVar;
            D d;
            y yVar;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            B b3 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                B b4 = (B) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, B.a.f8721a, null);
                String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
                z zVar2 = (z) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, z.a.f8781a, null);
                b2 = b4;
                d = (D) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, D.a.f8725a, null);
                yVar = (y) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, y.a.f8779a, null);
                zVar = zVar2;
                str = str2;
                i = 31;
            } else {
                boolean z = true;
                int i2 = 0;
                String str3 = null;
                z zVar3 = null;
                D d2 = null;
                y yVar2 = null;
                while (z) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        b3 = (B) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, B.a.f8721a, b3);
                        i2 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str3);
                        i2 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        zVar3 = (z) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, z.a.f8781a, zVar3);
                        i2 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        d2 = (D) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, D.a.f8725a, d2);
                        i2 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        yVar2 = (y) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, y.a.f8779a, yVar2);
                        i2 |= 16;
                    }
                }
                i = i2;
                b2 = b3;
                str = str3;
                zVar = zVar3;
                d = d2;
                yVar = yVar2;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new C5108f(i, b2, str, zVar, d, yVar, (SerializationConstructorMarker) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.getNullable(B.a.f8721a), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(z.a.f8781a), BuiltinSerializersKt.getNullable(D.a.f8725a), BuiltinSerializersKt.getNullable(y.a.f8779a)};
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, C5108f value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            C5108f.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<C5108f> serializer() {
            return a.f8744a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C5108f() {
        this((B) null, (String) null, (z) null, (D) null, (y) null, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void a(C5108f self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.player != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, B.a.f8721a, self.player);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mtid != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.mtid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.configs != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, z.a.f8781a, self.configs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.sdkEvents != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, D.a.f8725a, self.sdkEvents);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.molocoSdkClickMetaData == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, y.a.f8779a, self.molocoSdkClickMetaData);
    }

    @SerialName("moloco_sdk_configs")
    public static /* synthetic */ void b() {
    }

    @SerialName("moloco_sdk_click_metadata")
    public static /* synthetic */ void d() {
    }

    @SerialName("mtid")
    public static /* synthetic */ void f() {
    }

    @SerialName("player")
    public static /* synthetic */ void h() {
    }

    @SerialName("moloco_sdk_events")
    public static /* synthetic */ void j() {
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final y getMolocoSdkClickMetaData() {
        return this.molocoSdkClickMetaData;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMtid() {
        return this.mtid;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final B getPlayer() {
        return this.player;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final D getSdkEvents() {
        return this.sdkEvents;
    }

    public /* synthetic */ C5108f(int i, B b, String str, z zVar, D d, y yVar, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.player = null;
        } else {
            this.player = b;
        }
        if ((i & 2) == 0) {
            this.mtid = null;
        } else {
            this.mtid = str;
        }
        if ((i & 4) == 0) {
            this.configs = null;
        } else {
            this.configs = zVar;
        }
        if ((i & 8) == 0) {
            this.sdkEvents = null;
        } else {
            this.sdkEvents = d;
        }
        if ((i & 16) == 0) {
            this.molocoSdkClickMetaData = null;
        } else {
            this.molocoSdkClickMetaData = yVar;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final z getConfigs() {
        return this.configs;
    }

    public C5108f(B b, String str, z zVar, D d, y yVar) {
        this.player = b;
        this.mtid = str;
        this.configs = zVar;
        this.sdkEvents = d;
        this.molocoSdkClickMetaData = yVar;
    }

    public /* synthetic */ C5108f(B b, String str, z zVar, D d, y yVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : b, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : zVar, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : yVar);
    }
}
