// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class vg0 implements vj8 {
    public boolean E;
    public boolean F;
    public a27 H;
    public xd3 J;
    public final byte b;
    public fe9 d;
    public int e;
    public sj8 f;
    public skb h;
    public byte n;
    public rw9 r;
    public np4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final ao4 c = new ao4((byte) 1, false);
    public long y = Long.MIN_VALUE;
    public xvb G = xvb.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public vg0(int i) {
        this.b = i;
    }

    public final int A(ao4 ao4Var, ea3 ea3Var, int i) {
        boolean z = (i & 1) != 0;
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        int h = rw9Var.h(ao4Var, ea3Var, i);
        if (h == -4) {
            if (ea3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = ea3Var.e + this.w;
            ea3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return h;
            }
        } else if (h == -5) {
            np4 np4Var = (np4) ao4Var.c;
            np4Var.getClass();
            long j2 = np4Var.y;
            if (j2 != Long.MAX_VALUE) {
                mp4 a = np4Var.a();
                a.x = j2 + this.w;
                ao4Var.c = new np4(a);
            }
        }
        return h;
    }

    public abstract void B(long j, long j2);

    public final void C(np4[] np4VarArr, rw9 rw9Var, long j, long j2, a27 a27Var) {
        u0f.p(!this.E);
        this.r = rw9Var;
        this.H = a27Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = np4VarArr;
        this.w = j2;
        y(np4VarArr, j, j2, a27Var);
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
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        return rw9Var.n(j - this.w);
    }

    public int G(np4 np4Var) {
        return "application/x-camera-motion".equals(np4Var.t) ? uv6.a(4, 0, 0, 0) : uv6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        a27 a27Var;
        if (this.G.p() || (a27Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(a27Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new uvb(), false).d;
        int i = a27Var.b;
        if (i != -1) {
            this.I = ea.c.a(i).e[a27Var.c];
            return;
        }
        int i2 = a27Var.e;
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
    public final p64 e(Throwable th, np4 np4Var, boolean z, int i) {
        int i2;
        if (np4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(np4Var) & 7;
            } catch (p64 unused) {
            } finally {
                this.F = false;
            }
            return new p64(1, th, i, l(), this.e, np4Var, np4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new p64(1, th, i, l(), this.e, np4Var, np4Var != null ? 4 : i2, this.H, z);
    }

    public long j(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public oo6 k() {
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
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        return rw9Var.j();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        xd3 xd3Var;
        synchronized (this.a) {
            xd3Var = this.J;
        }
        if (xd3Var != null) {
            xd3Var.g.getClass();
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

    @Override // vj8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
    }
}
