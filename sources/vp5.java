// default package

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vp5 {
    public static final oc4 e = new oc4((byte) 1);
    public final uc9 a;
    public final yp5 b;
    public final wp5 c;
    public final nk4 d;

    public vp5(InputStream inputStream, long j, int i, yp5 yp5Var, wp5 wp5Var) {
        uc9 uc9Var = new uc9(inputStream, j, i);
        this.a = uc9Var;
        this.d = new nk4(uc9Var);
        this.b = yp5Var;
        this.c = wp5Var;
    }

    public static String a(byte[] bArr, int i, sp5 sp5Var, boolean z) {
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (bArr[i3] == 0 && (sp5Var != sp5.d || i2 != 0 || i3 % 2 == 0)) {
                    i2++;
                    byte b = sp5Var.b;
                    if (i2 == b) {
                        i = (i3 + 1) - b;
                        break;
                    }
                } else {
                    i2 = 0;
                }
            }
        }
        try {
            String str = new String(bArr, 0, i, sp5Var.a.name());
            return (str.length() <= 0 || str.charAt(0) != 65279) ? str : str.substring(1);
        } catch (Exception unused) {
            return "";
        }
    }

    public final sp5 b() {
        byte c2 = this.d.c2();
        if (c2 == 0) {
            return sp5.c;
        }
        if (c2 == 1) {
            return sp5.d;
        }
        if (c2 == 2) {
            return sp5.e;
        }
        if (c2 == 3) {
            return sp5.f;
        }
        throw new tp5(mob.j(c2, "Invalid encoding: "));
    }

    public final String c(int i, sp5 sp5Var) {
        if (i > this.a.f()) {
            throw new tp5(mob.j(i, "Could not read fixed-length string of length: "));
        }
        up5 up5Var = (up5) e.get();
        byte[] bArr = up5Var.a;
        if (i > bArr.length) {
            int length = bArr.length << 1;
            while (i > length) {
                length <<= 1;
            }
            bArr = new byte[length];
            up5Var.a = bArr;
        }
        int i2 = 0;
        while (i2 < i) {
            int read = ((c71) this.d.a).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new EOFException();
            }
            i2 += read;
        }
        return a(bArr, i, sp5Var, true);
    }

    public final String d(int i, sp5 sp5Var) {
        int min = Math.min(i, (int) this.a.f());
        up5 up5Var = (up5) e.get();
        byte[] bArr = up5Var.a;
        if (min > bArr.length) {
            int length = bArr.length;
            do {
                length <<= 1;
            } while (min > length);
            bArr = new byte[length];
            up5Var.a = bArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            byte c2 = this.d.c2();
            bArr[i3] = c2;
            if (c2 != 0 || (sp5Var == sp5.d && i2 == 0 && i3 % 2 != 0)) {
                i2 = 0;
            } else {
                i2++;
                byte b = sp5Var.b;
                if (i2 == b) {
                    return a(bArr, (i3 + 1) - b, sp5Var, false);
                }
            }
        }
        throw new tp5("Could not read zero-termiated string");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("id3v2frame[pos=");
        uc9 uc9Var = this.a;
        sb.append(uc9Var.b);
        sb.append(", ");
        sb.append(uc9Var.f());
        sb.append(" left]");
        return sb.toString();
    }
}
