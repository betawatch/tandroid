// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xp6 implements yj7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public xp6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                v2f.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                v2f.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                v2f.f(z);
                break;
            case "auxiliary.tracks.map":
                v2f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // yj7
    public final er4 a() {
        return null;
    }

    @Override // yj7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        v2f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = en4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xp6.class != obj.getClass()) {
            return false;
        }
        xp6 xp6Var = (xp6) obj;
        return this.a.equals(xp6Var.a) && Arrays.equals(this.b, xp6Var.b) && this.c == xp6Var.c && this.d == xp6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + zt2.i(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = en4.r("track types = ");
                new se3(String.valueOf(',')).a(r, d.iterator());
                sb = r.toString();
            }
            sb = hic.g0(bArr);
        } else if (i == 1) {
            sb = hic.r(bArr);
        } else if (i == 23) {
            v2f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(twe.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            v2f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(twe.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new d38(bArr).G());
            }
            sb = hic.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return en4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // yj7
    public final void b(jx6 jx6Var) {
    }
}
