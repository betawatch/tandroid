// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yn6 implements rg7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public yn6(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                d7i.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                d7i.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                d7i.f(z);
                break;
            case "auxiliary.tracks.map":
                d7i.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        d7i.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = tm6.i(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yn6.class == obj.getClass()) {
            yn6 yn6Var = (yn6) obj;
            if (this.a.equals(yn6Var.a) && Arrays.equals(this.b, yn6Var.b) && this.c == yn6Var.c && this.d == yn6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + sr2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder t = vd4.t("track types = ");
                new se3(String.valueOf(',')).U(t, d.iterator());
                sb = t.toString();
            }
            sb = ojf.l0(bArr);
        } else if (i == 1) {
            sb = ojf.t(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(k1i.c(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(k1i.c(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new r18(bArr).G());
            }
            sb = ojf.l0(bArr);
        } else {
            sb = String.valueOf(bArr[0] & 255);
        }
        return tm6.q("mdta: key=", str, ", value=", sb);
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
