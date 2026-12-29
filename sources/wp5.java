// default package

import java.io.EOFException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wp5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public wp5(cl2 cl2Var) {
        int m2;
        byte b;
        byte b2;
        uc9 uc9Var = (uc9) cl2Var.b;
        long j = uc9Var.b;
        nk4 nk4Var = (nk4) cl2Var.d;
        c71 c71Var = (c71) nk4Var.a;
        int i = ((yp5) cl2Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = c71Var.read(bArr, i2, 3 - i2);
                if (read <= 0) {
                    throw new EOFException();
                }
                i2 += read;
            }
            this.a = new String(bArr, "ISO-8859-1");
        } else {
            byte[] bArr2 = new byte[4];
            int i3 = 0;
            while (i3 < 4) {
                int read2 = c71Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            m2 = ((nk4Var.c2() & 255) << 16) | ((nk4Var.c2() & 255) << 8) | (nk4Var.c2() & 255);
            this.c = m2;
        } else if (i == 3) {
            m2 = nk4Var.j2();
            this.c = m2;
        } else {
            m2 = nk4Var.m2();
            this.c = m2;
        }
        if (i > 2) {
            nk4Var.c2();
            byte c2 = nk4Var.c2();
            byte b5 = 64;
            if (i == 3) {
                b4 = 128;
                b2 = 0;
                b = 32;
                b3 = 0;
            } else {
                b = 64;
                b2 = 1;
                b5 = 4;
            }
            boolean z = (b4 & c2) != 0;
            this.e = z;
            this.d = (b3 & c2) != 0;
            boolean z2 = (b5 & c2) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = nk4Var.j2();
                    m2 -= 4;
                    this.c = m2;
                }
                if (z2) {
                    nk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if ((c2 & b) != 0) {
                    nk4Var.c2();
                    this.c = m2 - 1;
                }
            } else {
                if ((b & c2) != 0) {
                    nk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if (z2) {
                    nk4Var.c2();
                    m2--;
                    this.c = m2;
                }
                if ((c2 & b2) != 0) {
                    this.g = nk4Var.m2();
                    this.c = m2 - 4;
                }
            }
        }
        this.b = (int) (uc9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", wp5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
