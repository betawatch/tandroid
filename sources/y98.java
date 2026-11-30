// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y98 extends h3d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ed d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean i0;
        boolean z;
        int i;
        int i2;
        ed edVar = new ed(bArr.length + 1, (byte) 3);
        edVar.n0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            i0 = edVar.i0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (i0) {
                int i4 = i3 / 8;
                ((ByteBuffer) edVar.c).put(i4, (byte) (edVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int o0 = edVar.o0(iArr, 2);
            if (o0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (edVar.g0(i5) & 255) + ((edVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = edVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        i0 = true;
                    }
                    if (i0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (o0 == 1) {
                cl4 cl4Var = cl4.e;
                xk4 xk4Var = xk4.e;
                while (true) {
                    int m = cl4Var.m(edVar, iArr);
                    if (m == 256) {
                        break;
                    }
                    if (m < 0 || m > 255) {
                        ge3.e(edVar, iArr, m);
                        ge3.c(edVar, iArr, xk4Var);
                    }
                }
            } else {
                if (o0 != 2) {
                    throw new v30(String.format("[%s] Bad compression type '11' at the bit index '%d'.", y98.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                iq[] iqVarArr = new iq[2];
                ge3.d(edVar, iArr, iqVarArr);
                iq iqVar = iqVarArr[0];
                iq iqVar2 = iqVarArr[1];
                while (true) {
                    int m2 = iqVar.m(edVar, iArr);
                    if (m2 == 256) {
                        break;
                    }
                    if (m2 < 0 || m2 > 255) {
                        ge3.e(edVar, iArr, m2);
                        ge3.c(edVar, iArr, iqVar2);
                    }
                }
            }
            z = false;
            i = edVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (i0) {
                zArr[0] = true;
            }
        } while (!i0);
        if (zArr[0]) {
            return edVar.s0(0, tn8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            edVar.m0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return edVar.s0(0, ((i7 + 2) / 8) + 1);
    }

    public final byte[] b(byte[] bArr) {
        int i = this.c;
        if (i != 32768 && bArr.length >= i) {
            return bArr;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(-1, true);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr, 0, bArr.length);
            deflaterOutputStream.close();
            deflater.end();
            return a(byteArrayOutputStream.toByteArray());
        } catch (Exception e2) {
            throw new g3d(42, b00.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        ed edVar = new ed(bArr.length + 4, (byte) 3);
        edVar.n0(bArr);
        edVar.n0(e);
        ed edVar2 = this.d;
        if (edVar2 == null) {
            edVar2 = new ed(0, (byte) 3);
            this.d = edVar2;
        }
        int i = edVar2.b;
        try {
            fe3.a(edVar, edVar2);
            ed edVar3 = this.d;
            byte[] s0 = edVar3.s0(i, edVar3.b);
            ed edVar4 = this.d;
            if (((ByteBuffer) edVar4.c).capacity() > 0) {
                int i2 = edVar4.b;
                byte[] s02 = edVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                edVar4.c = wrap;
                wrap.position(s02.length);
                edVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new g3d(43, b00.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
