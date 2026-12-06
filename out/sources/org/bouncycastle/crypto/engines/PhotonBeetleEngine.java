package org.bouncycastle.crypto.engines;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.constraints.DefaultServiceProperties;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes6.dex */
public class PhotonBeetleEngine implements AEADCipher {
    private byte[] A;
    private byte[] K;
    private final int LAST_THREE_BITS_OFFSET;
    private byte[] N;
    private final int RATE_INBYTES;
    private final int RATE_INBYTES_HALF;
    private final int STATE_INBYTES;
    private byte[] T;
    private boolean encrypted;
    private boolean forEncryption;
    private boolean initialised;
    private boolean input_empty;
    private byte[] state;
    private byte[][] state_2d;
    private final ByteArrayOutputStream aadData = new ByteArrayOutputStream();
    private final ByteArrayOutputStream message = new ByteArrayOutputStream();
    private final int CRYPTO_KEYBYTES = 16;
    private final int CRYPTO_NPUBBYTES = 16;
    private final int TAG_INBYTES = 16;
    private final int ROUND = 12;
    private final int D = 8;
    private final int Dq = 3;
    private final int Dr = 7;
    private final int DSquare = 64;
    private final int S = 4;
    private final int S_1 = 3;
    private final byte[][] RC = {new byte[]{1, 3, 7, Ascii.SO, Ascii.CR, Ascii.VT, 6, Ascii.FF, 9, 2, 5, 10}, new byte[]{0, 2, 6, Ascii.SI, Ascii.FF, 10, 7, Ascii.CR, 8, 3, 4, Ascii.VT}, new byte[]{2, 0, 4, Ascii.CR, Ascii.SO, 8, 5, Ascii.SI, 10, 1, 6, 9}, new byte[]{6, 4, 0, 9, 10, Ascii.FF, 1, Ascii.VT, Ascii.SO, 5, 2, Ascii.CR}, new byte[]{Ascii.SO, Ascii.FF, 8, 1, 2, 4, 9, 3, 6, Ascii.CR, 10, 5}, new byte[]{Ascii.SI, Ascii.CR, 9, 0, 3, 5, 8, 2, 7, Ascii.FF, Ascii.VT, 4}, new byte[]{Ascii.CR, Ascii.SI, Ascii.VT, 2, 1, 7, 10, 0, 5, Ascii.SO, 9, 6}, new byte[]{9, Ascii.VT, Ascii.SI, 6, 5, 3, Ascii.SO, 4, 1, 10, Ascii.CR, 2}};
    private final byte[][] MixColMatrix = {new byte[]{2, 4, 2, Ascii.VT, 2, 8, 5, 6}, new byte[]{Ascii.FF, 9, 8, Ascii.CR, 7, 7, 5, 2}, new byte[]{4, 4, Ascii.CR, Ascii.CR, 9, 4, Ascii.CR, 9}, new byte[]{1, 6, 5, 1, Ascii.FF, Ascii.CR, Ascii.SI, Ascii.SO}, new byte[]{Ascii.SI, Ascii.FF, 9, Ascii.CR, Ascii.SO, 5, Ascii.SO, Ascii.CR}, new byte[]{9, Ascii.SO, 5, Ascii.SI, 4, Ascii.FF, 9, 6}, new byte[]{Ascii.FF, 2, 2, 10, 3, 1, 1, Ascii.SO}, new byte[]{Ascii.SI, 1, Ascii.CR, 10, 5, 10, 2, 3}};
    private final byte[] sbox = {Ascii.FF, 5, 6, Ascii.VT, 9, 0, 10, Ascii.CR, 3, Ascii.SO, Ascii.SI, 8, 4, 7, 1, 2};

    /* JADX INFO: renamed from: org.bouncycastle.crypto.engines.PhotonBeetleEngine$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$bouncycastle$crypto$engines$PhotonBeetleEngine$PhotonBeetleParameters;

        static {
            int[] iArr = new int[PhotonBeetleParameters.values().length];
            $SwitchMap$org$bouncycastle$crypto$engines$PhotonBeetleEngine$PhotonBeetleParameters = iArr;
            try {
                iArr[PhotonBeetleParameters.pb32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$bouncycastle$crypto$engines$PhotonBeetleEngine$PhotonBeetleParameters[PhotonBeetleParameters.pb128.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum PhotonBeetleParameters {
        pb32,
        pb128
    }

    public PhotonBeetleEngine(PhotonBeetleParameters photonBeetleParameters) {
        int i;
        int i2;
        int i3 = AnonymousClass1.$SwitchMap$org$bouncycastle$crypto$engines$PhotonBeetleEngine$PhotonBeetleParameters[photonBeetleParameters.ordinal()];
        if (i3 != 1) {
            i = i3 != 2 ? 0 : 128;
            i2 = i;
        } else {
            i = 32;
            i2 = 224;
        }
        int i4 = i + 7;
        this.RATE_INBYTES = i4 >>> 3;
        this.RATE_INBYTES_HALF = i4 >>> 4;
        int i5 = i + i2;
        int i6 = (i5 + 7) >>> 3;
        this.STATE_INBYTES = i6;
        this.LAST_THREE_BITS_OFFSET = (i5 - ((i6 - 1) << 3)) - 3;
        this.initialised = false;
    }

    private void PHOTON_Permutation() {
        for (int i = 0; i < 64; i++) {
            this.state_2d[i >>> 3][i & 7] = (byte) (((this.state[i >> 1] & 255) >>> ((i & 1) * 4)) & 15);
        }
        for (int i2 = 0; i2 < 12; i2++) {
            for (int i3 = 0; i3 < 8; i3++) {
                byte[] bArr = this.state_2d[i3];
                bArr[0] = (byte) (bArr[0] ^ this.RC[i3][i2]);
            }
            for (int i4 = 0; i4 < 8; i4++) {
                for (int i5 = 0; i5 < 8; i5++) {
                    byte[] bArr2 = this.state_2d[i4];
                    bArr2[i5] = this.sbox[bArr2[i5]];
                }
            }
            for (int i6 = 1; i6 < 8; i6++) {
                System.arraycopy(this.state_2d[i6], 0, this.state, 0, 8);
                int i7 = 8 - i6;
                System.arraycopy(this.state, i6, this.state_2d[i6], 0, i7);
                System.arraycopy(this.state, 0, this.state_2d[i6], i7, i6);
            }
            for (int i8 = 0; i8 < 8; i8++) {
                for (int i9 = 0; i9 < 8; i9++) {
                    byte b = 0;
                    for (int i10 = 0; i10 < 8; i10++) {
                        int i11 = this.MixColMatrix[i9][i10];
                        byte b2 = this.state_2d[i10][i8];
                        int i12 = 0;
                        for (int i13 = 0; i13 < 4; i13++) {
                            if (((b2 >>> i13) & 1) != 0) {
                                i12 ^= i11;
                            }
                            int i14 = (i11 >>> 3) & 1;
                            i11 <<= 1;
                            if (i14 != 0) {
                                i11 ^= 3;
                            }
                        }
                        b = (byte) (b ^ (i12 & 15));
                    }
                    this.state[i9] = b;
                }
                for (int i15 = 0; i15 < 8; i15++) {
                    this.state_2d[i15][i8] = this.state[i15];
                }
            }
        }
        for (int i16 = 0; i16 < 64; i16 += 2) {
            byte[] bArr3 = this.state_2d[i16 >>> 3];
            this.state[i16 >>> 1] = (byte) (((bArr3[(i16 + 1) & 7] & Ascii.SI) << 4) | (bArr3[i16 & 7] & Ascii.SI));
        }
    }

    private void XOR(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            byte[] bArr2 = this.state;
            bArr2[i3] = (byte) (bArr[i] ^ bArr2[i3]);
            i3++;
            i++;
        }
    }

    private void reset(boolean z) {
        if (z) {
            this.T = null;
        }
        this.input_empty = true;
        this.aadData.reset();
        this.message.reset();
        byte[] bArr = this.K;
        System.arraycopy(bArr, 0, this.state, 0, bArr.length);
        byte[] bArr2 = this.N;
        System.arraycopy(bArr2, 0, this.state, this.K.length, bArr2.length);
        this.encrypted = false;
    }

    private void rhoohr(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4;
        int i5 = 0;
        byte[] bArr3 = this.state_2d[0];
        int iMin = Math.min(i3, this.RATE_INBYTES_HALF);
        int i6 = 0;
        while (true) {
            i4 = this.RATE_INBYTES_HALF;
            if (i6 >= i4 - 1) {
                break;
            }
            byte[] bArr4 = this.state;
            int i7 = i6 + 1;
            bArr3[i6] = (byte) (((bArr4[i7] & 1) << 7) | ((bArr4[i6] & 255) >>> 1));
            i6 = i7;
        }
        byte[] bArr5 = this.state;
        bArr3[i4 - 1] = (byte) (((bArr5[i6] & 255) >>> 1) | ((bArr5[0] & 1) << 7));
        while (i5 < iMin) {
            bArr[i5 + i] = (byte) (bArr2[i5 + i2] ^ this.state[this.RATE_INBYTES_HALF + i5]);
            i5++;
        }
        while (i5 < i3) {
            bArr[i5 + i] = (byte) (bArr2[i5 + i2] ^ bArr3[i5 - this.RATE_INBYTES_HALF]);
            i5++;
        }
        if (this.forEncryption) {
            XOR(bArr2, i2, i3);
        } else {
            XOR(bArr, i2, i3);
        }
    }

    private byte select(boolean z, boolean z2, byte b, byte b2) {
        if (z && z2) {
            return (byte) 1;
        }
        if (z) {
            return (byte) 2;
        }
        return z2 ? b : b2;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int doFinal(byte[] bArr, int i) throws InvalidCipherTextException, IllegalStateException {
        PhotonBeetleEngine photonBeetleEngine;
        byte[] bArr2;
        if (!this.initialised) {
            throw new IllegalArgumentException("Need call init function before encryption/decryption");
        }
        int size = this.message.size();
        boolean z = this.forEncryption;
        int i2 = size - (z ? 0 : 16);
        if ((z && i2 + 16 + i > bArr.length) || (!z && i2 + i > bArr.length)) {
            throw new OutputLengthException("output buffer too short");
        }
        byte[] byteArray = this.message.toByteArray();
        byte[] byteArray2 = this.aadData.toByteArray();
        this.A = byteArray2;
        int length = byteArray2.length;
        if (length != 0 || i2 != 0) {
            this.input_empty = false;
        }
        byte bSelect = select(i2 != 0, length % this.RATE_INBYTES == 0, (byte) 3, (byte) 4);
        byte bSelect2 = select(length != 0, i2 % this.RATE_INBYTES == 0, (byte) 5, (byte) 6);
        if (length != 0) {
            int i3 = this.RATE_INBYTES;
            int i4 = ((length + i3) - 1) / i3;
            int i5 = 0;
            while (true) {
                int i6 = i4 - 1;
                PHOTON_Permutation();
                if (i5 >= i6) {
                    break;
                }
                byte[] bArr3 = this.A;
                int i7 = this.RATE_INBYTES;
                XOR(bArr3, i5 * i7, i7);
                i5++;
            }
            int i8 = this.RATE_INBYTES;
            int i9 = length - (i5 * i8);
            XOR(this.A, i5 * i8, i9);
            if (i9 < this.RATE_INBYTES) {
                byte[] bArr4 = this.state;
                bArr4[i9] = (byte) (bArr4[i9] ^ 1);
            }
            byte[] bArr5 = this.state;
            int i10 = this.STATE_INBYTES - 1;
            bArr5[i10] = (byte) ((bSelect << this.LAST_THREE_BITS_OFFSET) ^ bArr5[i10]);
        }
        if (i2 != 0) {
            int i11 = this.RATE_INBYTES;
            int i12 = ((i2 + i11) - 1) / i11;
            int i13 = 0;
            while (i13 < i12 - 1) {
                PHOTON_Permutation();
                int i14 = this.RATE_INBYTES;
                rhoohr(bArr, i + (i13 * i14), byteArray, i13 * i14, i14);
                i13++;
            }
            photonBeetleEngine = this;
            bArr2 = bArr;
            PHOTON_Permutation();
            int i15 = photonBeetleEngine.RATE_INBYTES;
            int i16 = i2 - (i13 * i15);
            photonBeetleEngine.rhoohr(bArr2, i + (i13 * i15), byteArray, i13 * i15, i16);
            if (i16 < photonBeetleEngine.RATE_INBYTES) {
                byte[] bArr6 = photonBeetleEngine.state;
                bArr6[i16] = (byte) (bArr6[i16] ^ 1);
            }
            byte[] bArr7 = photonBeetleEngine.state;
            int i17 = photonBeetleEngine.STATE_INBYTES - 1;
            bArr7[i17] = (byte) (bArr7[i17] ^ (bSelect2 << photonBeetleEngine.LAST_THREE_BITS_OFFSET));
        } else {
            photonBeetleEngine = this;
            bArr2 = bArr;
        }
        int i18 = i + i2;
        if (photonBeetleEngine.input_empty) {
            byte[] bArr8 = photonBeetleEngine.state;
            int i19 = photonBeetleEngine.STATE_INBYTES - 1;
            bArr8[i19] = (byte) (bArr8[i19] ^ (1 << photonBeetleEngine.LAST_THREE_BITS_OFFSET));
        }
        PHOTON_Permutation();
        byte[] bArr9 = new byte[16];
        photonBeetleEngine.T = bArr9;
        System.arraycopy(photonBeetleEngine.state, 0, bArr9, 0, 16);
        if (photonBeetleEngine.forEncryption) {
            System.arraycopy(photonBeetleEngine.T, 0, bArr2, i18, 16);
            i2 += 16;
        } else {
            for (int i20 = 0; i20 < 16; i20++) {
                if (photonBeetleEngine.T[i20] != byteArray[i2 + i20]) {
                    throw new IllegalArgumentException("Mac does not match");
                }
            }
        }
        reset(false);
        return i2;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public String getAlgorithmName() {
        return "Photon-Beetle AEAD";
    }

    public int getBlockSize() {
        return this.RATE_INBYTES;
    }

    public int getIVBytesSize() {
        return 16;
    }

    public int getKeyBytesSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public byte[] getMac() {
        return this.T;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getOutputSize(int i) {
        return i + 16;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getUpdateOutputSize(int i) {
        return i;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.forEncryption = z;
        if (!(cipherParameters instanceof ParametersWithIV)) {
            throw new IllegalArgumentException("Photon-Beetle AEAD init parameters must include an IV");
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] iv = parametersWithIV.getIV();
        this.N = iv;
        if (iv == null || iv.length != 16) {
            throw new IllegalArgumentException("Photon-Beetle AEAD requires exactly 16 bytes of IV");
        }
        if (!(parametersWithIV.getParameters() instanceof KeyParameter)) {
            throw new IllegalArgumentException("Photon-Beetle AEAD init parameters must include a key");
        }
        byte[] key = ((KeyParameter) parametersWithIV.getParameters()).getKey();
        this.K = key;
        if (key.length != 16) {
            throw new IllegalArgumentException("Photon-Beetle AEAD key must be 128 bits long");
        }
        CryptoServicesRegistrar.checkConstraints(new DefaultServiceProperties(getAlgorithmName(), 128, cipherParameters, Utils.getPurpose(z)));
        this.state = new byte[this.STATE_INBYTES];
        this.state_2d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 8, 8);
        this.T = new byte[16];
        this.initialised = true;
        reset(false);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADByte(byte b) {
        this.aadData.write(b);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADBytes(byte[] bArr, int i, int i2) {
        if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        this.aadData.write(bArr, i, i2);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processByte(byte b, byte[] bArr, int i) throws DataLengthException {
        return processBytes(new byte[]{b}, 0, 1, bArr, i);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException {
        if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        this.message.write(bArr, i, i2);
        return 0;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void reset() {
        if (!this.initialised) {
            throw new IllegalArgumentException("Need call init function before encryption/decryption");
        }
        reset(true);
    }
}
