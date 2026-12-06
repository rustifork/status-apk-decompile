package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzaax extends zzaaq {
    private final boolean zze;
    private final zzaam zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final int zzv;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zzaax(int i, zzbg zzbgVar, int i2, zzaam zzaamVar, int i3, String str, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int iZzj;
        int i6;
        byte b;
        boolean z4;
        zzv zzvVar;
        int i7;
        int i8;
        int i9;
        super(i, zzbgVar, i2);
        this.zzf = zzaamVar;
        int i10 = 1;
        int i11 = true != zzaamVar.zzM ? 16 : 24;
        boolean z5 = zzaamVar.zzL;
        if (!z || (((i7 = (zzvVar = this.zzd).zzw) != -1 && i7 > zzaamVar.zza) || ((i8 = zzvVar.zzx) != -1 && i8 > zzaamVar.zzb))) {
            z2 = false;
        } else {
            float f = zzvVar.zzA;
            if ((f == -1.0f || f <= zzaamVar.zzc) && ((i9 = zzvVar.zzj) == -1 || i9 <= zzaamVar.zzd)) {
                z2 = true;
            }
        }
        this.zze = z2;
        if (z) {
            zzv zzvVar2 = this.zzd;
            int i12 = zzvVar2.zzw;
            if (i12 != -1) {
                int i13 = zzaamVar.zze;
                if (i12 >= 0) {
                    int i14 = zzvVar2.zzx;
                    if (i14 != -1) {
                        int i15 = zzaamVar.zzf;
                        if (i14 >= 0) {
                            float f2 = zzvVar2.zzA;
                            if (f2 != -1.0f) {
                                int i16 = zzaamVar.zzg;
                                if (f2 >= 0.0f) {
                                    int i17 = zzvVar2.zzj;
                                    if (i17 != -1) {
                                        int i18 = zzaamVar.zzh;
                                        if (i17 >= 0) {
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            z3 = false;
        }
        this.zzg = z3;
        this.zzh = zznc.zzac(i3, false);
        zzv zzvVar3 = this.zzd;
        float f3 = zzvVar3.zzA;
        this.zzi = f3 != -1.0f && f3 >= 10.0f;
        this.zzj = zzvVar3.zzj;
        this.zzk = zzvVar3.zzc();
        int i19 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i19 >= zzaamVar.zzo.size()) {
                iZzj = 0;
                i19 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj = zzaay.zzj(this.zzd, (String) zzaamVar.zzo.get(i19), false);
                if (iZzj > 0) {
                    break;
                } else {
                    i19++;
                }
            }
        }
        this.zzm = i19;
        this.zzn = iZzj;
        int i20 = this.zzd.zzf;
        int i21 = zzaamVar.zzp;
        this.zzo = zzaay.zzm(i20, 0);
        int i22 = this.zzd.zzf;
        this.zzq = i22 == 0 || (i22 & 1) != 0;
        this.zzr = zzaay.zzj(this.zzd, str, zzaay.zzi(str) == null);
        int i23 = 0;
        while (true) {
            if (i23 >= zzaamVar.zzm.size()) {
                break;
            }
            String str2 = this.zzd.zzp;
            if (str2 != null && str2.equals(zzaamVar.zzm.get(i23))) {
                i5 = i23;
                break;
            }
            i23++;
        }
        this.zzl = i5;
        this.zzp = zzaay.zzn(this.zzd, zzaamVar.zzn);
        this.zzt = (i3 & 384) == 128;
        this.zzu = (i3 & 64) == 64;
        zzv zzvVar4 = this.zzd;
        String str3 = zzvVar4.zzp;
        if (str3 == null) {
            i6 = 0;
        } else {
            i6 = 4;
            switch (str3.hashCode()) {
                case -1851077871:
                    b = !str3.equals("video/dolby-vision") ? (byte) -1 : (byte) 0;
                    break;
                case -1662735862:
                    b = !str3.equals("video/av01") ? (byte) -1 : (byte) 1;
                    break;
                case -1662541442:
                    b = !str3.equals("video/hevc") ? (byte) -1 : (byte) 2;
                    break;
                case 1331836730:
                    b = !str3.equals("video/avc") ? (byte) -1 : (byte) 4;
                    break;
                case 1599127257:
                    b = !str3.equals("video/x-vnd.on2.vp9") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                i6 = 5;
            } else if (b != 1) {
                if (b == 2) {
                    i6 = 3;
                } else if (b == 3) {
                    i6 = 2;
                } else if (b == 4) {
                    i6 = 1;
                }
            }
        }
        this.zzv = i6;
        if ((zzvVar4.zzf & 16384) != 0) {
            i10 = 0;
        } else {
            zzaam zzaamVar2 = this.zzf;
            if (zznc.zzac(i3, zzaamVar2.zzV) && ((z4 = this.zze) || zzaamVar2.zzK)) {
                if (zznc.zzac(i3, false) && this.zzg && z4 && zzvVar4.zzj != -1) {
                    boolean z6 = zzaamVar2.zzG;
                    boolean z7 = zzaamVar2.zzF;
                    if ((i11 & i3) != 0) {
                        i10 = 2;
                    }
                }
            }
        }
        this.zzs = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzi(zzaax zzaaxVar, zzaax zzaaxVar2) {
        zzgvz zzgvzVarZza = zzgvz.zzg().zzd(zzaaxVar.zzh, zzaaxVar2.zzh).zza(Integer.valueOf(zzaaxVar.zzm), Integer.valueOf(zzaaxVar2.zzm), zzgyg.zzb().zza()).zzb(zzaaxVar.zzn, zzaaxVar2.zzn).zzb(zzaaxVar.zzo, zzaaxVar2.zzo).zza(Integer.valueOf(zzaaxVar.zzp), Integer.valueOf(zzaaxVar2.zzp), zzgyg.zzb().zza()).zzd(zzaaxVar.zzq, zzaaxVar2.zzq).zzb(zzaaxVar.zzr, zzaaxVar2.zzr).zzd(zzaaxVar.zzi, zzaaxVar2.zzi).zzd(zzaaxVar.zze, zzaaxVar2.zze).zzd(zzaaxVar.zzg, zzaaxVar2.zzg).zza(Integer.valueOf(zzaaxVar.zzl), Integer.valueOf(zzaaxVar2.zzl), zzgyg.zzb().zza());
        boolean z = zzaaxVar.zzt;
        zzgvz zzgvzVarZzd = zzgvzVarZza.zzd(z, zzaaxVar2.zzt);
        boolean z2 = zzaaxVar.zzu;
        zzgvz zzgvzVarZzd2 = zzgvzVarZzd.zzd(z2, zzaaxVar2.zzu);
        if (z && z2) {
            zzgvzVarZzd2 = zzgvzVarZzd2.zzb(zzaaxVar.zzv, zzaaxVar2.zzv);
        }
        return zzgvzVarZzd2.zze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzj(zzaax zzaaxVar, zzaax zzaaxVar2) {
        zzgyg zzgygVarZza = (zzaaxVar.zze && zzaaxVar.zzh) ? zzaay.zzc : zzaay.zzc.zza();
        zzgvz zzgvzVarZzg = zzgvz.zzg();
        boolean z = zzaaxVar.zzf.zzF;
        return zzgvzVarZzg.zza(Integer.valueOf(zzaaxVar.zzk), Integer.valueOf(zzaaxVar2.zzk), zzgygVarZza).zza(Integer.valueOf(zzaaxVar.zzj), Integer.valueOf(zzaaxVar2.zzj), zzgygVarZza).zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaaq
    public final int zza() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzaaq
    public final /* bridge */ /* synthetic */ boolean zzc(zzaaq zzaaqVar) {
        zzaax zzaaxVar = (zzaax) zzaaqVar;
        if (!Objects.equals(this.zzd.zzp, zzaaxVar.zzd.zzp)) {
            return false;
        }
        boolean z = this.zzf.zzN;
        return this.zzt == zzaaxVar.zzt && this.zzu == zzaaxVar.zzu;
    }
}
