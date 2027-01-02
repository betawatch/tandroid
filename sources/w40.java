// default package

import android.os.Handler;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w40 implements ri8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ri8
    public final void A(int i, si8 si8Var, si8 si8Var2) {
        byte b = this.a;
    }

    @Override // ri8
    public final void B(xu6 xu6Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void C(xu6 xu6Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void D(dze dzeVar, int i) {
        byte b = this.a;
    }

    @Override // ri8
    public final void E(v54 v54Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void F(v54 v54Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d50) obj).h(v54Var);
                break;
            case 1:
                bp9 bp9Var = (bp9) obj;
                bp9Var.o.b("preview player error: code=" + v54Var.a);
                if (bp9Var.l0 == 5) {
                    bp9Var.B();
                    bp9Var.d.getClass();
                    bp9Var.v();
                    break;
                } else {
                    bp9Var.l(v54Var);
                    break;
                }
            case 2:
                xc4.e("[RtmpStream] player error", v54Var);
                ir9 ir9Var = (ir9) obj;
                ir9Var.j.clear();
                m64 m64Var = ir9Var.f;
                if (m64Var != null) {
                    m64Var.t();
                    ir9Var.f.a();
                    break;
                }
                break;
        }
    }

    @Override // ri8
    public final void G(da9 da9Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void I(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            default:
                aof aofVar = (aof) this.b;
                if (!aofVar.L && i == 3) {
                    aofVar.L = true;
                    if (aofVar.K && aofVar.M) {
                        aofVar.g0();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ri8
    public final void K(di8 di8Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void L(pi8 pi8Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void M(tg7 tg7Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void N(int i, int i2) {
        byte b = this.a;
    }

    @Override // ri8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d50 d50Var = (d50) obj;
                u40 u40Var = d50Var.E;
                Handler handler = d50Var.i;
                if (d50Var.u != z) {
                    d50Var.u = z;
                    handler.removeCallbacks(u40Var);
                    if (z) {
                        handler.post(u40Var);
                    }
                    d50Var.f.getClass();
                    d50Var.n();
                    break;
                }
                break;
            case 1:
                bp9 bp9Var = (bp9) obj;
                if (bp9Var.l0 == 5) {
                    bp9Var.J(z);
                    break;
                }
                break;
        }
    }

    @Override // ri8
    public final void d(int i) {
        byte b = this.a;
    }

    @Override // ri8
    public final void g(int i) {
        byte b = this.a;
    }

    @Override // ri8
    public final void h(bpf bpfVar) {
        int i;
        int i2;
        switch (this.a) {
            case 2:
                hr9 hr9Var = ((ir9) this.b).g;
                if (hr9Var != null && (i = bpfVar.a) > 0 && (i2 = bpfVar.b) > 0) {
                    hr9Var.a(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // ri8
    public final void i(int i) {
        byte b = this.a;
    }

    @Override // ri8
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void k(qi8 qi8Var) {
        switch (this.a) {
            case 3:
                mb0 mb0Var = (mb0) this.b;
                ((ibb) mb0Var.g).a();
                ((oc) mb0Var.h).j();
                ((jbb) mb0Var.i).a();
                ((kbb) mb0Var.j).a();
                break;
        }
    }

    @Override // ri8
    public final void l(boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void m(int i) {
        byte b = this.a;
    }

    @Override // ri8
    public final void n(h10 h10Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void o(u8f u8fVar) {
        byte b = this.a;
    }

    @Override // ri8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                bp9 bp9Var = (bp9) this.b;
                if (bp9Var.l0 == 5) {
                    s sVar = (s) bp9Var.d.b;
                    sVar.D(true);
                    sVar.w();
                    break;
                }
                break;
        }
    }

    @Override // ri8
    public final void p(boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void q(int i, boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void r(float f) {
        byte b = this.a;
    }

    @Override // ri8
    public final void s(int i, pu6 pu6Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void t(int i) {
        m64 m64Var;
        m64 m64Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d50 d50Var = (d50) obj;
                if (i == 4 && d50Var.G == 5 && (m64Var = d50Var.A) != null) {
                    m64Var.l1(d50Var.r);
                    d50Var.A.V(false);
                    break;
                }
                break;
            case 1:
                bp9 bp9Var = (bp9) obj;
                bp9Var.o.b("preview playback state=" + i);
                if (bp9Var.l0 == 5 && i == 4 && (m64Var2 = bp9Var.e0) != null) {
                    m64Var2.l1(bp9Var.S);
                    bp9Var.e0.V(true);
                    break;
                }
                break;
            case 2:
                ir9 ir9Var = (ir9) obj;
                ir9Var.l = i == 4;
                if (ir9Var.f != null) {
                    StringBuilder sb = new StringBuilder("player state ");
                    sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? String.valueOf(i) : "ended" : "ready" : "buffering" : "idle");
                    sb.append(" at item ");
                    sb.append(ir9Var.f.l0());
                    sb.append("/");
                    sb.append(ir9Var.j.size());
                    sb.append(" +");
                    sb.append(ir9Var.f.l());
                    sb.append(" ms");
                    ir9Var.d(sb.toString());
                    break;
                }
                break;
        }
    }

    @Override // ri8
    public final void v(boolean z) {
        byte b = this.a;
    }

    @Override // ri8
    public final void x(t33 t33Var) {
        byte b = this.a;
    }

    @Override // ri8
    public final void z(w8f w8fVar) {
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

    private final void A0(xu6 xu6Var) {
    }

    private final void B0(xu6 xu6Var) {
    }

    private final void C0(xu6 xu6Var) {
    }

    private final void D0(xu6 xu6Var) {
    }

    private final void E0(xu6 xu6Var) {
    }

    private final void F0(tg7 tg7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(tg7 tg7Var) {
    }

    private final void G1(int i) {
    }

    private final void H(int i) {
    }

    private final void H0(tg7 tg7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(tg7 tg7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(tg7 tg7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N1(boolean z) {
    }

    private final void O(pi8 pi8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(di8 di8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(pi8 pi8Var) {
    }

    private final void Q0(di8 di8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(pi8 pi8Var) {
    }

    private final void R0(di8 di8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(pi8 pi8Var) {
    }

    private final void S0(di8 di8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(pi8 pi8Var) {
    }

    private final void T0(di8 di8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(t33 t33Var) {
    }

    private final void U0(int i) {
    }

    private final void V(da9 da9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(t33 t33Var) {
    }

    private final void W0(int i) {
    }

    private final void X(da9 da9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(t33 t33Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(da9 da9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(h10 h10Var) {
    }

    private final void a0(t33 t33Var) {
    }

    private final void a1(int i) {
    }

    private final void b(h10 h10Var) {
    }

    private final void b0(da9 da9Var) {
    }

    private final void b1(v54 v54Var) {
    }

    private final void c(h10 h10Var) {
    }

    private final void c0(t33 t33Var) {
    }

    private final void c1(v54 v54Var) {
    }

    private final void d0(da9 da9Var) {
    }

    private final void d1(v54 v54Var) {
    }

    private final void e(h10 h10Var) {
    }

    private final void e0(qi8 qi8Var) {
    }

    private final void e1(v54 v54Var) {
    }

    private final void e2(u8f u8fVar) {
    }

    private final void f(h10 h10Var) {
    }

    private final void f0(qi8 qi8Var) {
    }

    private final void f1(v54 v54Var) {
    }

    private final void f2(u8f u8fVar) {
    }

    private final void g0(qi8 qi8Var) {
    }

    private final void g1(v54 v54Var) {
    }

    private final void g2(u8f u8fVar) {
    }

    private final void h0(qi8 qi8Var) {
    }

    private final void h1(v54 v54Var) {
    }

    private final void h2(u8f u8fVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(u8f u8fVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(w8f w8fVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(w8f w8fVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(w8f w8fVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(xu6 xu6Var) {
    }

    private final void m2(w8f w8fVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(xu6 xu6Var) {
    }

    private final void n2(w8f w8fVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(xu6 xu6Var) {
    }

    private final void o2(bpf bpfVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(xu6 xu6Var) {
    }

    private final void p2(bpf bpfVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(xu6 xu6Var) {
    }

    private final void q2(bpf bpfVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(bpf bpfVar) {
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

    private final void Z1(dze dzeVar, int i) {
    }

    private final void a2(dze dzeVar, int i) {
    }

    private final void b2(dze dzeVar, int i) {
    }

    private final void c2(dze dzeVar, int i) {
    }

    private final void d2(dze dzeVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, pu6 pu6Var) {
    }

    private final void w0(int i, pu6 pu6Var) {
    }

    private final void x0(int i, pu6 pu6Var) {
    }

    private final void y0(int i, pu6 pu6Var) {
    }

    private final void z0(int i, pu6 pu6Var) {
    }

    private final void A1(int i, si8 si8Var, si8 si8Var2) {
    }

    private final void s1(int i, si8 si8Var, si8 si8Var2) {
    }

    private final void u1(int i, si8 si8Var, si8 si8Var2) {
    }

    private final void w1(int i, si8 si8Var, si8 si8Var2) {
    }

    private final void y1(int i, si8 si8Var, si8 si8Var2) {
    }
}
