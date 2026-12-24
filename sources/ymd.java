// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ymd extends BufferedOutputStream {
    public final void a(xmd xmdVar) {
        byte[] bArr;
        write((xmdVar.a ? 128 : 0) | (xmdVar.b ? 64 : 0) | (xmdVar.c ? 32 : 0) | (xmdVar.d ? 16 : 0) | (xmdVar.e & 15));
        byte[] bArr2 = xmdVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? j38.c4 : 255);
        byte[] bArr3 = xmdVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & j38.d4), (byte) (length2 & j38.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & j38.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        du7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = xmdVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & j38.d4);
        }
        write(bArr6);
    }
}
