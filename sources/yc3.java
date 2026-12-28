// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yc3 {
    public final mh6 a;
    public final fha b;
    public final int[] c;
    public final int d;
    public final h93 e;
    public final long f;
    public final ro8 g;
    public final wc3[] h;
    public ra4 i;
    public z73 j;
    public int k;
    public jj0 l;
    public boolean m;

    public yc3(e51 e51Var, mh6 mh6Var, z73 z73Var, fha fhaVar, int i, int[] iArr, ra4 ra4Var, int i2, h93 h93Var, long j, boolean z, oh9 oh9Var, ro8 ro8Var) {
        bk9 bk9Var;
        wc3[] wc3VarArr;
        wb4 hw4Var;
        dt4 dt4Var;
        f51 f51Var;
        this.a = mh6Var;
        this.j = z73Var;
        this.b = fhaVar;
        this.c = iArr;
        this.i = ra4Var;
        this.d = i2;
        this.e = h93Var;
        this.k = i;
        this.f = j;
        ro8 ro8Var2 = ro8Var;
        this.g = ro8Var2;
        long d = z73Var.d(i);
        ArrayList a = a();
        this.h = new wc3[ra4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            bk9 bk9Var2 = (bk9) a.get(ra4Var.j(i4));
            wi0 N = fhaVar.N(bk9Var2.b);
            wc3[] wc3VarArr2 = this.h;
            wi0 wi0Var = N == null ? (wi0) bk9Var2.b.get(i3) : N;
            dt4 dt4Var2 = bk9Var2.a;
            String str = dt4Var2.s;
            if (!sm7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    bk9Var = bk9Var2;
                    dt4Var = dt4Var2;
                    wc3VarArr = wc3VarArr2;
                    hw4Var = new qs6((egi) e51Var.c, !e51Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    hw4Var = new km5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    hw4Var = new zn0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    bk9Var = bk9Var2;
                    wc3VarArr = wc3VarArr2;
                    hw4Var = new hw4((egi) e51Var.c, (e51Var.b ? i5 : i5 | 32) | hw4.g(3), null, oh9Var, ro8Var2);
                    dt4Var = dt4Var2;
                }
                f51Var = new f51(hw4Var, i2, dt4Var);
                f51 f51Var2 = f51Var;
                long j2 = d;
                int i6 = i4;
                wc3VarArr[i6] = new wc3(j2, bk9Var, wi0Var, f51Var2, 0L, bk9Var.c());
                i4 = i6 + 1;
                ro8Var2 = ro8Var;
                d = j2;
                i3 = 0;
            } else if (e51Var.b) {
                hw4Var = new smb(((egi) e51Var.c).m(dt4Var2), dt4Var2);
            } else {
                f51Var = null;
                bk9Var = bk9Var2;
                wc3VarArr = wc3VarArr2;
                f51 f51Var22 = f51Var;
                long j22 = d;
                int i62 = i4;
                wc3VarArr[i62] = new wc3(j22, bk9Var, wi0Var, f51Var22, 0L, bk9Var.c());
                i4 = i62 + 1;
                ro8Var2 = ro8Var;
                d = j22;
                i3 = 0;
            }
            bk9Var = bk9Var2;
            dt4Var = dt4Var2;
            wc3VarArr = wc3VarArr2;
            f51Var = new f51(hw4Var, i2, dt4Var);
            f51 f51Var222 = f51Var;
            long j222 = d;
            int i622 = i4;
            wc3VarArr[i622] = new wc3(j222, bk9Var, wi0Var, f51Var222, 0L, bk9Var.c());
            i4 = i622 + 1;
            ro8Var2 = ro8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ga) list.get(i)).c);
        }
        return arrayList;
    }

    public final wc3 b(int i) {
        wc3[] wc3VarArr = this.h;
        wc3 wc3Var = wc3VarArr[i];
        wi0 N = this.b.N(wc3Var.b.b);
        if (N == null || N.equals(wc3Var.c)) {
            return wc3Var;
        }
        wc3 wc3Var2 = new wc3(wc3Var.e, wc3Var.b, N, wc3Var.a, wc3Var.f, wc3Var.d);
        wc3VarArr[i] = wc3Var2;
        return wc3Var2;
    }
}
