// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class vh0 implements wi8 {
    public boolean E;
    public boolean F;
    public s17 H;
    public ue3 J;
    public final byte b;
    public id9 d;
    public int e;
    public ti8 f;
    public vjb h;
    public byte n;
    public tv9 r;
    public np4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final pk4 c = new pk4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public cvb G = cvb.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public vh0(int i) {
        this.b = i;
    }

    public final int A(pk4 pk4Var, ab3 ab3Var, int i) {
        boolean z = (i & 1) != 0;
        tv9 tv9Var = this.r;
        tv9Var.getClass();
        int p = tv9Var.p(pk4Var, ab3Var, i);
        if (p == -4) {
            if (ab3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = ab3Var.e + this.w;
            ab3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            np4 np4Var = (np4) pk4Var.c;
            np4Var.getClass();
            long j2 = np4Var.y;
            if (j2 != Long.MAX_VALUE) {
                mp4 a = np4Var.a();
                a.x = j2 + this.w;
                pk4Var.c = new np4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(np4[] np4VarArr, tv9 tv9Var, long j, long j2, s17 s17Var) {
        kze.p(!this.E);
        this.r = tv9Var;
        this.H = s17Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = np4VarArr;
        this.w = j2;
        y(np4VarArr, j, j2, s17Var);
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
        tv9 tv9Var = this.r;
        tv9Var.getClass();
        return tv9Var.m(j - this.w);
    }

    public int G(np4 np4Var) {
        return "application/x-camera-motion".equals(np4Var.t) ? ow6.a(4, 0, 0, 0) : ow6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        s17 s17Var;
        if (this.G.p() || (s17Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(s17Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new zub(), false).d;
        int i = s17Var.b;
        if (i != -1) {
            this.I = ea.c.a(i).e[s17Var.c];
            return;
        }
        int i2 = s17Var.e;
        if (i2 != -1) {
            ea.c.a(i2).getClass();
            this.I = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i74 e(Throwable th, np4 np4Var, boolean z, int i) {
        int i2;
        if (np4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(np4Var) & 7;
            } catch (i74 unused) {
            } finally {
                this.F = false;
            }
            return new i74(1, th, i, l(), this.e, np4Var, np4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new i74(1, th, i, l(), this.e, np4Var, np4Var != null ? 4 : i2, this.H, z);
    }

    public long j(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public fo6 k() {
        return null;
    }

    public String l() {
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
        tv9 tv9Var = this.r;
        tv9Var.getClass();
        return tv9Var.i();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        ue3 ue3Var;
        synchronized (this.a) {
            ue3Var = this.J;
        }
        if (ue3Var != null) {
            ue3Var.g.getClass();
        }
    }

    public void i() {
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

    @Override // wi8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
    }
}
