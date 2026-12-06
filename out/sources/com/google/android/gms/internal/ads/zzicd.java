package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzicd implements Closeable {
    private final Reader zzb;
    private long zzi;
    private int zzj;
    private int[] zzk;
    private String[] zzm;
    private int[] zzn;
    private zzibl zzc = zzibl.LEGACY_STRICT;
    private final char[] zzd = new char[1024];
    private int zze = 0;
    private int zzf = 0;
    private int zzg = 0;
    private int zzh = 0;
    int zza = 0;
    private int zzl = 1;

    static {
        zzibn.zza = new zzicc();
    }

    public zzicd(Reader reader) {
        int[] iArr = new int[32];
        this.zzk = iArr;
        iArr[0] = 6;
        this.zzm = new String[32];
        this.zzn = new int[32];
        this.zzb = (Reader) Objects.requireNonNull(reader, "in == null");
    }

    private final boolean zzn(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        zzt();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x013c, code lost:
    
        r3 = r1 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x013e, code lost:
    
        if (r0 != null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0140, code lost:
    
        r0 = new java.lang.StringBuilder(java.lang.Math.max(r3 + r3, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x014c, code lost:
    
        r0.append(r4, r2, r3);
        r11.zze = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00ed, code lost:
    
        throw zzv("Malformed Unicode escape \\u".concat(new java.lang.String(r4, r11.zze, 4)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String zzo(char c) throws IOException {
        int i;
        StringBuilder sb = null;
        loop0: do {
            int i2 = this.zze;
            int i3 = this.zzf;
            int i4 = i2;
            while (true) {
                char[] cArr = this.zzd;
                if (i2 >= i3) {
                    break;
                }
                int i5 = i2 + 1;
                char c2 = cArr[i2];
                zzibl zziblVar = this.zzc;
                zzibl zziblVar2 = zzibl.STRICT;
                if (zziblVar == zziblVar2 && c2 < ' ') {
                    throw zzv("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                }
                if (c2 == c) {
                    int i6 = (i5 - i4) - 1;
                    this.zze = i5;
                    if (sb == null) {
                        return new String(cArr, i4, i6);
                    }
                    sb.append(cArr, i4, i6);
                    return sb.toString();
                }
                char c3 = '\n';
                if (c2 == '\\') {
                    int i7 = i5 - i4;
                    int i8 = i7 - 1;
                    this.zze = i5;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i7 + i7, 16));
                    }
                    sb.append(cArr, i4, i8);
                    if (this.zze == this.zzf && !zzr(1)) {
                        throw zzv("Unterminated escape sequence");
                    }
                    int i9 = this.zze;
                    int i10 = i9 + 1;
                    this.zze = i10;
                    char c4 = cArr[i9];
                    if (c4 != '\n') {
                        if (c4 == '\"') {
                            c3 = c4;
                            sb.append(c3);
                            i4 = this.zze;
                            i3 = this.zzf;
                            i2 = i4;
                        } else {
                            if (c4 != '\'') {
                                if (c4 != '/' && c4 != '\\') {
                                    if (c4 == 'b') {
                                        c3 = '\b';
                                    } else if (c4 == 'f') {
                                        c3 = '\f';
                                    } else if (c4 != 'n') {
                                        if (c4 == 'r') {
                                            c3 = '\r';
                                        } else if (c4 == 't') {
                                            c3 = '\t';
                                        } else {
                                            if (c4 != 'u') {
                                                throw zzv("Invalid escape sequence");
                                            }
                                            if (i9 + 5 > this.zzf && !zzr(4)) {
                                                throw zzv("Unterminated escape sequence");
                                            }
                                            int i11 = this.zze;
                                            int i12 = i11 + 4;
                                            int i13 = 0;
                                            while (i11 < i12) {
                                                int i14 = i13 << 4;
                                                char c5 = cArr[i11];
                                                if (c5 >= '0' && c5 <= '9') {
                                                    i = c5 - '0';
                                                } else if (c5 >= 'a' && c5 <= 'f') {
                                                    i = c5 - 'W';
                                                } else {
                                                    if (c5 < 'A' || c5 > 'F') {
                                                        break loop0;
                                                    }
                                                    i = c5 - '7';
                                                }
                                                i13 = i14 + i;
                                                i11++;
                                            }
                                            this.zze += 4;
                                            c3 = (char) i13;
                                        }
                                    }
                                }
                                sb.append(c3);
                                i4 = this.zze;
                                i3 = this.zzf;
                                i2 = i4;
                            }
                            c3 = c4;
                            sb.append(c3);
                            i4 = this.zze;
                            i3 = this.zzf;
                            i2 = i4;
                        }
                    } else {
                        if (this.zzc == zziblVar2) {
                            throw zzv("Cannot escape a newline character in strict mode");
                        }
                        this.zzg++;
                        this.zzh = i10;
                    }
                    if (this.zzc == zziblVar2) {
                        throw zzv("Invalid escaped character \"'\" in strict mode");
                    }
                    c3 = c4;
                    sb.append(c3);
                    i4 = this.zze;
                    i3 = this.zzf;
                    i2 = i4;
                } else {
                    if (c2 == '\n') {
                        this.zzg++;
                        this.zzh = i5;
                    }
                    i2 = i5;
                }
            }
        } while (zzr(1));
        throw zzv("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        zzt();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String zzp() throws IOException {
        String string;
        int i = 0;
        StringBuilder sb = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.zze + i2;
                if (i3 < this.zzf) {
                    char c = this.zzd[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.zzd, this.zze, i2);
                    this.zze += i2;
                } else if (zzr(i2 + 1)) {
                }
            }
            i = i2;
            if (sb != null) {
                string = new String(this.zzd, this.zze, i);
            } else {
                sb.append(this.zzd, this.zze, i);
                string = sb.toString();
            }
            this.zze += i;
            return string;
        } while (zzr(1));
        if (sb != null) {
        }
        this.zze += i;
        return string;
    }

    private final void zzq(int i) throws zzicg {
        int i2 = this.zzl;
        if (i2 - 1 >= 1280) {
            String strZzl = zzl();
            StringBuilder sb = new StringBuilder(strZzl.length() + 26);
            sb.append("Nesting limit 1280 reached");
            sb.append(strZzl);
            throw new zzicg(sb.toString());
        }
        int[] iArr = this.zzk;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.zzk = Arrays.copyOf(iArr, i3);
            this.zzn = Arrays.copyOf(this.zzn, i3);
            this.zzm = (String[]) Arrays.copyOf(this.zzm, i3);
        }
        int[] iArr2 = this.zzk;
        int i4 = this.zzl;
        this.zzl = i4 + 1;
        iArr2[i4] = i;
    }

    private final boolean zzr(int i) throws IOException {
        int i2;
        int i3 = this.zzh;
        int i4 = this.zze;
        this.zzh = i3 - i4;
        char[] cArr = this.zzd;
        int i5 = this.zzf;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.zzf = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.zzf = 0;
        }
        this.zze = 0;
        do {
            Reader reader = this.zzb;
            int i7 = this.zzf;
            int i8 = reader.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.zzf + i8;
            this.zzf = i2;
            if (this.zzg == 0 && this.zzh == 0 && i2 > 0 && cArr[0] == 65279) {
                this.zze++;
                this.zzh = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private final int zzs(boolean z) throws IOException {
        int i;
        int i2 = this.zze;
        int i3 = this.zzf;
        while (true) {
            if (i2 == i3) {
                this.zze = i2;
                if (!zzr(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(zzl()));
                    }
                    return -1;
                }
                i2 = this.zze;
                i3 = this.zzf;
            }
            char[] cArr = this.zzd;
            int i4 = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i4;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.zze = i4;
                    if (i4 == i3) {
                        this.zze = i2;
                        boolean zZzr = zzr(2);
                        this.zze++;
                        if (!zZzr) {
                            return 47;
                        }
                    }
                    zzt();
                    int i5 = this.zze;
                    char c2 = cArr[i5];
                    if (c2 == '*') {
                        this.zze = i5 + 1;
                        while (true) {
                            if (this.zze + 2 > this.zzf && !zzr(2)) {
                                throw zzv("Unterminated comment");
                            }
                            int i6 = this.zze;
                            if (cArr[i6] != '\n') {
                                while (i < 2) {
                                    i = cArr[this.zze + i] == "*/".charAt(i) ? i + 1 : 0;
                                }
                                i2 = this.zze + 2;
                                i3 = this.zzf;
                                break;
                            }
                            this.zzg++;
                            this.zzh = i6 + 1;
                            this.zze++;
                        }
                    } else {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.zze = i5 + 1;
                        zzu();
                        i2 = this.zze;
                        i3 = this.zzf;
                    }
                } else {
                    if (c != '#') {
                        this.zze = i4;
                        return c;
                    }
                    this.zze = i4;
                    zzt();
                    zzu();
                    i2 = this.zze;
                    i3 = this.zzf;
                }
            }
            i2 = i4;
        }
    }

    private final void zzt() throws zzicg {
        if (this.zzc != zzibl.LENIENT) {
            throw zzv("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private final void zzu() throws IOException {
        char c;
        do {
            if (this.zze >= this.zzf && !zzr(1)) {
                return;
            }
            char[] cArr = this.zzd;
            int i = this.zze;
            int i2 = i + 1;
            this.zze = i2;
            c = cArr[i];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i2;
                return;
            }
        } while (c != '\r');
    }

    private final zzicg zzv(String str) throws zzicg {
        String strZzl = zzl();
        StringBuilder sb = new StringBuilder(str.length() + strZzl.length() + 79);
        sb.append(str);
        sb.append(strZzl);
        sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
        throw new zzicg(sb.toString());
    }

    private final IllegalStateException zzw(String str) throws IOException {
        int iZzm = zzm();
        String strZza = zzice.zza(zzm());
        String strZzl = zzl();
        int length = str.length() + 18 + strZza.length() + strZzl.length();
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iZzm == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb = new StringBuilder(length + 5 + strConcat.length());
        sb.append("Expected ");
        sb.append(str);
        sb.append(" but was ");
        sb.append(strZza);
        sb.append(strZzl);
        sb.append("\nSee ");
        sb.append(strConcat);
        return new IllegalStateException(sb.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza = 0;
        this.zzk[0] = 8;
        this.zzl = 1;
        this.zzb.close();
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        String strZzl = zzl();
        String.valueOf(simpleName);
        return String.valueOf(simpleName).concat(strZzl);
    }

    public final void zza(zzibl zziblVar) {
        Objects.requireNonNull(zziblVar);
        this.zzc = zziblVar;
    }

    public final void zzb() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 3) {
            throw zzw("BEGIN_ARRAY");
        }
        zzq(1);
        this.zzn[this.zzl - 1] = 0;
        this.zza = 0;
    }

    public final void zzc() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 4) {
            throw zzw("END_ARRAY");
        }
        int i = this.zzl;
        this.zzl = i - 1;
        int[] iArr = this.zzn;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.zza = 0;
    }

    public final void zzd() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 1) {
            throw zzw("BEGIN_OBJECT");
        }
        zzq(3);
        this.zza = 0;
    }

    public final void zze() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 2) {
            throw zzw("END_OBJECT");
        }
        int i = this.zzl;
        int i2 = i - 1;
        this.zzl = i2;
        this.zzm[i2] = null;
        int[] iArr = this.zzn;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.zza = 0;
    }

    public final boolean zzf() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        return (iZzg == 2 || iZzg == 4 || iZzg == 17) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x019f, code lost:
    
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0224, code lost:
    
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x022a, code lost:
    
        if (zzn(r1) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0242, code lost:
    
        if (r3 == 0) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0296 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzg() throws IOException {
        int i;
        int i2;
        int iZzs;
        int iZzs2;
        int i3;
        int iZzs3;
        int i4;
        String str;
        String str2;
        int i5;
        char c;
        char c2;
        long j;
        char[] cArr;
        int i6;
        int i7;
        int i8;
        int[] iArr = this.zzk;
        int i9 = this.zzl - 1;
        int i10 = iArr[i9];
        int i11 = 3;
        int i12 = 1;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    i = 2;
                    i2 = 4;
                } else if (i10 == 5) {
                    i2 = 4;
                    i = 2;
                } else if (i10 == 4) {
                    iArr[i9] = 5;
                    int iZzs4 = zzs(true);
                    if (iZzs4 != 58) {
                        if (iZzs4 != 61) {
                            throw zzv("Expected ':'");
                        }
                        zzt();
                        if (this.zze < this.zzf || zzr(1)) {
                            char[] cArr2 = this.zzd;
                            int i13 = this.zze;
                            if (cArr2[i13] == '>') {
                                this.zze = i13 + 1;
                            }
                        }
                    }
                } else if (i10 == 6) {
                    if (this.zzc == zzibl.LENIENT) {
                        zzs(true);
                        int i14 = this.zze;
                        this.zze = i14 - 1;
                        if (i14 + 4 <= this.zzf || zzr(5)) {
                            int i15 = this.zze;
                            char[] cArr3 = this.zzd;
                            if (cArr3[i15] == ')' && cArr3[i15 + 1] == ']' && cArr3[i15 + 2] == '}' && cArr3[i15 + 3] == '\'' && cArr3[i15 + 4] == '\n') {
                                this.zze = i15 + 5;
                            }
                        }
                    }
                    this.zzk[this.zzl - 1] = 7;
                } else if (i10 == 7) {
                    i3 = 0;
                    if (zzs(false) == -1) {
                        i11 = 17;
                        this.zza = i11;
                        return i11;
                    }
                    zzt();
                    this.zze--;
                } else {
                    i3 = 0;
                    if (i10 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iArr[i9] = i2;
                if (i10 != 5 || (iZzs2 = zzs(true)) == 44) {
                    iZzs = zzs(true);
                    if (iZzs != 34) {
                        i11 = 13;
                    } else {
                        if (iZzs == 39) {
                            zzt();
                            this.zza = 12;
                            return 12;
                        }
                        if (iZzs != 125) {
                            zzt();
                            this.zze--;
                            if (!zzn((char) iZzs)) {
                                throw zzv("Expected name");
                            }
                            i11 = 14;
                        } else {
                            if (i10 == 5) {
                                throw zzv("Expected name");
                            }
                            i11 = i;
                        }
                    }
                } else if (iZzs2 != 59) {
                    if (iZzs2 != 125) {
                        throw zzv("Unterminated object");
                    }
                    i11 = i;
                } else {
                    zzt();
                    iZzs = zzs(true);
                    if (iZzs != 34) {
                    }
                }
                this.zza = i11;
                return i11;
            }
            int iZzs5 = zzs(true);
            if (iZzs5 != 44) {
                if (iZzs5 != 59) {
                    if (iZzs5 != 93) {
                        throw zzv("Unterminated array");
                    }
                    i11 = 4;
                    this.zza = i11;
                    return i11;
                }
                zzt();
            }
            iZzs3 = zzs(true);
            if (iZzs3 == 34) {
                if (iZzs3 == 39) {
                    zzt();
                    this.zza = 8;
                    return 8;
                }
                if (iZzs3 == 44 || iZzs3 == 59) {
                    i4 = 1;
                } else if (iZzs3 != 91) {
                    if (iZzs3 == 93) {
                        i4 = 1;
                        if (i10 == 1) {
                            i11 = 4;
                        }
                    } else if (iZzs3 != 123) {
                        int i16 = this.zze - 1;
                        this.zze = i16;
                        char[] cArr4 = this.zzd;
                        char c3 = cArr4[i16];
                        if (c3 == 't' || c3 == 'T') {
                            str = "TRUE";
                            str2 = "true";
                            i5 = 5;
                        } else if (c3 == 'f' || c3 == 'F') {
                            str = "FALSE";
                            str2 = "false";
                            i5 = 6;
                        } else {
                            if (c3 == 'n' || c3 == 'N') {
                                str = "NULL";
                                str2 = "null";
                                i5 = 7;
                            }
                            i5 = i3;
                            if (i5 == 0) {
                                return i5;
                            }
                            int i17 = this.zze;
                            int i18 = this.zzf;
                            int i19 = i3;
                            int i20 = i19;
                            int i21 = i20;
                            boolean z = true;
                            long j2 = 0;
                            while (true) {
                                if (i17 + i19 == i18) {
                                    if (i19 == 1024) {
                                        break;
                                    }
                                    if (!zzr(i19 + 1)) {
                                        cArr = cArr4;
                                        j = 0;
                                        break;
                                    }
                                    int i22 = this.zze;
                                    i18 = this.zzf;
                                    i17 = i22;
                                    c2 = cArr4[i17 + i19];
                                    j = 0;
                                    if (c2 != '+') {
                                    }
                                } else {
                                    c2 = cArr4[i17 + i19];
                                    j = 0;
                                    if (c2 != '+') {
                                        cArr = cArr4;
                                        i6 = 6;
                                        if (i20 != 5) {
                                            break;
                                        }
                                        i20 = i6;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else if (c2 == 'E' || c2 == 'e') {
                                        cArr = cArr4;
                                        if (i20 != 2 && i20 != 4) {
                                            break;
                                        }
                                        i20 = 5;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else if (c2 == '-') {
                                        cArr = cArr4;
                                        i6 = 6;
                                        if (i20 == 0) {
                                            i20 = 1;
                                            i21 = 1;
                                            i19++;
                                            cArr4 = cArr;
                                            i12 = 1;
                                        } else {
                                            if (i20 != 5) {
                                                break;
                                            }
                                            i20 = i6;
                                            i19++;
                                            cArr4 = cArr;
                                            i12 = 1;
                                        }
                                    } else if (c2 == '.') {
                                        cArr = cArr4;
                                        if (i20 != 2) {
                                            break;
                                        }
                                        i20 = 3;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else {
                                        if (c2 < '0' || c2 > '9') {
                                            break;
                                        }
                                        if (i20 == i12 || i20 == 0) {
                                            cArr = cArr4;
                                            j2 = -(c2 - '0');
                                            i20 = 2;
                                        } else if (i20 != 2) {
                                            cArr = cArr4;
                                            if (i20 == 3) {
                                                i20 = 4;
                                            } else if (i20 == 5 || i20 == 6) {
                                                i20 = 7;
                                            }
                                        } else {
                                            if (j2 == 0) {
                                                break;
                                            }
                                            cArr = cArr4;
                                            long j3 = (10 * j2) - ((long) (c2 - '0'));
                                            z &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                                            j2 = j3;
                                        }
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    }
                                }
                                if (i7 == 0) {
                                    return i7;
                                }
                                if (!zzn(cArr[this.zze])) {
                                    throw zzv("Expected value");
                                }
                                zzt();
                                this.zza = 10;
                                return 10;
                            }
                            int i23 = 2;
                            if (i20 == 2) {
                                if (z) {
                                    if (j2 != Long.MIN_VALUE) {
                                        i8 = i21;
                                    } else if (i21 != 0) {
                                        i8 = 1;
                                    }
                                    if (j2 != j) {
                                        if (i8 == 0) {
                                        }
                                        this.zzi = j2;
                                        this.zze += i19;
                                        this.zza = 15;
                                        i7 = 15;
                                    }
                                    j2 = -j2;
                                    this.zzi = j2;
                                    this.zze += i19;
                                    this.zza = 15;
                                    i7 = 15;
                                }
                                i23 = 2;
                                i20 = 2;
                                if (i20 != i23) {
                                }
                                this.zzj = i19;
                                i7 = 16;
                                this.zza = 16;
                            } else if (i20 != i23 || i20 == 4 || i20 == 7) {
                                this.zzj = i19;
                                i7 = 16;
                                this.zza = 16;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                            }
                        }
                        zzibl zziblVar = this.zzc;
                        zzibl zziblVar2 = zzibl.STRICT;
                        int i24 = i3;
                        while (true) {
                            int length = str2.length();
                            if (i24 < length) {
                                if ((this.zze + i24 >= this.zzf && !zzr(i24 + 1)) || ((c = cArr4[this.zze + i24]) != str2.charAt(i24) && (zziblVar == zziblVar2 || c != str.charAt(i24)))) {
                                    break;
                                }
                                i24++;
                            } else {
                                if ((this.zze + length < this.zzf || zzr(length + 1)) && zzn(cArr4[this.zze + length])) {
                                    break;
                                }
                                this.zze += length;
                                this.zza = i5;
                            }
                        }
                        i5 = i3;
                        if (i5 == 0) {
                        }
                    } else {
                        i11 = 1;
                    }
                }
                if (i10 != i4 && i10 != 2) {
                    throw zzv("Unexpected value");
                }
                zzt();
                this.zze--;
                this.zza = 7;
                return 7;
            }
            i11 = 9;
            this.zza = i11;
            return i11;
        }
        iArr[i9] = 2;
        i3 = 0;
        iZzs3 = zzs(true);
        if (iZzs3 == 34) {
        }
        this.zza = i11;
        return i11;
    }

    public final String zzh() throws IOException {
        String strZzo;
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg == 14) {
            strZzo = zzp();
        } else if (iZzg == 12) {
            strZzo = zzo('\'');
        } else {
            if (iZzg != 13) {
                throw zzw("a name");
            }
            strZzo = zzo('\"');
        }
        this.zza = 0;
        this.zzm[this.zzl - 1] = strZzo;
        return strZzo;
    }

    public final String zzi() throws IOException {
        String string;
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg == 10) {
            string = zzp();
        } else if (iZzg == 8) {
            string = zzo('\'');
        } else if (iZzg == 9) {
            string = zzo('\"');
        } else if (iZzg == 11) {
            string = null;
        } else if (iZzg == 15) {
            string = Long.toString(this.zzi);
        } else {
            if (iZzg != 16) {
                throw zzw("a string");
            }
            String str = new String(this.zzd, this.zze, this.zzj);
            this.zze += this.zzj;
            string = str;
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i = this.zzl - 1;
        iArr[i] = iArr[i] + 1;
        return string;
    }

    public final boolean zzj() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg == 5) {
            this.zza = 0;
            int[] iArr = this.zzn;
            int i = this.zzl - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZzg != 6) {
            throw zzw("a boolean");
        }
        this.zza = 0;
        int[] iArr2 = this.zzn;
        int i2 = this.zzl - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public final void zzk() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 7) {
            throw zzw("null");
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i = this.zzl - 1;
        iArr[i] = iArr[i] + 1;
    }

    final String zzl() {
        int i = this.zzg + 1;
        int i2 = this.zze - this.zzh;
        StringBuilder sb = new StringBuilder("$");
        for (int i3 = 0; i3 < this.zzl; i3++) {
            int i4 = this.zzk[i3];
            switch (i4) {
                case 1:
                case 2:
                    int i5 = this.zzn[i3];
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(i5);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.zzm[i3];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 21);
                    sb2.append("Unknown scope value: ");
                    sb2.append(i4);
                    throw new AssertionError(sb2.toString());
            }
        }
        int i6 = i2 + 1;
        String string = sb.toString();
        StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i6).length() + 6 + string.length());
        sb3.append(" at line ");
        sb3.append(i);
        sb3.append(" column ");
        sb3.append(i6);
        sb3.append(" path ");
        sb3.append(string);
        return sb3.toString();
    }

    public final int zzm() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        switch (iZzg) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }
}
