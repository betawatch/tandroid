// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wz4 implements zz1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ zz4 b;

    public wz4(zz4 zz4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = zz4Var;
        this.a = tL_starGiftUnique;
    }

    @Override // zz1
    public final int A0() {
        return 0;
    }

    @Override // zz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // zz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean G0() {
        return false;
    }

    @Override // zz1
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override // zz1
    public final qv1 J() {
        return null;
    }

    @Override // zz1
    public final boolean S0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        zz4 zz4Var = this.b;
        vn vnVar = zz4Var.r1;
        zz4Var.h1.a(this.a, nic.h(zz4Var.a).e(), zz4Var.n1.getTextWithEntities(), ag6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        zz4Var.v1 = codePointCount;
        int i2 = zz4Var.u1;
        byte b = 1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            vnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sw4(this, b));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        vnVar.c(ag6.E(i, ','), vnVar.getVisibility() == 0, true);
        if (vnVar.getVisibility() != 0) {
            vnVar.setVisibility(0);
            vnVar.setAlpha(0.0f);
            vnVar.setScaleX(0.5f);
            vnVar.setScaleY(0.5f);
        }
        vnVar.animate().setListener(null).cancel();
        vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            jwb.U(vnVar, lvb.p7, zz4Var.H0);
        } else {
            jwb.U(vnVar, lvb.y6, zz4Var.H0);
        }
    }

    @Override // zz1
    public final boolean b0() {
        return true;
    }

    @Override // zz1
    public final void c1(CharSequence charSequence) {
        a(charSequence);
    }

    @Override // zz1
    public final boolean d1() {
        return false;
    }

    @Override // zz1
    public final boolean i() {
        return false;
    }

    @Override // zz1
    public final int j() {
        return 0;
    }

    @Override // zz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // zz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void C(boolean z) {
    }

    @Override // zz1
    public final void C1(int i) {
    }

    @Override // zz1
    public final void D1() {
    }

    @Override // zz1
    public final void E1(boolean z) {
    }

    @Override // zz1
    public final void I() {
    }

    @Override // zz1
    public final void I1() {
    }

    @Override // zz1
    public final void L() {
    }

    @Override // zz1
    public final void M0() {
    }

    @Override // zz1
    public final void P1() {
    }

    @Override // zz1
    public final void R1() {
    }

    @Override // zz1
    public final void V0() {
    }

    @Override // zz1
    public final void W0() {
    }

    @Override // zz1
    public final void Y0() {
    }

    @Override // zz1
    public final void c() {
    }

    @Override // zz1
    public final void e() {
    }

    @Override // zz1
    public final void e0() {
    }

    @Override // zz1
    public final void e1() {
    }

    @Override // zz1
    public final void f0() {
    }

    @Override // zz1
    public final void h1() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // zz1
    public final void n(float f) {
    }

    @Override // zz1
    public final void o(boolean z) {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q() {
    }

    @Override // zz1
    public final void v() {
    }

    @Override // zz1
    public final void y1() {
    }

    @Override // zz1
    public final void z0(int i) {
    }

    @Override // zz1
    public final void y(float f, int i) {
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // zz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
