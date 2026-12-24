// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vt6 implements nn7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public vt6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                uaf.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                uaf.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                uaf.f(z);
                break;
            case "auxiliary.tracks.map":
                uaf.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        uaf.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = ho4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vt6.class != obj.getClass()) {
            return false;
        }
        vt6 vt6Var = (vt6) obj;
        return this.a.equals(vt6Var.a) && Arrays.equals(this.b, vt6Var.b) && this.c == vt6Var.c && this.d == vt6Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + xu2.h(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = ho4.r("track types = ");
                new o36(String.valueOf(',')).a(r, d.iterator());
                sb = r.toString();
            }
            sb = spc.g0(bArr);
        } else if (i == 1) {
            sb = spc.r(bArr);
        } else if (i == 23) {
            uaf.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(Float.intBitsToFloat(o4f.c(bArr[0], bArr[1], bArr[2], bArr[3])));
        } else if (i == 67) {
            uaf.b(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            sb = String.valueOf(o4f.c(bArr[0], bArr[1], bArr[2], bArr[3]));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new m88(bArr).G());
            }
            sb = spc.g0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return ho4.q("mdta: key=", str, ", value=", sb);
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
