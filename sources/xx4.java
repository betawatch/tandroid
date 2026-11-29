// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xx4 implements xz1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ ay4 b;

    public xx4(ay4 ay4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = ay4Var;
        this.a = tL_starGiftUnique;
    }

    @Override // xz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // xz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // xz1
    public final boolean H0() {
        return false;
    }

    @Override // xz1
    public final ov1 J() {
        return null;
    }

    @Override // xz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // xz1
    public final boolean S0() {
        return false;
    }

    @Override // xz1
    public final boolean V() {
        return true;
    }

    public final void b(CharSequence charSequence) {
        int i;
        ay4 ay4Var = this.b;
        jo joVar = ay4Var.v1;
        ay4Var.l1.a(this.a, aec.h(ay4Var.a).e(), ay4Var.r1.getTextWithEntities(), nd6.M0(2131749658, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        ay4Var.z1 = codePointCount;
        int i2 = ay4Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new wh2(this, (byte) 27));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        joVar.c(nd6.E(i, ','), joVar.getVisibility() == 0, true);
        if (joVar.getVisibility() != 0) {
            joVar.setVisibility(0);
            joVar.setAlpha(0.0f);
            joVar.setScaleX(0.5f);
            joVar.setScaleY(0.5f);
        }
        joVar.animate().setListener(null).cancel();
        joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            asb.U(joVar, brb.p7, ay4Var.J0);
        } else {
            asb.U(joVar, brb.y6, ay4Var.J0);
        }
    }

    @Override // xz1
    public final void c1(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // xz1
    public final boolean d1() {
        return false;
    }

    @Override // xz1
    public final boolean g() {
        return false;
    }

    @Override // xz1
    public final int j() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // xz1
    public final int z0() {
        return 0;
    }

    @Override // xz1
    public final void B() {
    }

    @Override // xz1
    public final void B1() {
    }

    @Override // xz1
    public final void D1() {
    }

    @Override // xz1
    public final void I() {
    }

    @Override // xz1
    public final void O1() {
    }

    @Override // xz1
    public final void P1() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void R0() {
    }

    @Override // xz1
    public final void S1() {
    }

    @Override // xz1
    public final void V0() {
    }

    @Override // xz1
    public final void W0() {
    }

    @Override // xz1
    public final void Y0() {
    }

    @Override // xz1
    public final void a() {
    }

    @Override // xz1
    public final void e() {
    }

    @Override // xz1
    public final void e0() {
    }

    @Override // xz1
    public final void e1() {
    }

    @Override // xz1
    public final void f0() {
    }

    @Override // xz1
    public final void m0() {
    }

    @Override // xz1
    public final void n() {
    }

    @Override // xz1
    public final void o1() {
    }

    @Override // xz1
    public final void r() {
    }

    @Override // xz1
    public final void v() {
    }

    @Override // xz1
    public final void C(boolean z) {
    }

    @Override // xz1
    public final void C1(int i) {
    }

    @Override // xz1
    public final void E1(boolean z) {
    }

    @Override // xz1
    public final void o(float f) {
    }

    @Override // xz1
    public final void p(boolean z) {
    }

    @Override // xz1
    public final void v0(int i) {
    }

    @Override // xz1
    public final void y(float f, int i) {
    }

    @Override // xz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // xz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // xz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
