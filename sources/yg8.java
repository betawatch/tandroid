// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yg8 extends g0g {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ne d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean J;
        boolean z;
        int i;
        int i2;
        ne neVar = new ne(bArr.length + 1, (byte) 3);
        neVar.P(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            J = neVar.J(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (J) {
                int i4 = i3 / 8;
                ((ByteBuffer) neVar.c).put(i4, (byte) (neVar.E(i4) & (~(1 << (i3 % 8)))));
            }
            int Q = neVar.Q(iArr, 2);
            if (Q == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int E = (neVar.E(i5) & 255) + ((neVar.E(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + E) << 3;
                if (E == 0) {
                    z = true;
                    i = neVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        J = true;
                    }
                    if (J && z) {
                        zArr[0] = true;
                    }
                }
            } else if (Q == 1) {
                uo4 uo4Var = uo4.e;
                po4 po4Var = po4.e;
                while (true) {
                    int q = uo4Var.q(neVar, iArr);
                    if (q == 256) {
                        break;
                    }
                    if (q < 0 || q > 255) {
                        gh3.e(neVar, iArr, q);
                        gh3.c(neVar, iArr, po4Var);
                    }
                }
            } else {
                if (Q != 2) {
                    throw new y50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", yg8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                ur[] urVarArr = new ur[2];
                gh3.d(neVar, iArr, urVarArr);
                ur urVar = urVarArr[0];
                ur urVar2 = urVarArr[1];
                while (true) {
                    int q2 = urVar.q(neVar, iArr);
                    if (q2 == 256) {
                        break;
                    }
                    if (q2 < 0 || q2 > 255) {
                        gh3.e(neVar, iArr, q2);
                        gh3.c(neVar, iArr, urVar2);
                    }
                }
            }
            z = false;
            i = neVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (J) {
                zArr[0] = true;
            }
        } while (!J);
        if (zArr[0]) {
            return neVar.V(0, nu8.h(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            neVar.O(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return neVar.V(0, ((i7 + 2) / 8) + 1);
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
            throw new f0g(42, h50.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        ne neVar = new ne(bArr.length + 4, (byte) 3);
        neVar.P(bArr);
        neVar.P(e);
        ne neVar2 = this.d;
        if (neVar2 == null) {
            neVar2 = new ne(0, (byte) 3);
            this.d = neVar2;
        }
        int i = neVar2.b;
        try {
            fh3.a(neVar, neVar2);
            ne neVar3 = this.d;
            byte[] V = neVar3.V(i, neVar3.b);
            ne neVar4 = this.d;
            if (((ByteBuffer) neVar4.c).capacity() > 0) {
                int i2 = neVar4.b;
                byte[] V2 = neVar4.V(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(V2);
                neVar4.c = wrap;
                wrap.position(V2.length);
                neVar4.b = V2.length;
            }
            return V;
        } catch (Exception e2) {
            throw new f0g(43, h50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
