// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zk2 implements rz9 {
    public final rz9 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ al2 d;

    public zk2(al2 al2Var, rz9 rz9Var, boolean z) {
        this.d = al2Var;
        this.a = rz9Var;
        this.b = z;
    }

    @Override // rz9
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // rz9
    public final void g() {
        this.a.g();
    }

    @Override // rz9
    public final boolean i() {
        return !this.d.b() && this.a.i();
    }

    @Override // rz9
    public final int m(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override // rz9
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        al2 al2Var = this.d;
        if (al2Var.b()) {
            return -3;
        }
        if (this.c) {
            rb3Var.setFlags(4);
            return -4;
        }
        long s = al2Var.s();
        int p = this.a.p(nm4Var, rb3Var, i);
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
        mr4 mr4Var = (mr4) nm4Var.c;
        mr4Var.getClass();
        int i2 = mr4Var.S;
        int i3 = mr4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            lr4 a = mr4Var.a();
            a.Q = i3;
            a.R = i2;
            nm4Var.c = new mr4(a);
        }
        return -5;
    }
}
