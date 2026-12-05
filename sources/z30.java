// default package

import android.os.Handler;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class z30 implements om8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // om8
    public final void A(int i, pm8 pm8Var, pm8 pm8Var2) {
        byte b = this.a;
    }

    @Override // om8
    public final void B(vx6 vx6Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void C(vx6 vx6Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void D(nzb nzbVar, int i) {
        byte b = this.a;
    }

    @Override // om8
    public final void E(f84 f84Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void F(f84 f84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f40) obj).g(f84Var);
                break;
            case 1:
                yv9 yv9Var = (yv9) obj;
                yv9Var.m.b("preview player error: code=" + f84Var.a);
                yv9Var.h(f84Var);
                break;
            case 2:
                ef4.e("[RtmpStream] player error", f84Var);
                jy9 jy9Var = (jy9) obj;
                jy9Var.j.clear();
                t84 t84Var = jy9Var.f;
                if (t84Var != null) {
                    t84Var.t();
                    jy9Var.f.a();
                    break;
                }
                break;
        }
    }

    @Override // om8
    public final void G(yf9 yf9Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void H(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            default:
                bnc bncVar = (bnc) this.b;
                if (!bncVar.I && i == 3) {
                    bncVar.I = true;
                    if (bncVar.H && bncVar.J) {
                        bncVar.g0();
                        break;
                    }
                }
                break;
        }
    }

    @Override // om8
    public final void J(bm8 bm8Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void K(mm8 mm8Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void L(lk7 lk7Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void M(int i, int i2) {
        byte b = this.a;
    }

    @Override // om8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f40 f40Var = (f40) obj;
                w30 w30Var = f40Var.E;
                Handler handler = f40Var.i;
                if (f40Var.u != z) {
                    f40Var.u = z;
                    handler.removeCallbacks(w30Var);
                    if (z) {
                        handler.post(w30Var);
                    }
                    f40Var.f.getClass();
                    f40Var.m();
                    break;
                }
                break;
            case 1:
                yv9 yv9Var = (yv9) obj;
                if (yv9Var.b0 == 5) {
                    yv9Var.z(z);
                    break;
                }
                break;
        }
    }

    @Override // om8
    public final void b(ync yncVar) {
        int i;
        int i2;
        switch (this.a) {
            case 2:
                iy9 iy9Var = ((jy9) this.b).g;
                if (iy9Var != null && (i = yncVar.a) > 0 && (i2 = yncVar.b) > 0) {
                    iy9Var.a(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // om8
    public final void c(int i) {
        byte b = this.a;
    }

    @Override // om8
    public final void d(nm8 nm8Var) {
        switch (this.a) {
            case 3:
                oa0 oa0Var = (oa0) this.b;
                ((elb) oa0Var.g).a();
                ((flb) oa0Var.h).a();
                ((glb) oa0Var.i).a();
                ((hlb) oa0Var.j).a();
                break;
        }
    }

    @Override // om8
    public final void e(int i) {
        byte b = this.a;
    }

    @Override // om8
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override // om8
    public final void g(int i) {
        byte b = this.a;
    }

    @Override // om8
    public final void h(int i) {
        byte b = this.a;
    }

    @Override // om8
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override // om8
    public final void l(o00 o00Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void m(o9c o9cVar) {
        byte b = this.a;
    }

    @Override // om8
    public final void o(boolean z) {
        byte b = this.a;
    }

    @Override // om8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                yv9 yv9Var = (yv9) this.b;
                if (yv9Var.b0 == 5) {
                    ((r) yv9Var.d.b).o();
                    break;
                }
                break;
        }
    }

    @Override // om8
    public final void p(int i, boolean z) {
        byte b = this.a;
    }

    @Override // om8
    public final void q(float f) {
        byte b = this.a;
    }

    @Override // om8
    public final void r(int i, nx6 nx6Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void t(int i) {
        t84 t84Var;
        t84 t84Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f40 f40Var = (f40) obj;
                if (i == 4 && f40Var.G == 5 && (t84Var = f40Var.A) != null) {
                    t84Var.k1(f40Var.r);
                    f40Var.A.V(false);
                    break;
                }
                break;
            case 1:
                yv9 yv9Var = (yv9) obj;
                yv9Var.m.b("preview playback state=" + i);
                if (yv9Var.b0 == 5 && i == 4 && (t84Var2 = yv9Var.X) != null) {
                    t84Var2.k1(yv9Var.L);
                    yv9Var.X.V(true);
                    break;
                }
                break;
            case 2:
                jy9 jy9Var = (jy9) obj;
                jy9Var.l = i == 4;
                if (jy9Var.f != null) {
                    StringBuilder sb = new StringBuilder("player state ");
                    sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? String.valueOf(i) : "ended" : "ready" : "buffering" : "idle");
                    sb.append(" at item ");
                    sb.append(jy9Var.f.l0());
                    sb.append("/");
                    sb.append(jy9Var.j.size());
                    sb.append(" +");
                    sb.append(jy9Var.f.k());
                    sb.append(" ms");
                    jy9Var.a(sb.toString());
                    break;
                }
                break;
        }
    }

    @Override // om8
    public final void v(boolean z) {
        byte b = this.a;
    }

    @Override // om8
    public final void x(m63 m63Var) {
        byte b = this.a;
    }

    @Override // om8
    public final void z(r9c r9cVar) {
        byte b = this.a;
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void E1() {
    }

    private final void A0(vx6 vx6Var) {
    }

    private final void B0(vx6 vx6Var) {
    }

    private final void C0(vx6 vx6Var) {
    }

    private final void D0(vx6 vx6Var) {
    }

    private final void E0(vx6 vx6Var) {
    }

    private final void F0(lk7 lk7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(lk7 lk7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(lk7 lk7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(lk7 lk7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(lk7 lk7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N(int i) {
    }

    private final void N1(boolean z) {
    }

    private final void O(mm8 mm8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(bm8 bm8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(mm8 mm8Var) {
    }

    private final void Q0(bm8 bm8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(mm8 mm8Var) {
    }

    private final void R0(bm8 bm8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(mm8 mm8Var) {
    }

    private final void S0(bm8 bm8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(mm8 mm8Var) {
    }

    private final void T0(bm8 bm8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(m63 m63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(yf9 yf9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(m63 m63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(yf9 yf9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(m63 m63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(yf9 yf9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(o00 o00Var) {
    }

    private final void a0(m63 m63Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(yf9 yf9Var) {
    }

    private final void b1(f84 f84Var) {
    }

    private final void c0(m63 m63Var) {
    }

    private final void c1(f84 f84Var) {
    }

    private final void d0(yf9 yf9Var) {
    }

    private final void d1(f84 f84Var) {
    }

    private final void e0(nm8 nm8Var) {
    }

    private final void e1(f84 f84Var) {
    }

    private final void e2(o9c o9cVar) {
    }

    private final void f0(nm8 nm8Var) {
    }

    private final void f1(f84 f84Var) {
    }

    private final void f2(o9c o9cVar) {
    }

    private final void g0(nm8 nm8Var) {
    }

    private final void g1(f84 f84Var) {
    }

    private final void g2(o9c o9cVar) {
    }

    private final void h0(nm8 nm8Var) {
    }

    private final void h1(f84 f84Var) {
    }

    private final void h2(o9c o9cVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(o9c o9cVar) {
    }

    private final void j(o00 o00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(r9c r9cVar) {
    }

    private final void k(o00 o00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(r9c r9cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(r9c r9cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(vx6 vx6Var) {
    }

    private final void m2(r9c r9cVar) {
    }

    private final void n(o00 o00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(vx6 vx6Var) {
    }

    private final void n2(r9c r9cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(vx6 vx6Var) {
    }

    private final void o2(ync yncVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(vx6 vx6Var) {
    }

    private final void p2(ync yncVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(vx6 vx6Var) {
    }

    private final void q2(ync yncVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(ync yncVar) {
    }

    private final void s(o00 o00Var) {
    }

    private final void s0(boolean z) {
    }

    private final void s2(float f) {
    }

    private final void t0(boolean z) {
    }

    private final void t1(int i) {
    }

    private final void t2(float f) {
    }

    private final void u(int i) {
    }

    private final void u0(boolean z) {
    }

    private final void u2(float f) {
    }

    private final void v1(int i) {
    }

    private final void v2(float f) {
    }

    private final void w(int i) {
    }

    private final void w2(float f) {
    }

    private final void x1(int i) {
    }

    private final void y(int i) {
    }

    private final void z1(int i) {
    }

    private final void K0(int i, boolean z) {
    }

    private final void L0(int i, boolean z) {
    }

    private final void M0(int i, boolean z) {
    }

    private final void N0(int i, boolean z) {
    }

    private final void O0(int i, boolean z) {
    }

    private final void U1(int i, int i2) {
    }

    private final void V1(int i, int i2) {
    }

    private final void W1(int i, int i2) {
    }

    private final void X1(int i, int i2) {
    }

    private final void Y1(int i, int i2) {
    }

    private final void Z1(nzb nzbVar, int i) {
    }

    private final void a2(nzb nzbVar, int i) {
    }

    private final void b2(nzb nzbVar, int i) {
    }

    private final void c2(nzb nzbVar, int i) {
    }

    private final void d2(nzb nzbVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, nx6 nx6Var) {
    }

    private final void w0(int i, nx6 nx6Var) {
    }

    private final void x0(int i, nx6 nx6Var) {
    }

    private final void y0(int i, nx6 nx6Var) {
    }

    private final void z0(int i, nx6 nx6Var) {
    }

    private final void A1(int i, pm8 pm8Var, pm8 pm8Var2) {
    }

    private final void s1(int i, pm8 pm8Var, pm8 pm8Var2) {
    }

    private final void u1(int i, pm8 pm8Var, pm8 pm8Var2) {
    }

    private final void w1(int i, pm8 pm8Var, pm8 pm8Var2) {
    }

    private final void y1(int i, pm8 pm8Var, pm8 pm8Var2) {
    }
}
