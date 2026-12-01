// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vb3 {
    public final xd6 a;
    public final rda b;
    public final int[] c;
    public final int d;
    public final n83 e;
    public final long f;
    public final tk8 g;
    public final tb3[] h;
    public l84 i;
    public f73 j;
    public int k;
    public uh0 l;
    public boolean m;

    public vb3(z31 z31Var, xd6 xd6Var, f73 f73Var, rda rdaVar, int i, int[] iArr, l84 l84Var, int i2, n83 n83Var, long j, boolean z, ce9 ce9Var, tk8 tk8Var) {
        pg9 pg9Var;
        tb3[] tb3VarArr;
        l94 gt4Var;
        kq4 kq4Var;
        a41 a41Var;
        this.a = xd6Var;
        this.j = f73Var;
        this.b = rdaVar;
        this.c = iArr;
        this.i = l84Var;
        this.d = i2;
        this.e = n83Var;
        this.k = i;
        this.f = j;
        tk8 tk8Var2 = tk8Var;
        this.g = tk8Var2;
        long d = f73Var.d(i);
        ArrayList a = a();
        this.h = new tb3[l84Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            pg9 pg9Var2 = (pg9) a.get(l84Var.j(i4));
            hh0 F = rdaVar.F(pg9Var2.b);
            tb3[] tb3VarArr2 = this.h;
            hh0 hh0Var = F == null ? (hh0) pg9Var2.b.get(i3) : F;
            kq4 kq4Var2 = pg9Var2.a;
            String str = kq4Var2.s;
            if (!pj7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    pg9Var = pg9Var2;
                    kq4Var = kq4Var2;
                    tb3VarArr = tb3VarArr2;
                    gt4Var = new bp6((lof) z31Var.c, !z31Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    gt4Var = new xi5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    gt4Var = new km0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    pg9Var = pg9Var2;
                    tb3VarArr = tb3VarArr2;
                    gt4Var = new gt4((lof) z31Var.c, (z31Var.b ? i5 : i5 | 32) | gt4.g(3), null, ce9Var, tk8Var2);
                    kq4Var = kq4Var2;
                }
                a41Var = new a41(gt4Var, i2, kq4Var);
                a41 a41Var2 = a41Var;
                long j2 = d;
                int i6 = i4;
                tb3VarArr[i6] = new tb3(j2, pg9Var, hh0Var, a41Var2, 0L, pg9Var.b());
                i4 = i6 + 1;
                tk8Var2 = tk8Var;
                d = j2;
                i3 = 0;
            } else if (z31Var.b) {
                gt4Var = new pjb(((lof) z31Var.c).v(kq4Var2), kq4Var2);
            } else {
                a41Var = null;
                pg9Var = pg9Var2;
                tb3VarArr = tb3VarArr2;
                a41 a41Var22 = a41Var;
                long j22 = d;
                int i62 = i4;
                tb3VarArr[i62] = new tb3(j22, pg9Var, hh0Var, a41Var22, 0L, pg9Var.b());
                i4 = i62 + 1;
                tk8Var2 = tk8Var;
                d = j22;
                i3 = 0;
            }
            pg9Var = pg9Var2;
            kq4Var = kq4Var2;
            tb3VarArr = tb3VarArr2;
            a41Var = new a41(gt4Var, i2, kq4Var);
            a41 a41Var222 = a41Var;
            long j222 = d;
            int i622 = i4;
            tb3VarArr[i622] = new tb3(j222, pg9Var, hh0Var, a41Var222, 0L, pg9Var.b());
            i4 = i622 + 1;
            tk8Var2 = tk8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ea) list.get(i)).c);
        }
        return arrayList;
    }

    public final tb3 b(int i) {
        tb3[] tb3VarArr = this.h;
        tb3 tb3Var = tb3VarArr[i];
        hh0 F = this.b.F(tb3Var.b.b);
        if (F == null || F.equals(tb3Var.c)) {
            return tb3Var;
        }
        tb3 tb3Var2 = new tb3(tb3Var.e, tb3Var.b, F, tb3Var.a, tb3Var.f, tb3Var.d);
        tb3VarArr[i] = tb3Var2;
        return tb3Var2;
    }
}
