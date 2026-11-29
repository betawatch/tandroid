// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xb3 {
    public final qc6 a;
    public final nba b;
    public final int[] c;
    public final int d;
    public final p83 e;
    public final long f;
    public final qi8 g;
    public final vb3[] h;
    public h84 i;
    public h73 j;
    public int k;
    public ki0 l;
    public boolean m;

    public xb3(n41 n41Var, qc6 qc6Var, h73 h73Var, nba nbaVar, int i, int[] iArr, h84 h84Var, int i2, p83 p83Var, long j, boolean z, bc9 bc9Var, qi8 qi8Var) {
        oe9 oe9Var;
        vb3[] vb3VarArr;
        h94 js4Var;
        np4 np4Var;
        o41 o41Var;
        this.a = qc6Var;
        this.j = h73Var;
        this.b = nbaVar;
        this.c = iArr;
        this.i = h84Var;
        this.d = i2;
        this.e = p83Var;
        this.k = i;
        this.f = j;
        qi8 qi8Var2 = qi8Var;
        this.g = qi8Var2;
        long d = h73Var.d(i);
        ArrayList a = a();
        this.h = new vb3[h84Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            oe9 oe9Var2 = (oe9) a.get(h84Var.j(i4));
            xh0 E = nbaVar.E(oe9Var2.b);
            vb3[] vb3VarArr2 = this.h;
            xh0 xh0Var = E == null ? (xh0) oe9Var2.b.get(i3) : E;
            np4 np4Var2 = oe9Var2.a;
            String str = np4Var2.s;
            if (!hi7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    oe9Var = oe9Var2;
                    np4Var = np4Var2;
                    vb3VarArr = vb3VarArr2;
                    js4Var = new un6((dmf) n41Var.c, !n41Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    js4Var = new qh5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    js4Var = new zm0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    oe9Var = oe9Var2;
                    vb3VarArr = vb3VarArr2;
                    js4Var = new js4((dmf) n41Var.c, (n41Var.b ? i5 : i5 | 32) | js4.g(3), null, bc9Var, qi8Var2);
                    np4Var = np4Var2;
                }
                o41Var = new o41(js4Var, i2, np4Var);
                o41 o41Var2 = o41Var;
                long j2 = d;
                int i6 = i4;
                vb3VarArr[i6] = new vb3(j2, oe9Var, xh0Var, o41Var2, 0L, oe9Var.b());
                i4 = i6 + 1;
                qi8Var2 = qi8Var;
                d = j2;
                i3 = 0;
            } else if (n41Var.b) {
                js4Var = new nhb(((dmf) n41Var.c).r(np4Var2), np4Var2);
            } else {
                o41Var = null;
                oe9Var = oe9Var2;
                vb3VarArr = vb3VarArr2;
                o41 o41Var22 = o41Var;
                long j22 = d;
                int i62 = i4;
                vb3VarArr[i62] = new vb3(j22, oe9Var, xh0Var, o41Var22, 0L, oe9Var.b());
                i4 = i62 + 1;
                qi8Var2 = qi8Var;
                d = j22;
                i3 = 0;
            }
            oe9Var = oe9Var2;
            np4Var = np4Var2;
            vb3VarArr = vb3VarArr2;
            o41Var = new o41(js4Var, i2, np4Var);
            o41 o41Var222 = o41Var;
            long j222 = d;
            int i622 = i4;
            vb3VarArr[i622] = new vb3(j222, oe9Var, xh0Var, o41Var222, 0L, oe9Var.b());
            i4 = i622 + 1;
            qi8Var2 = qi8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((fa) list.get(i)).c);
        }
        return arrayList;
    }

    public final vb3 b(int i) {
        vb3[] vb3VarArr = this.h;
        vb3 vb3Var = vb3VarArr[i];
        xh0 E = this.b.E(vb3Var.b.b);
        if (E == null || E.equals(vb3Var.c)) {
            return vb3Var;
        }
        vb3 vb3Var2 = new vb3(vb3Var.e, vb3Var.b, E, vb3Var.a, vb3Var.f, vb3Var.d);
        vb3VarArr[i] = vb3Var2;
        return vb3Var2;
    }
}
