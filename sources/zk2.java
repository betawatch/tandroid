// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zk2 implements jy9 {
    public final jy9 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ al2 d;

    public zk2(al2 al2Var, jy9 jy9Var, boolean z) {
        this.d = al2Var;
        this.a = jy9Var;
        this.b = z;
    }

    @Override // jy9
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // jy9
    public final void g() {
        this.a.g();
    }

    @Override // jy9
    public final boolean i() {
        return !this.d.b() && this.a.i();
    }

    @Override // jy9
    public final int m(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override // jy9
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        al2 al2Var = this.d;
        if (al2Var.b()) {
            return -3;
        }
        if (this.c) {
            rb3Var.setFlags(4);
            return -4;
        }
        long s = al2Var.s();
        int p = this.a.p(dm4Var, rb3Var, i);
        if (al2Var.h != -9223372036854775807L && p != -3) {
            al2Var.h = -9223372036854775807L;
        }
        if (p != -5) {
            long j = al2Var.r;
            if (j == Long.MIN_VALUE || ((p != -4 || rb3Var.e < j) && !(p == -3 && s == Long.MIN_VALUE && !rb3Var.d))) {
                return p;
            }
            rb3Var.clear();
            rb3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = al2Var.n;
        long j3 = al2Var.r;
        cr4 cr4Var = (cr4) dm4Var.c;
        cr4Var.getClass();
        int i2 = cr4Var.S;
        int i3 = cr4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            br4 a = cr4Var.a();
            a.Q = i3;
            a.R = i2;
            dm4Var.c = new cr4(a);
        }
        return -5;
    }
}
