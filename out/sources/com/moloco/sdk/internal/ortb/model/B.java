package com.moloco.sdk.internal.ortb.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.ortb.model.A;
import com.moloco.sdk.internal.ortb.model.C;
import com.moloco.sdk.internal.ortb.model.C5103a;
import com.moloco.sdk.internal.ortb.model.C5104b;
import com.moloco.sdk.internal.ortb.model.C5105c;
import com.moloco.sdk.internal.ortb.model.F;
import com.moloco.sdk.internal.ortb.model.G;
import com.moloco.sdk.internal.ortb.model.i;
import com.moloco.sdk.internal.ortb.model.k;
import com.moloco.sdk.internal.ortb.model.n;
import com.moloco.sdk.internal.ortb.model.x;
import io.bidmachine.iab.vast.tags.VastAttributes;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b6\b\u0001\u0018\u0000 \\2\u00020\u0001:\u0002(/B\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cB\u009b\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001b\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010*\u0012\u0004\b-\u0010.\u001a\u0004\b+\u0010,R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010*\u0012\u0004\b1\u0010.\u001a\u0004\b0\u0010,R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u0010.\u001a\u0004\b4\u00105R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010.\u001a\u0004\b9\u0010:R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010.\u001a\u0004\b>\u0010?R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010B\u0012\u0004\bE\u0010.\u001a\u0004\bC\u0010DR\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010F\u0012\u0004\bA\u0010.\u001a\u0004\b<\u0010GR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010H\u0012\u0004\bK\u0010.\u001a\u0004\bI\u0010JR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010M\u0012\u0004\bP\u0010.\u001a\u0004\bN\u0010OR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010R\u0012\u0004\bQ\u0010.\u001a\u0004\bL\u0010SR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010T\u0012\u0004\b/\u0010.\u001a\u0004\b(\u0010UR\"\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010V\u0012\u0004\b7\u0010.\u001a\u0004\b2\u0010WR\"\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010X\u0012\u0004\b[\u0010.\u001a\u0004\bY\u0010Z¨\u0006]"}, d2 = {"Lcom/moloco/sdk/internal/ortb/model/B;", "", "Lcom/moloco/sdk/internal/ortb/model/F;", "skip", "close", "Lcom/moloco/sdk/internal/ortb/model/C;", "progressBar", "Lcom/moloco/sdk/internal/ortb/model/A;", CampaignEx.JSON_NATIVE_VIDEO_MUTE, "Lcom/moloco/sdk/internal/ortb/model/i;", "cta", "", "isAllAreaClickable", "Lcom/moloco/sdk/internal/ortb/model/c;", "autoStore", "Lcom/moloco/sdk/internal/ortb/model/G;", "vastPrivacyIcon", "Lcom/moloco/sdk/internal/ortb/model/n;", "dec", "Lcom/moloco/sdk/internal/ortb/model/k;", "countDownTimer", "Lcom/moloco/sdk/internal/ortb/model/a;", "androidInline", "Lcom/moloco/sdk/internal/ortb/model/b;", "autoInline", "Lcom/moloco/sdk/internal/ortb/model/x;", "inlineTextButton", "<init>", "(Lcom/moloco/sdk/internal/ortb/model/F;Lcom/moloco/sdk/internal/ortb/model/F;Lcom/moloco/sdk/internal/ortb/model/C;Lcom/moloco/sdk/internal/ortb/model/A;Lcom/moloco/sdk/internal/ortb/model/i;ZLcom/moloco/sdk/internal/ortb/model/c;Lcom/moloco/sdk/internal/ortb/model/G;Lcom/moloco/sdk/internal/ortb/model/n;Lcom/moloco/sdk/internal/ortb/model/k;Lcom/moloco/sdk/internal/ortb/model/a;Lcom/moloco/sdk/internal/ortb/model/b;Lcom/moloco/sdk/internal/ortb/model/x;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/moloco/sdk/internal/ortb/model/F;Lcom/moloco/sdk/internal/ortb/model/F;Lcom/moloco/sdk/internal/ortb/model/C;Lcom/moloco/sdk/internal/ortb/model/A;Lcom/moloco/sdk/internal/ortb/model/i;ZLcom/moloco/sdk/internal/ortb/model/c;Lcom/moloco/sdk/internal/ortb/model/G;Lcom/moloco/sdk/internal/ortb/model/n;Lcom/moloco/sdk/internal/ortb/model/k;Lcom/moloco/sdk/internal/ortb/model/a;Lcom/moloco/sdk/internal/ortb/model/b;Lcom/moloco/sdk/internal/ortb/model/x;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/moloco/sdk/internal/ortb/model/B;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/moloco/sdk/internal/ortb/model/F;", "u", "()Lcom/moloco/sdk/internal/ortb/model/F;", "v", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "h", "c", "Lcom/moloco/sdk/internal/ortb/model/C;", "s", "()Lcom/moloco/sdk/internal/ortb/model/C;", "t", "d", "Lcom/moloco/sdk/internal/ortb/model/A;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/moloco/sdk/internal/ortb/model/A;", "r", "e", "Lcom/moloco/sdk/internal/ortb/model/i;", CampaignEx.JSON_KEY_AD_K, "()Lcom/moloco/sdk/internal/ortb/model/i;", "l", "f", "Z", VastAttributes.VERTICAL_POSITION, "()Z", "z", "Lcom/moloco/sdk/internal/ortb/model/c;", "()Lcom/moloco/sdk/internal/ortb/model/c;", "Lcom/moloco/sdk/internal/ortb/model/G;", "w", "()Lcom/moloco/sdk/internal/ortb/model/G;", VastAttributes.HORIZONTAL_POSITION, "i", "Lcom/moloco/sdk/internal/ortb/model/n;", "m", "()Lcom/moloco/sdk/internal/ortb/model/n;", "n", "j", "Lcom/moloco/sdk/internal/ortb/model/k;", "()Lcom/moloco/sdk/internal/ortb/model/k;", "Lcom/moloco/sdk/internal/ortb/model/a;", "()Lcom/moloco/sdk/internal/ortb/model/a;", "Lcom/moloco/sdk/internal/ortb/model/b;", "()Lcom/moloco/sdk/internal/ortb/model/b;", "Lcom/moloco/sdk/internal/ortb/model/x;", "o", "()Lcom/moloco/sdk/internal/ortb/model/x;", "p", "Companion", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
@Serializable
public final class B {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f8719n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final F skip;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final F close;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C progressBar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final A mute;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final i cta;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isAllAreaClickable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final C5105c autoStore;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final G vastPrivacyIcon;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final n dec;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final k countDownTimer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final C5103a androidInline;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final C5104b autoInline;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final x inlineTextButton;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements GeneratedSerializer<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8721a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f8721a = aVar;
            b = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Player", aVar, 13);
            pluginGeneratedSerialDescriptor.addElement("skip", true);
            pluginGeneratedSerialDescriptor.addElement("close", false);
            pluginGeneratedSerialDescriptor.addElement("progress_bar", true);
            pluginGeneratedSerialDescriptor.addElement(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
            pluginGeneratedSerialDescriptor.addElement("cta", true);
            pluginGeneratedSerialDescriptor.addElement("is_all_area_clickable", false);
            pluginGeneratedSerialDescriptor.addElement("auto_store", true);
            pluginGeneratedSerialDescriptor.addElement("vast_privacy_icon", true);
            pluginGeneratedSerialDescriptor.addElement("dec", true);
            pluginGeneratedSerialDescriptor.addElement("countdown_timer", true);
            pluginGeneratedSerialDescriptor.addElement("android_inline", true);
            pluginGeneratedSerialDescriptor.addElement("auto_inline", true);
            pluginGeneratedSerialDescriptor.addElement("inline_button", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final B deserialize(Decoder decoder) {
            F f;
            F f2;
            x xVar;
            C5104b c5104b;
            k kVar;
            G g;
            i iVar;
            C5103a c5103a;
            C5105c c5105c;
            A a2;
            int i;
            boolean z;
            n nVar;
            C c;
            F f3;
            int i2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            F f4 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                F.a aVar = F.a.f8729a;
                F f5 = (F) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, aVar, null);
                f = (F) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, aVar, null);
                C c2 = (C) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, C.a.f8723a, null);
                A a3 = (A) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, A.a.f8718a, null);
                i iVar2 = (i) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, i.a.f8749a, null);
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                C5105c c5105c2 = (C5105c) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, C5105c.a.f8738a, null);
                G g2 = (G) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, G.a.f8731a, null);
                n nVar2 = (n) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, n.a.f8758a, null);
                k kVar2 = (k) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, k.a.f8752a, null);
                C5103a c5103a2 = (C5103a) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, C5103a.C1508a.f8734a, null);
                C5104b c5104b2 = (C5104b) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, C5104b.a.f8736a, null);
                xVar = (x) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, x.a.f8777a, null);
                c5104b = c5104b2;
                c5103a = c5103a2;
                kVar = kVar2;
                g = g2;
                c5105c = c5105c2;
                z = zDecodeBooleanElement;
                a2 = a3;
                nVar = nVar2;
                iVar = iVar2;
                c = c2;
                i = 8191;
                f2 = f5;
            } else {
                int i3 = 0;
                boolean zDecodeBooleanElement2 = false;
                f = null;
                x xVar2 = null;
                C5104b c5104b3 = null;
                k kVar3 = null;
                n nVar3 = null;
                G g3 = null;
                i iVar3 = null;
                C5103a c5103a3 = null;
                C5105c c5105c3 = null;
                A a4 = null;
                boolean z2 = true;
                C c3 = null;
                while (z2) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z2 = false;
                            i3 = i3;
                            break;
                        case 0:
                            f4 = (F) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, F.a.f8729a, f4);
                            i3 |= 1;
                            break;
                        case 1:
                            f3 = f4;
                            f = (F) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, F.a.f8729a, f);
                            i2 = i3 | 2;
                            i3 = i2;
                            f4 = f3;
                            break;
                        case 2:
                            f3 = f4;
                            c3 = (C) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, C.a.f8723a, c3);
                            i2 = i3 | 4;
                            i3 = i2;
                            f4 = f3;
                            break;
                        case 3:
                            f3 = f4;
                            a4 = (A) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, A.a.f8718a, a4);
                            i2 = i3 | 8;
                            i3 = i2;
                            f4 = f3;
                            break;
                        case 4:
                            f3 = f4;
                            iVar3 = (i) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, i.a.f8749a, iVar3);
                            i2 = i3 | 16;
                            i3 = i2;
                            f4 = f3;
                            break;
                        case 5:
                            f3 = f4;
                            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                            i3 |= 32;
                            f4 = f3;
                            break;
                        case 6:
                            f3 = f4;
                            c5105c3 = (C5105c) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, C5105c.a.f8738a, c5105c3);
                            i3 |= 64;
                            f4 = f3;
                            break;
                        case 7:
                            f3 = f4;
                            g3 = (G) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, G.a.f8731a, g3);
                            i3 |= 128;
                            f4 = f3;
                            break;
                        case 8:
                            f3 = f4;
                            nVar3 = (n) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, n.a.f8758a, nVar3);
                            i3 |= 256;
                            f4 = f3;
                            break;
                        case 9:
                            f3 = f4;
                            kVar3 = (k) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, k.a.f8752a, kVar3);
                            i3 |= 512;
                            f4 = f3;
                            break;
                        case 10:
                            f3 = f4;
                            c5103a3 = (C5103a) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, C5103a.C1508a.f8734a, c5103a3);
                            i3 |= 1024;
                            f4 = f3;
                            break;
                        case 11:
                            f3 = f4;
                            c5104b3 = (C5104b) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, C5104b.a.f8736a, c5104b3);
                            i3 |= 2048;
                            f4 = f3;
                            break;
                        case 12:
                            xVar2 = (x) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, x.a.f8777a, xVar2);
                            i3 |= 4096;
                            f4 = f4;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                f2 = f4;
                xVar = xVar2;
                c5104b = c5104b3;
                kVar = kVar3;
                g = g3;
                iVar = iVar3;
                c5103a = c5103a3;
                c5105c = c5105c3;
                a2 = a4;
                i = i3;
                z = zDecodeBooleanElement2;
                nVar = nVar3;
                c = c3;
            }
            F f6 = f;
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new B(i, f2, f6, c, a2, iVar, z, c5105c, g, nVar, kVar, c5103a, c5104b, xVar, (SerializationConstructorMarker) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            F.a aVar = F.a.f8729a;
            return new KSerializer[]{BuiltinSerializersKt.getNullable(aVar), aVar, BuiltinSerializersKt.getNullable(C.a.f8723a), A.a.f8718a, BuiltinSerializersKt.getNullable(i.a.f8749a), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(C5105c.a.f8738a), BuiltinSerializersKt.getNullable(G.a.f8731a), BuiltinSerializersKt.getNullable(n.a.f8758a), BuiltinSerializersKt.getNullable(k.a.f8752a), BuiltinSerializersKt.getNullable(C5103a.C1508a.f8734a), BuiltinSerializersKt.getNullable(C5104b.a.f8736a), BuiltinSerializersKt.getNullable(x.a.f8777a)};
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, B value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            B.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.B$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<B> serializer() {
            return a.f8721a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ B(int i, F f, F f2, C c, A a2, i iVar, boolean z, C5105c c5105c, G g, n nVar, k kVar, C5103a c5103a, C5104b c5104b, x xVar, SerializationConstructorMarker serializationConstructorMarker) {
        if (42 != (i & 42)) {
            PluginExceptionsKt.throwMissingFieldException(i, 42, a.f8721a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.skip = null;
        } else {
            this.skip = f;
        }
        this.close = f2;
        if ((i & 4) == 0) {
            this.progressBar = null;
        } else {
            this.progressBar = c;
        }
        this.mute = a2;
        if ((i & 16) == 0) {
            this.cta = null;
        } else {
            this.cta = iVar;
        }
        this.isAllAreaClickable = z;
        if ((i & 64) == 0) {
            this.autoStore = null;
        } else {
            this.autoStore = c5105c;
        }
        if ((i & 128) == 0) {
            this.vastPrivacyIcon = null;
        } else {
            this.vastPrivacyIcon = g;
        }
        if ((i & 256) == 0) {
            this.dec = null;
        } else {
            this.dec = nVar;
        }
        if ((i & 512) == 0) {
            this.countDownTimer = null;
        } else {
            this.countDownTimer = kVar;
        }
        if ((i & 1024) == 0) {
            this.androidInline = null;
        } else {
            this.androidInline = c5103a;
        }
        if ((i & 2048) == 0) {
            this.autoInline = null;
        } else {
            this.autoInline = c5104b;
        }
        if ((i & 4096) == 0) {
            this.inlineTextButton = null;
        } else {
            this.inlineTextButton = xVar;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void a(B self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.skip != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, F.a.f8729a, self.skip);
        }
        output.encodeSerializableElement(serialDesc, 1, F.a.f8729a, self.close);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.progressBar != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, C.a.f8723a, self.progressBar);
        }
        output.encodeSerializableElement(serialDesc, 3, A.a.f8718a, self.mute);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.cta != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, i.a.f8749a, self.cta);
        }
        output.encodeBooleanElement(serialDesc, 5, self.isAllAreaClickable);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.autoStore != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, C5105c.a.f8738a, self.autoStore);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.vastPrivacyIcon != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, G.a.f8731a, self.vastPrivacyIcon);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.dec != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, n.a.f8758a, self.dec);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.countDownTimer != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, k.a.f8752a, self.countDownTimer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.androidInline != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, C5103a.C1508a.f8734a, self.androidInline);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.autoInline != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, C5104b.a.f8736a, self.autoInline);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.inlineTextButton == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 12, x.a.f8777a, self.inlineTextButton);
    }

    @SerialName("android_inline")
    public static /* synthetic */ void b() {
    }

    @SerialName("auto_inline")
    public static /* synthetic */ void d() {
    }

    @SerialName("auto_store")
    public static /* synthetic */ void f() {
    }

    @SerialName("close")
    public static /* synthetic */ void h() {
    }

    @SerialName("countdown_timer")
    public static /* synthetic */ void j() {
    }

    @SerialName("cta")
    public static /* synthetic */ void l() {
    }

    @SerialName("dec")
    public static /* synthetic */ void n() {
    }

    @SerialName("inline_button")
    public static /* synthetic */ void p() {
    }

    @SerialName(CampaignEx.JSON_NATIVE_VIDEO_MUTE)
    public static /* synthetic */ void r() {
    }

    @SerialName("progress_bar")
    public static /* synthetic */ void t() {
    }

    @SerialName("skip")
    public static /* synthetic */ void v() {
    }

    @SerialName("vast_privacy_icon")
    public static /* synthetic */ void x() {
    }

    @SerialName("is_all_area_clickable")
    public static /* synthetic */ void z() {
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C5104b getAutoInline() {
        return this.autoInline;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final C5105c getAutoStore() {
        return this.autoStore;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final F getClose() {
        return this.close;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final k getCountDownTimer() {
        return this.countDownTimer;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final i getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final n getDec() {
        return this.dec;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final x getInlineTextButton() {
        return this.inlineTextButton;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final A getMute() {
        return this.mute;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final C getProgressBar() {
        return this.progressBar;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final F getSkip() {
        return this.skip;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final G getVastPrivacyIcon() {
        return this.vastPrivacyIcon;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getIsAllAreaClickable() {
        return this.isAllAreaClickable;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C5103a getAndroidInline() {
        return this.androidInline;
    }

    public B(F f, F close, C c, A mute, i iVar, boolean z, C5105c c5105c, G g, n nVar, k kVar, C5103a c5103a, C5104b c5104b, x xVar) {
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(mute, "mute");
        this.skip = f;
        this.close = close;
        this.progressBar = c;
        this.mute = mute;
        this.cta = iVar;
        this.isAllAreaClickable = z;
        this.autoStore = c5105c;
        this.vastPrivacyIcon = g;
        this.dec = nVar;
        this.countDownTimer = kVar;
        this.androidInline = c5103a;
        this.autoInline = c5104b;
        this.inlineTextButton = xVar;
    }

    public /* synthetic */ B(F f, F f2, C c, A a2, i iVar, boolean z, C5105c c5105c, G g, n nVar, k kVar, C5103a c5103a, C5104b c5104b, x xVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : f, f2, (i & 4) != 0 ? null : c, a2, (i & 16) != 0 ? null : iVar, z, (i & 64) != 0 ? null : c5105c, (i & 128) != 0 ? null : g, (i & 256) != 0 ? null : nVar, (i & 512) != 0 ? null : kVar, (i & 1024) != 0 ? null : c5103a, (i & 2048) != 0 ? null : c5104b, (i & 4096) != 0 ? null : xVar);
    }
}
