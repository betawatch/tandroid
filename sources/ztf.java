// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ztf {
    public static final Logger e = Logger.getLogger(ztf.class.getName());
    public static final boolean f = ywf.e;
    public tle a;
    public final byte[] b;
    public final int c;
    public int d;

    public ztf(int i, byte[] bArr) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i)));
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int m(int i) {
        if (i >= 0) {
            return o(i);
        }
        return 10;
    }

    public static int n(String str) {
        int length;
        try {
            length = axf.c(str);
        } catch (zwf unused) {
            length = str.getBytes(wuf.a).length;
        }
        return o(length) + length;
    }

    public static int o(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int p(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            j >>>= 14;
            i += 2;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public final void a(byte b) {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            this.d = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e2) {
            throw new in2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void b(int i, byte[] bArr) {
        try {
            System.arraycopy(bArr, 0, this.b, this.d, i);
            this.d += i;
        } catch (IndexOutOfBoundsException e2) {
            throw new in2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(i)), e2);
        }
    }

    public final void c(int i, ptf ptfVar) {
        j((i << 3) | 2);
        j(ptfVar.j());
        b(ptfVar.j(), ptfVar.b);
    }

    public final void d(int i, int i2) {
        j((i << 3) | 5);
        e(i2);
    }

    public final void e(int i) {
        try {
            byte[] bArr = this.b;
            int i2 = this.d;
            int i3 = i2 + 1;
            this.d = i3;
            bArr[i2] = (byte) (i & sv7.d4);
            int i4 = i2 + 2;
            this.d = i4;
            bArr[i3] = (byte) ((i >> 8) & sv7.d4);
            int i5 = i2 + 3;
            this.d = i5;
            bArr[i4] = (byte) ((i >> 16) & sv7.d4);
            this.d = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & sv7.d4);
        } catch (IndexOutOfBoundsException e2) {
            throw new in2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void f(int i, long j) {
        j((i << 3) | 1);
        g(j);
    }

    public final void g(long j) {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            bArr[i] = (byte) (((int) j) & sv7.d4);
            int i3 = i + 2;
            this.d = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & sv7.d4);
            int i4 = i + 3;
            this.d = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & sv7.d4);
            int i5 = i + 4;
            this.d = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & sv7.d4);
            int i6 = i + 5;
            this.d = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & sv7.d4);
            int i7 = i + 6;
            this.d = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & sv7.d4);
            int i8 = i + 7;
            this.d = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & sv7.d4);
            this.d = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & sv7.d4);
        } catch (IndexOutOfBoundsException e2) {
            throw new in2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void h(int i, String str) {
        j((i << 3) | 2);
        int i2 = this.d;
        try {
            int o = o(str.length() * 3);
            int o2 = o(str.length());
            int i3 = this.c;
            byte[] bArr = this.b;
            if (o2 != o) {
                j(axf.c(str));
                int i4 = this.d;
                this.d = axf.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + o2;
                this.d = i5;
                int b = axf.b(str, bArr, i5, i3 - i5);
                this.d = i2;
                j((b - i2) - o2);
                this.d = b;
            }
        } catch (IndexOutOfBoundsException e2) {
            throw new in2(e2);
        } catch (zwf e3) {
            this.d = i2;
            e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(wuf.a);
            try {
                int length = bytes.length;
                j(length);
                b(length, bytes);
            } catch (IndexOutOfBoundsException e4) {
                throw new in2(e4);
            }
        }
    }

    public final void i(int i, int i2) {
        j((i << 3) | i2);
    }

    public final void j(int i) {
        while (true) {
            int i2 = i & (-128);
            try {
                byte[] bArr = this.b;
                int i3 = this.d;
                if (i2 == 0) {
                    this.d = i3 + 1;
                    bArr[i3] = (byte) i;
                    return;
                } else {
                    this.d = i3 + 1;
                    bArr[i3] = (byte) ((i & sv7.K1) | 128);
                    i >>>= 7;
                }
            } catch (IndexOutOfBoundsException e2) {
                throw new in2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
            }
        }
    }

    public final void k(int i, long j) {
        j(i << 3);
        l(j);
    }

    public final void l(long j) {
        boolean z = f;
        byte[] bArr = this.b;
        int i = this.c;
        if (!z || i - this.d < 10) {
            while (true) {
                long j2 = j & (-128);
                try {
                    int i2 = this.d;
                    if (j2 == 0) {
                        this.d = i2 + 1;
                        bArr[i2] = (byte) j;
                        return;
                    } else {
                        this.d = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) & sv7.K1) | 128);
                        j >>>= 7;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    throw new in2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(i), 1), e2);
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = (int) j;
                int i4 = this.d;
                if (j3 == 0) {
                    this.d = i4 + 1;
                    ywf.c.u(bArr, ywf.f + i4, (byte) i3);
                    return;
                } else {
                    this.d = i4 + 1;
                    ywf.c.u(bArr, ywf.f + i4, (byte) ((i3 & sv7.K1) | 128));
                    j >>>= 7;
                }
            }
        }
    }
}
