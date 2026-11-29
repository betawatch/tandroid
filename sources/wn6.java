// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wn6 implements wh7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public wn6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                kze.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                kze.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                kze.f(z);
                break;
            case "auxiliary.tracks.map":
                kze.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        kze.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = te4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wn6.class != obj.getClass()) {
            return false;
        }
        wn6 wn6Var = (wn6) obj;
        return this.a.equals(wn6Var.a) && Arrays.equals(this.b, wn6Var.b) && this.c == wn6Var.c && this.d == wn6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + ht2.j(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = te4.r("track types = ");
                new ky5(String.valueOf(','), (byte) 0).a(r, d.iterator());
                sb = r.toString();
            }
            sb = ifc.g0(bArr);
        } else if (i == 1) {
            sb = ifc.r(bArr);
        } else if (i == 23) {
            kze.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(ite.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            kze.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(ite.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new n08(bArr).G());
            }
            sb = ifc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return te4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}
