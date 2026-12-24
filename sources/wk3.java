// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wk3 implements xz1, pnb {
    public final /* synthetic */ om3 a;

    public /* synthetic */ wk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override // xz1
    public final boolean C0() {
        return false;
    }

    @Override // xz1
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        om3 om3Var = this.a;
        bm.h3(new yj3(om3Var, (byte) 18), 100L);
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            if (z) {
                if (cqaVar.h) {
                    cqaVar.e(charSequence, true);
                }
            } else {
                uj3 uj3Var = om3Var.J2;
                if (uj3Var != null) {
                    bm.r(uj3Var);
                }
                uj3 uj3Var2 = new uj3(this, charSequence, (byte) 2);
                om3Var.J2 = uj3Var2;
                bm.h3(uj3Var2, 1000L);
            }
        }
    }

    @Override // xz1
    public final boolean F0() {
        return false;
    }

    @Override // xz1
    public final ov1 I() {
        return null;
    }

    @Override // xz1
    public final boolean M() {
        return true;
    }

    @Override // xz1
    public final boolean W0() {
        return false;
    }

    @Override // pnb
    public final tnb a(long j) {
        cl3 cl3Var = this.a.F0;
        return tnb.c(cl3Var != null ? cl3Var.e(j) : null);
    }

    @Override // pnb
    public final void b(long j, fr9 fr9Var) {
        om3 om3Var = this.a;
        if (om3Var.F0 == null) {
            fr9Var.run();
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
        om3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, fr9Var, (byte) 2));
    }

    @Override // xz1
    public final boolean f() {
        return false;
    }

    @Override // xz1
    public final int g() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer h() {
        return null;
    }

    @Override // xz1
    public final int m0() {
        return 0;
    }

    @Override // xz1
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override // xz1
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        om3 om3Var = this.a;
        ArrayList arrayList = om3Var.K2;
        if (om3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(dn7.a(((Long) om3Var.K2.get(i3)).longValue(), 0L));
        }
        om3Var.E2.r(om3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // xz1
    public final boolean u0(long j) {
        return false;
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override // xz1
    public final void E0() {
    }

    @Override // xz1
    public final void F() {
    }

    @Override // xz1
    public final void H1() {
    }

    @Override // xz1
    public final void I0() {
    }

    @Override // xz1
    public final void J() {
    }

    @Override // xz1
    public final void K0() {
    }

    @Override // xz1
    public final void M0() {
    }

    @Override // xz1
    public final void Q() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void T() {
    }

    @Override // xz1
    public final void c() {
    }

    @Override // xz1
    public final void d() {
    }

    @Override // xz1
    public final void d1() {
    }

    @Override // xz1
    public final void h1() {
    }

    @Override // xz1
    public final void k1() {
    }

    @Override // xz1
    public final void l() {
    }

    @Override // xz1
    public final void m1() {
    }

    @Override // xz1
    public final void p() {
    }

    @Override // xz1
    public final void s() {
    }

    @Override // xz1
    public final void w1() {
    }

    @Override // xz1
    public final void y() {
    }

    @Override // xz1
    public final void z1() {
    }

    @Override // xz1
    public final void A(boolean z) {
    }

    @Override // xz1
    public final void O0(CharSequence charSequence) {
    }

    @Override // xz1
    public final void j0(int i) {
    }

    @Override // xz1
    public final void l1(int i) {
    }

    @Override // xz1
    public final void m(float f) {
    }

    @Override // xz1
    public final void n(boolean z) {
    }

    @Override // xz1
    public final void n1(boolean z) {
    }

    @Override // xz1
    public final void x(float f, int i) {
    }

    @Override // xz1
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // xz1
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
