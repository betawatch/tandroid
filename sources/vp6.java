// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vp6 implements xj7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public vp6(String str, byte[] bArr, int i, int i2) {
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

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        v2f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = ig4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vp6.class != obj.getClass()) {
            return false;
        }
        vp6 vp6Var = (vp6) obj;
        return this.a.equals(vp6Var.a) && Arrays.equals(this.b, vp6Var.b) && this.c == vp6Var.c && this.d == vp6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + wt2.j(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = ig4.r("track types = ");
                new re3(String.valueOf(',')).a(r, d.iterator());
                sb = r.toString();
            }
            sb = gic.g0(bArr);
        } else if (i == 1) {
            sb = gic.r(bArr);
        } else if (i == 23) {
            v2f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(twe.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            v2f.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(twe.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new c38(bArr).G());
            }
            sb = gic.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return ig4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}
