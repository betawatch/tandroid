// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yl8 implements nl8 {
    public final nl8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public yl8(nl8 nl8Var) {
        this.a = nl8Var;
    }

    @Override // nl8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // nl8
    public final void A0(int i, ww6 ww6Var) {
        V0();
        this.a.A0(i, ww6Var);
    }

    @Override // nl8
    public final dpf B() {
        V0();
        return this.a.B();
    }

    @Override // nl8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // nl8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // nl8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // nl8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // nl8
    public final void D0(ww6 ww6Var) {
        V0();
        this.a.D0(ww6Var);
    }

    @Override // nl8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // nl8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // nl8
    public final i10 F() {
        V0();
        return this.a.F();
    }

    @Override // nl8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // nl8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // nl8
    public final r8f G0() {
        V0();
        return this.a.G0();
    }

    @Override // nl8
    public final qg3 H() {
        V0();
        return this.a.H();
    }

    @Override // nl8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // nl8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // nl8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // nl8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // nl8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // nl8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // nl8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // nl8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // nl8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // nl8
    public final void M(r8f r8fVar) {
        V0();
        this.a.M(r8fVar);
    }

    @Override // nl8
    public final ex6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // nl8
    public final boolean N() {
        return this.a.N();
    }

    @Override // nl8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // nl8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // nl8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // nl8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // nl8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // nl8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final ml8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        a7i.q(l0 >= 0);
        int A = m02 ? A() : 0;
        a7i.q(A >= 0);
        if (m02) {
            zye y0 = y0();
            if (!y0.p()) {
                a7i.q(l0 < y0.o());
                yye m = y0.m(l0, new yye(), 0L);
                a7i.q(A == pjf.j(A, m.m, m.n));
            }
        }
        ww6 u = m0 ? u() : null;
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
        return new ml8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // nl8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final vda R0() {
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
        ml8 Q0 = Q0();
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
        return new vda(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // nl8
    public final void S() {
        V0();
        this.a.S();
    }

    public final ww6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // nl8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final zye T0() {
        return m0(17) ? y0() : S0() != null ? new xl8(this) : zye.a;
    }

    @Override // nl8
    public final n74 U() {
        V0();
        return this.a.U();
    }

    public final ex6 U0() {
        return m0(18) ? M0() : ex6.M;
    }

    @Override // nl8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        a7i.q(Looper.myLooper() == this.a.B0());
    }

    @Override // nl8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // nl8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // nl8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // nl8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // nl8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // nl8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // nl8
    public final void b(xk8 xk8Var) {
        V0();
        this.a.b(xk8Var);
    }

    @Override // nl8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // nl8
    public final void c(float f) {
        V0();
        this.a.c(f);
    }

    @Override // nl8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // nl8
    public final boolean d() {
        V0();
        return this.a.d();
    }

    @Override // nl8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // nl8
    public final void e() {
        V0();
        this.a.e();
    }

    @Override // nl8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // nl8
    public final void f(long j) {
        V0();
        this.a.f(j);
    }

    @Override // nl8
    public final t8f f0() {
        V0();
        return this.a.f0();
    }

    @Override // nl8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // nl8
    public final ex6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // nl8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // nl8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // nl8
    public final w43 h0() {
        V0();
        return this.a.h0();
    }

    @Override // nl8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // nl8
    public final void i0(i10 i10Var, boolean z) {
        this.a.i0(i10Var, z);
    }

    @Override // nl8
    public final xk8 j() {
        V0();
        return this.a.j();
    }

    @Override // nl8
    public final void j0(ex6 ex6Var) {
        V0();
        this.a.j0(ex6Var);
    }

    @Override // nl8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // nl8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // nl8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // nl8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // nl8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // nl8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // nl8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // nl8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // nl8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // nl8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // nl8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // nl8
    public final void p0(ll8 ll8Var) {
        V0();
        synchronized (this.b) {
            ll8 ll8Var2 = (ll8) this.b.remove(ll8Var);
            nl8 nl8Var = this.a;
            if (ll8Var2 != null) {
                ll8Var = ll8Var2;
            }
            nl8Var.p0(ll8Var);
        }
    }

    @Override // nl8
    public final jl8 q() {
        V0();
        return this.a.q();
    }

    @Override // nl8
    public final void q0(ww6 ww6Var) {
        V0();
        this.a.q0(ww6Var);
    }

    @Override // nl8
    public final void r(ww6 ww6Var, long j) {
        V0();
        this.a.r(ww6Var, j);
    }

    @Override // nl8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // nl8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // nl8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // nl8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // nl8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // nl8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // nl8
    public final ww6 u() {
        V0();
        return this.a.u();
    }

    @Override // nl8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // nl8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // nl8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // nl8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // nl8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // nl8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // nl8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // nl8
    public final void y(ll8 ll8Var) {
        V0();
        synchronized (this.b) {
            br4 br4Var = (br4) this.b.get(ll8Var);
            if (br4Var == null) {
                br4Var = new br4(this, ll8Var);
            }
            this.a.y(br4Var);
            this.b.put(ll8Var, br4Var);
        }
    }

    @Override // nl8
    public final zye y0() {
        V0();
        return this.a.y0();
    }

    @Override // nl8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // nl8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
