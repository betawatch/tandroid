// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yj8 implements nj8 {
    public final nj8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public yj8(nj8 nj8Var) {
        this.a = nj8Var;
    }

    @Override // nj8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // nj8
    public final void A0(int i, lv6 lv6Var) {
        V0();
        this.a.A0(i, lv6Var);
    }

    @Override // nj8
    public final fkc B() {
        V0();
        return this.a.B();
    }

    @Override // nj8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // nj8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // nj8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // nj8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // nj8
    public final void D0(lv6 lv6Var) {
        V0();
        this.a.D0(lv6Var);
    }

    @Override // nj8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // nj8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // nj8
    public final nz F() {
        V0();
        return this.a.F();
    }

    @Override // nj8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // nj8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // nj8
    public final a6c G0() {
        V0();
        return this.a.G0();
    }

    @Override // nj8
    public final jf3 H() {
        V0();
        return this.a.H();
    }

    @Override // nj8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // nj8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // nj8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // nj8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // nj8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // nj8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // nj8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // nj8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // nj8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // nj8
    public final void M(a6c a6cVar) {
        V0();
        this.a.M(a6cVar);
    }

    @Override // nj8
    public final tv6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // nj8
    public final boolean N() {
        return this.a.N();
    }

    @Override // nj8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // nj8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // nj8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // nj8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // nj8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // nj8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final mj8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        u0f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        u0f.p(A >= 0);
        if (m02) {
            xvb y0 = y0();
            if (!y0.p()) {
                u0f.p(l0 < y0.o());
                wvb m = y0.m(l0, new wvb(), 0L);
                u0f.p(A == egc.i(A, m.m, m.n));
            }
        }
        lv6 u = m0 ? u() : null;
        if (m0) {
            long k = k();
            long Y = Y();
            int k0 = k0();
            i2 = L();
            j = k;
            j2 = Y;
            i = k0;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new mj8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // nj8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final wda R0() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        boolean z;
        long j5;
        long j6;
        long j7;
        boolean m0 = m0(16);
        mj8 Q0 = Q0();
        boolean z2 = m0 && m();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m0) {
            long duration = getDuration();
            long b0 = b0();
            int w = w();
            j3 = o();
            j = n();
            j2 = z();
            j4 = H0();
            i = w;
            z = z2;
            j5 = elapsedRealtime;
            j6 = duration;
            j7 = b0;
        } else {
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = 0;
            j4 = 0;
            i = 0;
            z = z2;
            j5 = elapsedRealtime;
            j6 = -9223372036854775807L;
            j7 = 0;
        }
        return new wda(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // nj8
    public final void S() {
        V0();
        this.a.S();
    }

    public final lv6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // nj8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final xvb T0() {
        return m0(17) ? y0() : S0() != null ? new xj8(this) : xvb.a;
    }

    @Override // nj8
    public final p64 U() {
        V0();
        return this.a.U();
    }

    public final tv6 U0() {
        return m0(18) ? M0() : tv6.M;
    }

    @Override // nj8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        u0f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // nj8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // nj8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // nj8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // nj8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // nj8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // nj8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // nj8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // nj8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // nj8
    public final void c(yi8 yi8Var) {
        V0();
        this.a.c(yi8Var);
    }

    @Override // nj8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // nj8
    public final void d(float f) {
        V0();
        this.a.d(f);
    }

    @Override // nj8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // nj8
    public final boolean e() {
        V0();
        return this.a.e();
    }

    @Override // nj8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // nj8
    public final yi8 f() {
        V0();
        return this.a.f();
    }

    @Override // nj8
    public final d6c f0() {
        V0();
        return this.a.f0();
    }

    @Override // nj8
    public final void g(long j) {
        V0();
        this.a.g(j);
    }

    @Override // nj8
    public final tv6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // nj8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // nj8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // nj8
    public final y43 h0() {
        V0();
        return this.a.h0();
    }

    @Override // nj8
    public final boolean i() {
        V0();
        return this.a.i();
    }

    @Override // nj8
    public final void i0(nz nzVar, boolean z) {
        this.a.i0(nzVar, z);
    }

    @Override // nj8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // nj8
    public final void j0(tv6 tv6Var) {
        V0();
        this.a.j0(tv6Var);
    }

    @Override // nj8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // nj8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // nj8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // nj8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // nj8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // nj8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // nj8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // nj8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // nj8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // nj8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // nj8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // nj8
    public final void p0(lj8 lj8Var) {
        V0();
        synchronized (this.b) {
            lj8 lj8Var2 = (lj8) this.b.remove(lj8Var);
            nj8 nj8Var = this.a;
            if (lj8Var2 != null) {
                lj8Var = lj8Var2;
            }
            nj8Var.p0(lj8Var);
        }
    }

    @Override // nj8
    public final jj8 q() {
        V0();
        return this.a.q();
    }

    @Override // nj8
    public final void q0(lv6 lv6Var) {
        V0();
        this.a.q0(lv6Var);
    }

    @Override // nj8
    public final void r(lv6 lv6Var, long j) {
        V0();
        this.a.r(lv6Var, j);
    }

    @Override // nj8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // nj8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // nj8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // nj8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // nj8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // nj8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // nj8
    public final lv6 u() {
        V0();
        return this.a.u();
    }

    @Override // nj8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // nj8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // nj8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // nj8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // nj8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // nj8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // nj8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // nj8
    public final void y(lj8 lj8Var) {
        V0();
        synchronized (this.b) {
            yp4 yp4Var = (yp4) this.b.get(lj8Var);
            if (yp4Var == null) {
                yp4Var = new yp4(this, lj8Var);
            }
            this.a.y(yp4Var);
            this.b.put(lj8Var, yp4Var);
        }
    }

    @Override // nj8
    public final xvb y0() {
        V0();
        return this.a.y0();
    }

    @Override // nj8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // nj8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
