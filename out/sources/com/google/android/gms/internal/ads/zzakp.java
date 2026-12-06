package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzakp implements zzafy {
    public static final /* synthetic */ int zza = 0;
    private final zzet zzb;
    private final zzagv zzc;
    private final zzagr zzd;
    private final zzagt zze;
    private final zzahk zzf;
    private zzagb zzg;
    private zzahk zzh;
    private zzahk zzi;
    private int zzj;
    private zzap zzk;
    private zzap zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private int zzq;
    private zzakt zzr;
    private boolean zzs;

    static {
        int i = zzakn.zza;
    }

    public zzakp() {
        throw null;
    }

    public zzakp(int i) {
        this.zzb = new zzet(10);
        this.zzc = new zzagv();
        this.zzd = new zzagr();
        this.zzm = -9223372036854775807L;
        this.zze = new zzagt();
        zzafv zzafvVar = new zzafv();
        this.zzf = zzafvVar;
        this.zzi = zzafvVar;
        this.zzp = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0253  */
    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzi(zzafz zzafzVar) throws Throwable {
        long j;
        Throwable th;
        int i;
        zzakt zzakkVar;
        int i2;
        int i3;
        zzap zzapVar;
        long jZzn;
        zzajr zzajrVar;
        zzakm zzakmVarZze;
        zzap zzapVarZzf;
        if (this.zzj == 0) {
            try {
                zzk(zzafzVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzr == null) {
            zzagv zzagvVar = this.zzc;
            zzet zzetVar = new zzet(zzagvVar.zzc);
            zzafzVar.zzi(zzetVar.zzi(), 0, zzagvVar.zzc);
            int i4 = 21;
            if ((zzagvVar.zza & 1) != 0) {
                if (zzagvVar.zze != 1) {
                    i4 = 36;
                }
            } else if (zzagvVar.zze == 1) {
                i4 = 13;
            }
            th = null;
            if (zzetVar.zze() >= i4 + 4) {
                zzetVar.zzh(i4);
                int iZzB = zzetVar.zzB();
                if (iZzB != 1483304551) {
                    if (iZzB == 1231971951) {
                        iZzB = 1231971951;
                    } else if (zzetVar.zze() >= 40) {
                        zzetVar.zzh(36);
                        iZzB = zzetVar.zzB() == 1447187017 ? 1447187017 : 0;
                    }
                }
                if (iZzB == 1231971951) {
                    zzakv zzakvVarZza = zzakv.zza(zzagvVar, zzetVar);
                    zzagr zzagrVar = this.zzd;
                    if (!zzagrVar.zzb() && (i2 = zzakvVarZza.zze) != -1 && (i3 = zzakvVarZza.zzf) != -1) {
                        zzagrVar.zza = i2;
                        zzagrVar.zzb = i3;
                    }
                    zzakr zzakrVar = zzakvVarZza.zzd;
                    this.zzl = zzakrVar != null ? new zzap(-9223372036854775807L, zzakrVar) : null;
                    long jZzn2 = zzafzVar.zzn();
                    if (zzafzVar.zzo() != -1) {
                        long j2 = zzakvVarZza.zzc;
                        if (j2 != -1) {
                            long j3 = j2 + jZzn2;
                            if (zzafzVar.zzo() != j3) {
                                j = -9223372036854775807L;
                                long jZzo = zzafzVar.zzo();
                                StringBuilder sb = new StringBuilder(String.valueOf(jZzo).length() + 53 + String.valueOf(j3).length() + 20);
                                sb.append("Data size mismatch between stream (");
                                sb.append(jZzo);
                                sb.append(") and Xing frame (");
                                sb.append(j3);
                                sb.append("), using Xing value.");
                                zzeg.zzb("Mp3Extractor", sb.toString());
                            } else {
                                j = -9223372036854775807L;
                            }
                            zzafzVar.zzf(zzagvVar.zzc);
                            if (iZzB == 1483304551) {
                                zzakkVar = zzakw.zze(zzakvVarZza, jZzn2);
                            } else {
                                long jZzo2 = zzafzVar.zzo();
                                long jZzb = zzakvVarZza.zzb();
                                if (jZzb == j) {
                                    zzakkVar = null;
                                } else {
                                    long j4 = zzakvVarZza.zzc;
                                    if (j4 != -1) {
                                        jZzo2 = jZzn2 + j4;
                                        i = zzakvVarZza.zza.zzc;
                                    } else {
                                        if (jZzo2 != -1) {
                                            j4 = jZzo2 - jZzn2;
                                            i = zzakvVarZza.zza.zzc;
                                        }
                                        zzakkVar = null;
                                    }
                                    long j5 = j4 - ((long) i);
                                    zzakkVar = new zzakk(jZzo2, jZzn2 + ((long) zzakvVarZza.zza.zzc), zzhah.zza(zzfl.zzv(j5, 8000000L, jZzb, RoundingMode.HALF_UP)), zzhah.zza(zzhab.zza(j5, zzakvVarZza.zzb, RoundingMode.HALF_UP)), false);
                                }
                            }
                            zzapVar = this.zzk;
                            jZzn = zzafzVar.zzn();
                            if (zzapVar != null || (zzajrVar = (zzajr) zzapVar.zzc(zzajr.class, zzgtn.zza())) == null) {
                                zzakmVarZze = null;
                            } else {
                                zzajt zzajtVar = (zzajt) zzapVar.zzc(zzajt.class, zzako.zza);
                                zzakmVarZze = zzakm.zze(jZzn, zzajrVar, zzajtVar != null ? j : zzfl.zzs(Long.parseLong((String) zzajtVar.zzb.get(0))));
                            }
                            if (this.zzs) {
                                if (zzakmVarZze != null) {
                                    zzakkVar = zzakmVarZze;
                                } else if (zzakkVar == null) {
                                    zzakkVar = null;
                                }
                                if (zzakkVar == null) {
                                    zzet zzetVar2 = this.zzb;
                                    zzafzVar.zzi(zzetVar2.zzi(), 0, 4);
                                    zzetVar2.zzh(0);
                                    zzagvVar.zza(zzetVar2.zzB());
                                    zzakkVar = new zzakk(zzafzVar.zzo(), zzafzVar.zzn(), zzagvVar, false);
                                }
                                this.zzh.zzO(zzakkVar.zza());
                            } else {
                                zzakkVar = new zzaks();
                            }
                            this.zzr = zzakkVar;
                            this.zzg.zzw(zzakkVar);
                            zzapVarZzf = this.zzk;
                            if (zzapVarZzf == null) {
                                zzap zzapVar2 = this.zzl;
                                if (zzapVar2 != null) {
                                    zzapVarZzf = zzapVarZzf.zzf(zzapVar2);
                                }
                            } else {
                                zzapVarZzf = this.zzl;
                            }
                            zzt zztVar = new zzt();
                            zztVar.zzn("audio/mpeg");
                            zztVar.zzo(zzagvVar.zzb);
                            zztVar.zzp(4096);
                            zztVar.zzG(zzagvVar.zze);
                            zztVar.zzH(zzagvVar.zzd);
                            zzagr zzagrVar2 = this.zzd;
                            zztVar.zzJ(zzagrVar2.zza);
                            zztVar.zzK(zzagrVar2.zzb);
                            zztVar.zzl(zzapVarZzf);
                            if (this.zzr.zzh() != -2147483647) {
                                zztVar.zzi(this.zzr.zzh());
                            }
                            this.zzi.zzA(zztVar.zzO());
                            this.zzo = zzafzVar.zzn();
                        }
                    }
                } else if (iZzB != 1447187017) {
                    if (iZzB != 1483304551) {
                        zzafzVar.zzl();
                        j = -9223372036854775807L;
                    }
                    zzakkVar = null;
                    zzapVar = this.zzk;
                    jZzn = zzafzVar.zzn();
                    if (zzapVar != null) {
                        zzajt zzajtVar2 = (zzajt) zzapVar.zzc(zzajt.class, zzako.zza);
                        zzakmVarZze = zzakm.zze(jZzn, zzajrVar, zzajtVar2 != null ? j : zzfl.zzs(Long.parseLong((String) zzajtVar2.zzb.get(0))));
                        if (this.zzs) {
                        }
                        this.zzr = zzakkVar;
                        this.zzg.zzw(zzakkVar);
                        zzapVarZzf = this.zzk;
                        if (zzapVarZzf == null) {
                        }
                        zzt zztVar2 = new zzt();
                        zztVar2.zzn("audio/mpeg");
                        zztVar2.zzo(zzagvVar.zzb);
                        zztVar2.zzp(4096);
                        zztVar2.zzG(zzagvVar.zze);
                        zztVar2.zzH(zzagvVar.zzd);
                        zzagr zzagrVar22 = this.zzd;
                        zztVar2.zzJ(zzagrVar22.zza);
                        zztVar2.zzK(zzagrVar22.zzb);
                        zztVar2.zzl(zzapVarZzf);
                        if (this.zzr.zzh() != -2147483647) {
                        }
                        this.zzi.zzA(zztVar2.zzO());
                        this.zzo = zzafzVar.zzn();
                    }
                } else {
                    zzakkVar = zzaku.zze(zzafzVar.zzo(), zzafzVar.zzn(), zzagvVar, zzetVar);
                    zzagvVar = zzagvVar;
                    zzafzVar.zzf(zzagvVar.zzc);
                    j = -9223372036854775807L;
                    zzapVar = this.zzk;
                    jZzn = zzafzVar.zzn();
                    if (zzapVar != null) {
                    }
                }
            }
        } else {
            j = -9223372036854775807L;
            th = null;
            long j6 = this.zzo;
            if (j6 != 0) {
                long jZzn3 = zzafzVar.zzn();
                if (jZzn3 < j6) {
                    zzafzVar.zzf((int) (j6 - jZzn3));
                }
            }
        }
        int i5 = this.zzq;
        if (i5 == 0) {
            zzafzVar.zzl();
            if (zzl(zzafzVar)) {
                return -1;
            }
            zzet zzetVar3 = this.zzb;
            zzetVar3.zzh(0);
            int iZzB2 = zzetVar3.zzB();
            if (!zzn(iZzB2, this.zzj) || zzagw.zza(iZzB2) == -1) {
                zzafzVar.zzf(1);
                this.zzj = 0;
                return 0;
            }
            zzagv zzagvVar2 = this.zzc;
            zzagvVar2.zza(iZzB2);
            if (this.zzm == j) {
                this.zzm = this.zzr.zzf(zzafzVar.zzn());
            }
            i5 = zzagvVar2.zzc;
            this.zzq = i5;
            this.zzp = zzafzVar.zzn() + ((long) i5);
            zzakt zzaktVar = this.zzr;
            if (zzaktVar instanceof zzakl) {
                zzj(this.zzn + ((long) zzagvVar2.zzg));
                throw th;
            }
        }
        int iZza = this.zzi.zza(zzafzVar, i5, true);
        if (iZza == -1) {
            return -1;
        }
        int i6 = this.zzq - iZza;
        this.zzq = i6;
        if (i6 > 0) {
            return 0;
        }
        zzahk zzahkVar = this.zzi;
        long jZzj = zzj(this.zzn);
        zzagv zzagvVar3 = this.zzc;
        zzahkVar.zze(jZzj, 1, zzagvVar3.zzc, 0, null);
        this.zzn += (long) zzagvVar3.zzg;
        this.zzq = 0;
        return 0;
    }

    private final long zzj(long j) {
        return this.zzm + ((j * 1000000) / ((long) this.zzc.zzd));
    }

    private final boolean zzk(zzafz zzafzVar, boolean z) throws IOException {
        int iZzm;
        int i;
        int iZza;
        zzafzVar.zzl();
        if (zzafzVar.zzn() == 0) {
            zzap zzapVarZza = this.zze.zza(zzafzVar, null, 131072);
            this.zzk = zzapVarZza;
            if (zzapVarZza != null) {
                this.zzd.zza(zzapVarZza);
            }
            iZzm = (int) zzafzVar.zzm();
            if (!z) {
                zzafzVar.zzf(iZzm);
            }
            i = 0;
        } else {
            iZzm = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (!zzl(zzafzVar)) {
                zzet zzetVar = this.zzb;
                zzetVar.zzh(0);
                int iZzB = zzetVar.zzB();
                if ((i == 0 || zzn(iZzB, i)) && (iZza = zzagw.zza(iZzB)) != -1) {
                    i2++;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            break;
                        }
                    } else {
                        this.zzc.zza(iZzB);
                        i = iZzB;
                    }
                    zzafzVar.zzk(iZza - 4);
                } else {
                    int i4 = i3 + 1;
                    if (i3 == 131072) {
                        if (z) {
                            return false;
                        }
                        zzm();
                        throw new EOFException();
                    }
                    if (z) {
                        zzafzVar.zzl();
                        zzafzVar.zzk(iZzm + i4);
                    } else {
                        zzafzVar.zzf(1);
                    }
                    i2 = 0;
                    i3 = i4;
                    i = 0;
                }
            } else if (i2 <= 0) {
                zzm();
                throw new EOFException();
            }
        }
        if (z) {
            zzafzVar.zzf(iZzm + i3);
        } else {
            zzafzVar.zzl();
        }
        this.zzj = i;
        return true;
    }

    private final boolean zzl(zzafz zzafzVar) throws IOException {
        zzakt zzaktVar = this.zzr;
        if (zzaktVar != null) {
            long jZzg = zzaktVar.zzg();
            if (jZzg != -1 && zzafzVar.zzm() > jZzg - 4) {
                return true;
            }
        }
        try {
            return !zzafzVar.zzh(this.zzb.zzi(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final void zzm() {
        zzakt zzaktVar = this.zzr;
        if ((zzaktVar instanceof zzakk) && zzaktVar.zzb()) {
            long j = this.zzp;
            if (j == -1 || j == this.zzr.zzg()) {
                return;
            }
            this.zzr = ((zzakk) this.zzr).zzi(this.zzp);
            zzagb zzagbVar = this.zzg;
            zzagbVar.getClass();
            zzagbVar.zzw(this.zzr);
            this.zzh.getClass();
            this.zzr.zza();
        }
    }

    private static boolean zzn(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final boolean zza(zzafz zzafzVar) throws IOException {
        return zzk(zzafzVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final void zzc(zzagb zzagbVar) {
        this.zzg = zzagbVar;
        zzahk zzahkVarZzu = zzagbVar.zzu(0, 1);
        this.zzh = zzahkVarZzu;
        this.zzi = zzahkVarZzu;
        this.zzg.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final int zzd(zzafz zzafzVar, zzagy zzagyVar) throws Throwable {
        this.zzh.getClass();
        String str = zzfl.zza;
        int iZzi = zzi(zzafzVar);
        if (iZzi == -1 && (this.zzr instanceof zzakl)) {
            if (this.zzr.zza() != zzj(this.zzn)) {
                throw null;
            }
        }
        return iZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final void zze(long j, long j2) {
        this.zzj = 0;
        this.zzm = -9223372036854775807L;
        this.zzn = 0L;
        this.zzq = 0;
        this.zzp = -1L;
        zzakt zzaktVar = this.zzr;
        if (zzaktVar instanceof zzakl) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final void zzf() {
    }

    public final void zzh() {
        this.zzs = true;
    }
}
