// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yc3 {
    public final mg6 a;
    public final uga b;
    public final int[] c;
    public final int d;
    public final q93 e;
    public final long f;
    public final go8 g;
    public final wc3[] h;
    public n94 i;
    public i83 j;
    public int k;
    public si0 l;
    public boolean m;

    public yc3(w41 w41Var, mg6 mg6Var, i83 i83Var, uga ugaVar, int i, int[] iArr, n94 n94Var, int i2, q93 q93Var, long j, boolean z, mh9 mh9Var, go8 go8Var) {
        ak9 ak9Var;
        wc3[] wc3VarArr;
        ma4 ru4Var;
        ur4 ur4Var;
        x41 x41Var;
        this.a = mg6Var;
        this.j = i83Var;
        this.b = ugaVar;
        this.c = iArr;
        this.i = n94Var;
        this.d = i2;
        this.e = q93Var;
        this.k = i;
        this.f = j;
        go8 go8Var2 = go8Var;
        this.g = go8Var2;
        long d = i83Var.d(i);
        ArrayList a = a();
        this.h = new wc3[n94Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            ak9 ak9Var2 = (ak9) a.get(n94Var.j(i4));
            fi0 a0 = ugaVar.a0(ak9Var2.b);
            wc3[] wc3VarArr2 = this.h;
            fi0 fi0Var = a0 == null ? (fi0) ak9Var2.b.get(i3) : a0;
            ur4 ur4Var2 = ak9Var2.a;
            String str = ur4Var2.s;
            if (!gm7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    ak9Var = ak9Var2;
                    ur4Var = ur4Var2;
                    wc3VarArr = wc3VarArr2;
                    ru4Var = new sr6((zrf) w41Var.c, !w41Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    ru4Var = new kl5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    ru4Var = new hn0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    ak9Var = ak9Var2;
                    wc3VarArr = wc3VarArr2;
                    ru4Var = new ru4((zrf) w41Var.c, (w41Var.b ? i5 : i5 | 32) | ru4.g(3), null, mh9Var, go8Var2);
                    ur4Var = ur4Var2;
                }
                x41Var = new x41(ru4Var, i2, ur4Var);
                x41 x41Var2 = x41Var;
                long j2 = d;
                int i6 = i4;
                wc3VarArr[i6] = new wc3(j2, ak9Var, fi0Var, x41Var2, 0L, ak9Var.b());
                i4 = i6 + 1;
                go8Var2 = go8Var;
                d = j2;
                i3 = 0;
            } else if (w41Var.b) {
                ru4Var = new anb(((zrf) w41Var.c).v(ur4Var2), ur4Var2);
            } else {
                x41Var = null;
                ak9Var = ak9Var2;
                wc3VarArr = wc3VarArr2;
                x41 x41Var22 = x41Var;
                long j22 = d;
                int i62 = i4;
                wc3VarArr[i62] = new wc3(j22, ak9Var, fi0Var, x41Var22, 0L, ak9Var.b());
                i4 = i62 + 1;
                go8Var2 = go8Var;
                d = j22;
                i3 = 0;
            }
            ak9Var = ak9Var2;
            ur4Var = ur4Var2;
            wc3VarArr = wc3VarArr2;
            x41Var = new x41(ru4Var, i2, ur4Var);
            x41 x41Var222 = x41Var;
            long j222 = d;
            int i622 = i4;
            wc3VarArr[i622] = new wc3(j222, ak9Var, fi0Var, x41Var222, 0L, ak9Var.b());
            i4 = i622 + 1;
            go8Var2 = go8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ha) list.get(i)).c);
        }
        return arrayList;
    }

    public final wc3 b(int i) {
        wc3[] wc3VarArr = this.h;
        wc3 wc3Var = wc3VarArr[i];
        fi0 a0 = this.b.a0(wc3Var.b.b);
        if (a0 == null || a0.equals(wc3Var.c)) {
            return wc3Var;
        }
        wc3 wc3Var2 = new wc3(wc3Var.e, wc3Var.b, a0, wc3Var.a, wc3Var.f, wc3Var.d);
        wc3VarArr[i] = wc3Var2;
        return wc3Var2;
    }
}
