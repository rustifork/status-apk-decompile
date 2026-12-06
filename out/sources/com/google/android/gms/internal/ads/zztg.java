package com.google.android.gms.internal.ads;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zztg extends zzcp {
    private zzhaf zzd;
    private zzhaf zze;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    @Override // com.google.android.gms.internal.ads.zzco
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzd(ByteBuffer byteBuffer) {
        zzhaf zzhafVar = this.zze;
        zzhafVar.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferZzk = zzk(((iLimit - iPosition) / this.zzb.zze) * this.zzc.zze);
        while (iPosition < iLimit) {
            for (int i = 0; i < zzhafVar.zzh(); i++) {
                int iZzG = (zzfl.zzG(this.zzb.zzd) * zzhafVar.zzi(i)) + iPosition;
                int i2 = this.zzb.zzd;
                if (i2 == 2) {
                    byteBufferZzk.putShort(byteBuffer.getShort(iZzG));
                } else if (i2 == 3) {
                    byteBufferZzk.put(byteBuffer.get(iZzG));
                } else if (i2 == 4) {
                    byteBufferZzk.putFloat(byteBuffer.getFloat(iZzG));
                } else if (i2 == 21) {
                    byte b = byteBuffer.get(byteBuffer.order() == ByteOrder.BIG_ENDIAN ? iZzG : iZzG + 2);
                    byte b2 = byteBuffer.get(iZzG + 1);
                    if (byteBuffer.order() == ByteOrder.BIG_ENDIAN) {
                        iZzG += 2;
                    }
                    int i3 = ((b << Ascii.CAN) & ViewCompat.MEASURED_STATE_MASK) | ((b2 << Ascii.DLE) & 16711680) | ((byteBuffer.get(iZzG) << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                    int i4 = i3 >> 8;
                    zzgtj.zzf((i4 & ViewCompat.MEASURED_STATE_MASK) == 0 || (i4 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i4));
                    zzgtj.zza(byteBufferZzk.remaining() >= 3);
                    byteBufferZzk.put((byte) (byteBufferZzk.order() == ByteOrder.BIG_ENDIAN ? (i3 >> 24) & 255 : i4 & 255)).put((byte) ((i3 >> 16) & 255)).put((byte) (byteBufferZzk.order() == ByteOrder.BIG_ENDIAN ? i4 & 255 : (i3 >> 24) & 255));
                } else if (i2 == 22) {
                    byteBufferZzk.putInt(byteBuffer.getInt(iZzG));
                } else if (i2 != 268435456) {
                    if (i2 != 1342177280) {
                        if (i2 != 1610612736) {
                            if (i2 != 1879048192) {
                                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21);
                                sb.append("Unexpected encoding: ");
                                sb.append(i2);
                                throw new IllegalStateException(sb.toString());
                            }
                            byteBufferZzk.putDouble(byteBuffer.getDouble(iZzG));
                        }
                    }
                }
            }
            iPosition += this.zzb.zze;
        }
        byteBuffer.position(iLimit);
        byteBufferZzk.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    public final zzcl zzm(zzcl zzclVar) throws zzcn {
        zzhaf zzhafVar = this.zzd;
        if (zzhafVar == null) {
            return zzcl.zza;
        }
        int i = zzclVar.zzd;
        if (!zzfl.zzD(i)) {
            throw new zzcn("Unhandled input format:", zzclVar);
        }
        int iZzh = zzhafVar.zzh();
        int i2 = zzclVar.zzc;
        boolean z = i2 != iZzh;
        int i3 = 0;
        while (i3 < iZzh) {
            int iZzi = zzhafVar.zzi(i3);
            if (iZzi >= i2) {
                String string = zzhafVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 59);
                sb.append("Channel map (");
                sb.append(string);
                sb.append(") trying to access non-existent input channel.");
                throw new zzcn(sb.toString(), zzclVar);
            }
            z |= iZzi != i3;
            i3++;
        }
        return z ? new zzcl(zzclVar.zzb, iZzh, i) : zzcl.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    protected final void zzo(zzcm zzcmVar) {
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    protected final void zzp() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzq(zzhaf zzhafVar) {
        this.zzd = zzhafVar;
    }
}
