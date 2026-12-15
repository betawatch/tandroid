// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class y9d extends BufferedOutputStream {
    public final void a(x9d x9dVar) {
        byte[] bArr;
        write((x9dVar.a ? 128 : 0) | (x9dVar.b ? 64 : 0) | (x9dVar.c ? 32 : 0) | (x9dVar.d ? 16 : 0) | (x9dVar.e & 15));
        byte[] bArr2 = x9dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? rv7.c4 : 255);
        byte[] bArr3 = x9dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & rv7.d4), (byte) (length2 & rv7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & rv7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        xm7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = x9dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & rv7.d4);
        }
        write(bArr6);
    }
}
