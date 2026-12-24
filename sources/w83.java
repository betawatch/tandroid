// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w83 extends y4c {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final p83 l;
    public final p07 m;
    public final j07 n;

    public w83(long j, long j2, long j3, int i, long j4, long j5, long j6, p83 p83Var, p07 p07Var, j07 j07Var) {
        vaf.p(p83Var.d == (j07Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = p83Var;
        this.m = p07Var;
        this.n = j07Var;
    }

    @Override // y4c
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.h) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // y4c
    public final v4c f(int i, v4c v4cVar, boolean z) {
        String str;
        Integer num;
        vaf.j(i, h());
        p83 p83Var = this.l;
        if (z) {
            str = p83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = p83Var.d(i);
        long T = spc.T(p83Var.b(i).b - p83Var.b(0).b) - this.i;
        ha haVar = ha.c;
        v4cVar.h(str, num, 0, d, T, false);
        return v4cVar;
    }

    @Override // y4c
    public final int h() {
        return this.l.l.size();
    }

    @Override // y4c
    public final Object l(int i) {
        vaf.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override // y4c
    public final x4c m(int i, x4c x4cVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        z83 c;
        vaf.j(i, 1);
        p83 p83Var = this.l;
        boolean z3 = p83Var.d;
        long j4 = this.k;
        if (z3 && p83Var.e != -9223372036854775807L && p83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    x4cVar.b(x4c.p, this.m, p83Var, this.e, this.f, this.g, true, (p83Var.d || p83Var.e == j2 || p83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
                    return x4cVar;
                }
            }
            long j6 = this.i + j4;
            long d = p83Var.d(0);
            int i2 = 0;
            while (i2 < p83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = p83Var.d(i2);
            }
            ch8 b = p83Var.b(i2);
            List list = b.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    j3 = j5;
                    i3 = -1;
                    break;
                }
                j3 = j5;
                if (((ia) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j5 = j3;
            }
            if (i3 != -1 && (c = ((tm9) ((ia) b.c.get(i3)).c.get(0)).c()) != null && c.l2(d) != j3) {
                j4 = (c.a(c.K0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        x4cVar.b(x4c.p, this.m, p83Var, this.e, this.f, this.g, true, (p83Var.d || p83Var.e == j2 || p83Var.b != j2) ? z2 : z, this.n, j4, this.j, 0, h() - 1, this.i);
        return x4cVar;
    }
}
