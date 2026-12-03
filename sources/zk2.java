// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zk2 implements ky9 {
    public final ky9 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ al2 d;

    public zk2(al2 al2Var, ky9 ky9Var, boolean z) {
        this.d = al2Var;
        this.a = ky9Var;
        this.b = z;
    }

    @Override // ky9
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // ky9
    public final void g() {
        this.a.g();
    }

    @Override // ky9
    public final boolean i() {
        return !this.d.b() && this.a.i();
    }

    @Override // ky9
    public final int m(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override // ky9
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        al2 al2Var = this.d;
        if (al2Var.b()) {
            return -3;
        }
        if (this.c) {
            rb3Var.setFlags(4);
            return -4;
        }
        long s = al2Var.s();
        int p = this.a.p(em4Var, rb3Var, i);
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
        dr4 dr4Var = (dr4) em4Var.c;
        dr4Var.getClass();
        int i2 = dr4Var.S;
        int i3 = dr4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            cr4 a = dr4Var.a();
            a.Q = i3;
            a.R = i2;
            em4Var.c = new dr4(a);
        }
        return -5;
    }
}
