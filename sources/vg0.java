// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class vg0 implements ni8 {
    public boolean E;
    public boolean F;
    public z07 H;
    public ud3 J;
    public final byte b;
    public yc9 d;
    public int e;
    public ki8 f;
    public ljb h;
    public byte n;
    public jv9 r;
    public ip4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final vn4 c = new vn4((byte) 1, false);
    public long y = Long.MIN_VALUE;
    public qub G = qub.a;
    public long I = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public vg0(int i) {
        this.b = i;
    }

    public final int A(vn4 vn4Var, ba3 ba3Var, int i) {
        boolean z = (i & 1) != 0;
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        int i2 = jv9Var.i(vn4Var, ba3Var, i);
        if (i2 == -4) {
            if (ba3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                return this.E ? -4 : -3;
            }
            long j = ba3Var.e + this.w;
            ba3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return i2;
            }
        } else if (i2 == -5) {
            ip4 ip4Var = (ip4) vn4Var.c;
            ip4Var.getClass();
            long j2 = ip4Var.y;
            if (j2 != Long.MAX_VALUE) {
                hp4 a = ip4Var.a();
                a.x = j2 + this.w;
                vn4Var.c = new ip4(a);
            }
        }
        return i2;
    }

    public abstract void B(long j, long j2);

    public final void C(ip4[] ip4VarArr, jv9 jv9Var, long j, long j2, z07 z07Var) {
        yye.p(!this.E);
        this.r = jv9Var;
        this.H = z07Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = ip4VarArr;
        this.w = j2;
        y(ip4VarArr, j, j2, z07Var);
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
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        return jv9Var.o(j - this.w);
    }

    public int G(ip4 ip4Var) {
        return "application/x-camera-motion".equals(ip4Var.t) ? uv6.a(4, 0, 0, 0) : uv6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        z07 z07Var;
        if (this.G.p() || (z07Var = this.H) == null) {
            this.I = -9223372036854775807L;
            return;
        }
        int b = this.G.b(z07Var.a);
        if (b == -1) {
            this.I = -9223372036854775807L;
            return;
        }
        this.I = this.G.f(b, new nub(), false).d;
        int i = z07Var.b;
        if (i != -1) {
            this.I = da.c.a(i).e[z07Var.c];
            return;
        }
        int i2 = z07Var.e;
        if (i2 != -1) {
            da.c.a(i2).getClass();
            this.I = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n64 e(Throwable th, ip4 ip4Var, boolean z, int i) {
        int i2;
        if (ip4Var != null && !this.F) {
            this.F = true;
            try {
                i2 = G(ip4Var) & 7;
            } catch (n64 unused) {
            } finally {
                this.F = false;
            }
            return new n64(1, th, i, l(), this.e, ip4Var, ip4Var != null ? 4 : i2, this.H, z);
        }
        i2 = 4;
        return new n64(1, th, i, l(), this.e, ip4Var, ip4Var != null ? 4 : i2, this.H, z);
    }

    public long j(long j, long j2) {
        if (this.n == 1) {
            return (o() || n()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public mn6 k() {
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
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        return jv9Var.k();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        ud3 ud3Var;
        synchronized (this.a) {
            ud3Var = this.J;
        }
        if (ud3Var != null) {
            ud3Var.g.getClass();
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

    @Override // ni8
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
    }
}
