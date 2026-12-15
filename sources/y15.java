// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y15 implements e02 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ b25 b;

    public y15(b25 b25Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = b25Var;
        this.a = tL_starGiftUnique;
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
    public final void T0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // e02
    public final boolean U0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        b25 b25Var = this.b;
        jo joVar = b25Var.r1;
        b25Var.h1.a(this.a, glc.h(b25Var.a).e(), b25Var.n1.getTextWithEntities(), ii6.M0(2131749660, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        b25Var.v1 = codePointCount;
        int i2 = b25Var.u1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qx4((Object) this, (byte) 3));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        joVar.c(ii6.E(i, ','), joVar.getVisibility() == 0, true);
        if (joVar.getVisibility() != 0) {
            joVar.setVisibility(0);
            joVar.setAlpha(0.0f);
            joVar.setScaleX(0.5f);
            joVar.setScaleY(0.5f);
        }
        joVar.animate().setListener(null).cancel();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            gzb.U(joVar, eyb.j7, b25Var.H0);
        } else {
            gzb.U(joVar, eyb.s6, b25Var.H0);
        }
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
        a(charSequence);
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
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // e02
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
