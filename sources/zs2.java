// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zs2 implements uda {
    public final se9 a;
    public long b;

    public zs2(List list, List list2) {
        fs5 p = is5.p();
        v2f.f(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            p.c(new ys2((uda) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override // uda
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                break;
            }
            long e = ((ys2) se9Var.get(i)).a.e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // uda
    public final boolean f() {
        int i = 0;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                return false;
            }
            if (((ys2) se9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // uda
    public final boolean r(we6 we6Var) {
        boolean z;
        boolean z2 = false;
        do {
            long e = e();
            if (e == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                se9 se9Var = this.a;
                if (i >= se9Var.d) {
                    break;
                }
                long e2 = ((ys2) se9Var.get(i)).a.e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= we6Var.a;
                if (e2 == e || z3) {
                    z |= ((ys2) se9Var.get(i)).a.r(we6Var);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // uda
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                break;
            }
            ys2 ys2Var = (ys2) se9Var.get(i);
            long s = ys2Var.a.s();
            is5 is5Var = ys2Var.b;
            if ((is5Var.contains(1) || is5Var.contains(2) || is5Var.contains(4)) && s != Long.MIN_VALUE) {
                j = Math.min(j, s);
            }
            if (s != Long.MIN_VALUE) {
                j2 = Math.min(j2, s);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.b = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.b;
        return j3 != -9223372036854775807L ? j3 : j2;
    }

    @Override // uda
    public final void u(long j) {
        int i = 0;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                return;
            }
            ((ys2) se9Var.get(i)).u(j);
            i++;
        }
    }
}
