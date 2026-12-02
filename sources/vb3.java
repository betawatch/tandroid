// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vb3 {
    public final wd6 a;
    public final sda b;
    public final int[] c;
    public final int d;
    public final n83 e;
    public final long f;
    public final vk8 g;
    public final tb3[] h;
    public k84 i;
    public f73 j;
    public int k;
    public uh0 l;
    public boolean m;

    public vb3(z31 z31Var, wd6 wd6Var, f73 f73Var, sda sdaVar, int i, int[] iArr, k84 k84Var, int i2, n83 n83Var, long j, boolean z, de9 de9Var, vk8 vk8Var) {
        pg9 pg9Var;
        tb3[] tb3VarArr;
        k94 ft4Var;
        jq4 jq4Var;
        a41 a41Var;
        this.a = wd6Var;
        this.j = f73Var;
        this.b = sdaVar;
        this.c = iArr;
        this.i = k84Var;
        this.d = i2;
        this.e = n83Var;
        this.k = i;
        this.f = j;
        vk8 vk8Var2 = vk8Var;
        this.g = vk8Var2;
        long d = f73Var.d(i);
        ArrayList a = a();
        this.h = new tb3[k84Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            pg9 pg9Var2 = (pg9) a.get(k84Var.j(i4));
            hh0 F = sdaVar.F(pg9Var2.b);
            tb3[] tb3VarArr2 = this.h;
            hh0 hh0Var = F == null ? (hh0) pg9Var2.b.get(i3) : F;
            jq4 jq4Var2 = pg9Var2.a;
            String str = jq4Var2.s;
            if (!pj7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    pg9Var = pg9Var2;
                    jq4Var = jq4Var2;
                    tb3VarArr = tb3VarArr2;
                    ft4Var = new ap6((mof) z31Var.c, !z31Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    ft4Var = new wi5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    ft4Var = new km0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    pg9Var = pg9Var2;
                    tb3VarArr = tb3VarArr2;
                    ft4Var = new ft4((mof) z31Var.c, (z31Var.b ? i5 : i5 | 32) | ft4.g(3), null, de9Var, vk8Var2);
                    jq4Var = jq4Var2;
                }
                a41Var = new a41(ft4Var, i2, jq4Var);
                a41 a41Var2 = a41Var;
                long j2 = d;
                int i6 = i4;
                tb3VarArr[i6] = new tb3(j2, pg9Var, hh0Var, a41Var2, 0L, pg9Var.b());
                i4 = i6 + 1;
                vk8Var2 = vk8Var;
                d = j2;
                i3 = 0;
            } else if (z31Var.b) {
                ft4Var = new qjb(((mof) z31Var.c).v(jq4Var2), jq4Var2);
            } else {
                a41Var = null;
                pg9Var = pg9Var2;
                tb3VarArr = tb3VarArr2;
                a41 a41Var22 = a41Var;
                long j22 = d;
                int i62 = i4;
                tb3VarArr[i62] = new tb3(j22, pg9Var, hh0Var, a41Var22, 0L, pg9Var.b());
                i4 = i62 + 1;
                vk8Var2 = vk8Var;
                d = j22;
                i3 = 0;
            }
            pg9Var = pg9Var2;
            jq4Var = jq4Var2;
            tb3VarArr = tb3VarArr2;
            a41Var = new a41(ft4Var, i2, jq4Var);
            a41 a41Var222 = a41Var;
            long j222 = d;
            int i622 = i4;
            tb3VarArr[i622] = new tb3(j222, pg9Var, hh0Var, a41Var222, 0L, pg9Var.b());
            i4 = i622 + 1;
            vk8Var2 = vk8Var;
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
