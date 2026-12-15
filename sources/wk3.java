// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wk3 implements e02, elb {
    public final /* synthetic */ nm3 a;

    public /* synthetic */ wk3(nm3 nm3Var) {
        this.a = nm3Var;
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

    @Override // elb
    public final ilb a(long j) {
        cl3 cl3Var = this.a.F0;
        return ilb.c(cl3Var != null ? cl3Var.e(j) : null);
    }

    @Override // elb
    public final void b(long j, d0b d0bVar) {
        nm3 nm3Var = this.a;
        if (nm3Var.F0 == null) {
            d0bVar.run();
            return;
        }
        nm3Var.S4(false, true);
        nm3Var.R = true;
        nm3Var.fragmentView.invalidate();
        if (j == 0 || j == nm3Var.getUserConfig().e()) {
            nm3Var.F0.T.g1(0, 0);
        } else {
            nm3Var.F0.k(j);
        }
        nm3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, d0bVar, (byte) 2));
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
        nm3 nm3Var = this.a;
        ArrayList arrayList = nm3Var.K2;
        if (nm3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(vl7.a(((Long) nm3Var.K2.get(i3)).longValue(), 0L));
        }
        nm3Var.E2.r(nm3Var, arrayList2, charSequence, false, z, i, i2, null);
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
        nm3 nm3Var = this.a;
        bm.g3(new xj3(nm3Var, (byte) 18), 100L);
        yna ynaVar = nm3Var.I2;
        if (ynaVar != null) {
            if (z) {
                if (ynaVar.h) {
                    ynaVar.e(charSequence, true);
                }
            } else {
                uj3 uj3Var = nm3Var.J2;
                if (uj3Var != null) {
                    bm.r(uj3Var);
                }
                uj3 uj3Var2 = new uj3(this, charSequence, (byte) 2);
                nm3Var.J2 = uj3Var2;
                bm.g3(uj3Var2, 1000L);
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
