// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yh0 implements fn8 {
    public boolean E;
    public boolean F;
    public j47 H;
    public rf3 J;
    public final byte b;
    public qh9 d;
    public int e;
    public cn8 f;
    public mob h;
    public byte n;
    public c0a r;
    public or4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final xp4 c = new xp4((byte) 2);
    public long y = Long.MIN_VALUE;
    public uzb G = uzb.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public yh0(int i) {
        this.b = i;
    }

    public final int A(xp4 xp4Var, wb3 wb3Var, int i) {
        boolean z = (i & 1) != 0;
        c0a c0aVar = this.r;
        c0aVar.getClass();
        int q = c0aVar.q(xp4Var, wb3Var, i);
        if (q == -4) {
            if (wb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = wb3Var.e + this.w;
            wb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return q;
            }
        } else if (q == -5) {
            or4 or4Var = (or4) xp4Var.c;
            or4Var.getClass();
            long j2 = or4Var.y;
            if (j2 != Long.MAX_VALUE) {
                nr4 a = or4Var.a();
                a.x = j2 + this.w;
                xp4Var.c = new or4(a);
            }
        }
        return q;
    }

    public abstract void B(long j, long j2);

    public final void C(or4[] or4VarArr, c0a c0aVar, long j, long j2, j47 j47Var) {
        u4f.p(!this.E);
        this.r = c0aVar;
        this.H = j47Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = or4VarArr;
        this.w = j2;
        y(or4VarArr, j, j2, j47Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.E = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            z2 = F(j) != 0;
        }
        s(j, z, z2);
    }

    public final int F(long j) {
        c0a c0aVar = this.r;
        c0aVar.getClass();
        return c0aVar.m(j - this.w);
    }

    public int G(or4 or4Var) {
        return "application/x-camera-motion".equals(or4Var.t) ? ez6.a(4, 0, 0, 0) : ez6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        j47 j47Var;
        if (this.G.p() || (j47Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(j47Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new rzb(), false).d;
        int i = j47Var.b;
        if (i != -1) {
            this.I = ga.c.a(i).e[j47Var.c];
            return;
        }
        int i2 = j47Var.e;
        if (i2 != -1) {
            ga.c.a(i2).getClass();
            this.I = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j84 e(Throwable th, or4 or4Var, boolean z, int i) {
        int i2;
        if (or4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(or4Var) & 7;
            } catch (j84 unused) {
            } finally {
                this.F = false;
            }
            return new j84(1, th, i, i(), this.e, or4Var, or4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new j84(1, th, i, i(), this.e, or4Var, or4Var != null ? 4 : i2, this.H, z);
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public yq6 h() {
        return null;
    }

    public String i() {
        return "CameraMotionRenderer";
    }

    public final boolean m() {
        return this.y == Long.MIN_VALUE;
    }

    public boolean n() {
        return m();
    }

    public boolean o() {
        return true;
    }

    public final boolean p() {
        if (m()) {
            return this.E;
        }
        c0a c0aVar = this.r;
        c0aVar.getClass();
        return c0aVar.i();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        rf3 rf3Var;
        synchronized (this.a) {
            rf3Var = this.J;
        }
        if (rf3Var != null) {
            rf3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void t() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x() {
    }

    public void z() {
    }

    public void E(float f, float f2) {
    }

    @Override // fn8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
    }
}
