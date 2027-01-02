// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w7g extends BufferedOutputStream {
    public final void a(v7g v7gVar) {
        byte[] bArr;
        write((v7gVar.a ? 128 : 0) | (v7gVar.b ? 64 : 0) | (v7gVar.c ? 32 : 0) | (v7gVar.d ? 16 : 0) | (v7gVar.e & 15));
        byte[] bArr2 = v7gVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? jq7.c4 : 255);
        byte[] bArr3 = v7gVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & jq7.d4), (byte) (length2 & jq7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & jq7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        gh7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = v7gVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & jq7.d4);
        }
        write(bArr6);
    }
}
