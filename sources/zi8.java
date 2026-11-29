// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zi8 implements oi8 {
    public final oi8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public zi8(oi8 oi8Var) {
        this.a = oi8Var;
    }

    @Override // oi8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // oi8
    public final void A0(int i, dv6 dv6Var) {
        V0();
        this.a.A0(i, dv6Var);
    }

    @Override // oi8
    public final ijc B() {
        V0();
        return this.a.B();
    }

    @Override // oi8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // oi8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // oi8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // oi8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // oi8
    public final void D0(dv6 dv6Var) {
        V0();
        this.a.D0(dv6Var);
    }

    @Override // oi8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // oi8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // oi8
    public final o00 F() {
        V0();
        return this.a.F();
    }

    @Override // oi8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // oi8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // oi8
    public final d5c G0() {
        V0();
        return this.a.G0();
    }

    @Override // oi8
    public final fg3 H() {
        V0();
        return this.a.H();
    }

    @Override // oi8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // oi8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // oi8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // oi8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // oi8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // oi8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // oi8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // oi8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // oi8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // oi8
    public final void M(d5c d5cVar) {
        V0();
        this.a.M(d5cVar);
    }

    @Override // oi8
    public final lv6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // oi8
    public final boolean N() {
        return this.a.N();
    }

    @Override // oi8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // oi8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // oi8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // oi8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // oi8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // oi8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final ni8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        kze.p(l0 >= 0);
        int A = m02 ? A() : 0;
        kze.p(A >= 0);
        if (m02) {
            cvb y0 = y0();
            if (!y0.p()) {
                kze.p(l0 < y0.o());
                bvb m = y0.m(l0, new bvb(), 0L);
                kze.p(A == ifc.i(A, m.m, m.n));
            }
        }
        dv6 u = m0 ? u() : null;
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
        return new ni8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // oi8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final wca R0() {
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
        ni8 Q0 = Q0();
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
        return new wca(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // oi8
    public final void S() {
        V0();
        this.a.S();
    }

    public final dv6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // oi8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final cvb T0() {
        return m0(17) ? y0() : S0() != null ? new yi8(this) : cvb.a;
    }

    @Override // oi8
    public final i74 U() {
        V0();
        return this.a.U();
    }

    public final lv6 U0() {
        return m0(18) ? M0() : lv6.M;
    }

    @Override // oi8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        kze.p(Looper.myLooper() == this.a.B0());
    }

    @Override // oi8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // oi8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // oi8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // oi8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // oi8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // oi8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // oi8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // oi8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // oi8
    public final void c(zh8 zh8Var) {
        V0();
        this.a.c(zh8Var);
    }

    @Override // oi8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // oi8
    public final void d(float f) {
        V0();
        this.a.d(f);
    }

    @Override // oi8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // oi8
    public final boolean e() {
        V0();
        return this.a.e();
    }

    @Override // oi8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // oi8
    public final zh8 f() {
        V0();
        return this.a.f();
    }

    @Override // oi8
    public final g5c f0() {
        V0();
        return this.a.f0();
    }

    @Override // oi8
    public final void g(long j) {
        V0();
        this.a.g(j);
    }

    @Override // oi8
    public final lv6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // oi8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // oi8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // oi8
    public final u53 h0() {
        V0();
        return this.a.h0();
    }

    @Override // oi8
    public final boolean i() {
        V0();
        return this.a.i();
    }

    @Override // oi8
    public final void i0(o00 o00Var, boolean z) {
        this.a.i0(o00Var, z);
    }

    @Override // oi8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // oi8
    public final void j0(lv6 lv6Var) {
        V0();
        this.a.j0(lv6Var);
    }

    @Override // oi8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // oi8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // oi8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // oi8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // oi8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // oi8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // oi8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // oi8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // oi8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // oi8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // oi8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // oi8
    public final void p0(mi8 mi8Var) {
        V0();
        synchronized (this.b) {
            mi8 mi8Var2 = (mi8) this.b.remove(mi8Var);
            oi8 oi8Var = this.a;
            if (mi8Var2 != null) {
                mi8Var = mi8Var2;
            }
            oi8Var.p0(mi8Var);
        }
    }

    @Override // oi8
    public final ki8 q() {
        V0();
        return this.a.q();
    }

    @Override // oi8
    public final void q0(dv6 dv6Var) {
        V0();
        this.a.q0(dv6Var);
    }

    @Override // oi8
    public final void r(dv6 dv6Var, long j) {
        V0();
        this.a.r(dv6Var, j);
    }

    @Override // oi8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // oi8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // oi8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // oi8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // oi8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // oi8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // oi8
    public final dv6 u() {
        V0();
        return this.a.u();
    }

    @Override // oi8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // oi8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // oi8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // oi8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // oi8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // oi8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // oi8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // oi8
    public final void y(mi8 mi8Var) {
        V0();
        synchronized (this.b) {
            yp4 yp4Var = (yp4) this.b.get(mi8Var);
            if (yp4Var == null) {
                yp4Var = new yp4(this, mi8Var);
            }
            this.a.y(yp4Var);
            this.b.put(mi8Var, yp4Var);
        }
    }

    @Override // oi8
    public final cvb y0() {
        V0();
        return this.a.y0();
    }

    @Override // oi8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // oi8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
