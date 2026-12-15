// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xk3 implements e02, llb {
    public final /* synthetic */ om3 a;

    public /* synthetic */ xk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override // e02
    public final vv1 A() {
        return null;
    }

    @Override // e02
    public final boolean E0() {
        return false;
    }

    @Override // e02
    public final boolean I() {
        return true;
    }

    @Override // e02
    public final boolean U0() {
        return false;
    }

    @Override // llb
    public final plb a(long j) {
        dl3 dl3Var = this.a.F0;
        return plb.c(dl3Var != null ? dl3Var.e(j) : null);
    }

    @Override // llb
    public final void b(long j, g0b g0bVar) {
        om3 om3Var = this.a;
        if (om3Var.F0 == null) {
            g0bVar.run();
            return;
        }
        om3Var.S4(false, true);
        om3Var.R = true;
        om3Var.fragmentView.invalidate();
        if (j == 0 || j == om3Var.getUserConfig().e()) {
            om3Var.F0.T.g1(0, 0);
        } else {
            om3Var.F0.k(j);
        }
        om3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, g0bVar, (byte) 2));
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final int f() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // e02
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        om3 om3Var = this.a;
        ArrayList arrayList = om3Var.K2;
        if (om3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(yl7.a(((Long) om3Var.K2.get(i3)).longValue(), 0L));
        }
        om3Var.E2.r(om3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // e02
    public final int p0() {
        return 0;
    }

    @Override // e02
    public final TL_stories.StoryItem q0() {
        return null;
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers s() {
        return null;
    }

    @Override // e02
    public final boolean s0(long j) {
        return false;
    }

    @Override // e02
    public final boolean v0() {
        return false;
    }

    @Override // e02
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        om3 om3Var = this.a;
        bm.g3(new yj3(om3Var, (byte) 18), 100L);
        boa boaVar = om3Var.I2;
        if (boaVar != null) {
            if (z) {
                if (boaVar.h) {
                    boaVar.e(charSequence, true);
                }
            } else {
                vj3 vj3Var = om3Var.J2;
                if (vj3Var != null) {
                    bm.r(vj3Var);
                }
                vj3 vj3Var2 = new vj3(this, charSequence, (byte) 2);
                om3Var.J2 = vj3Var2;
                bm.g3(vj3Var2, 1000L);
            }
        }
    }

    @Override // e02
    public final void B0() {
    }

    @Override // e02
    public final void C1() {
    }

    @Override // e02
    public final void F() {
    }

    @Override // e02
    public final void L() {
    }

    @Override // e02
    public final void L0() {
    }

    @Override // e02
    public final void O0() {
    }

    @Override // e02
    public final void P0() {
    }

    @Override // e02
    public final void S() {
    }

    @Override // e02
    public final void T0(CharSequence charSequence) {
    }

    @Override // e02
    public final void V() {
    }

    @Override // e02
    public final void V0() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void h() {
    }

    @Override // e02
    public final void i1() {
    }

    @Override // e02
    public final void j(float f) {
    }

    @Override // e02
    public final void k(boolean z) {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void l1(int i) {
    }

    @Override // e02
    public final void m0(int i) {
    }

    @Override // e02
    public final void m1() {
    }

    @Override // e02
    public final void o() {
    }

    @Override // e02
    public final void q1(boolean z) {
    }

    @Override // e02
    public final void u1() {
    }

    @Override // e02
    public final void w() {
    }

    @Override // e02
    public final void x1() {
    }

    @Override // e02
    public final void y(boolean z) {
    }

    @Override // e02
    public final void z() {
    }

    @Override // e02
    public final void v(float f, int i) {
    }

    @Override // e02
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
