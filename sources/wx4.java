// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wx4 implements az1 {
    public final /* synthetic */ TL_stars.TL_starGiftUnique a;
    public final /* synthetic */ zx4 b;

    public wx4(zx4 zx4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = zx4Var;
        this.a = tL_starGiftUnique;
    }

    @Override // az1
    public final int E0() {
        return 0;
    }

    @Override // az1
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // az1
    public final boolean H0(long j) {
        return false;
    }

    @Override // az1
    public final boolean L0() {
        return false;
    }

    @Override // az1
    public final ru1 R() {
        return null;
    }

    @Override // az1
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        zx4 zx4Var = this.b;
        in inVar = zx4Var.v1;
        zx4Var.l1.a(this.a, wec.h(zx4Var.a).e(), zx4Var.r1.getTextWithEntities(), xd6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        zx4Var.z1 = codePointCount;
        int i2 = zx4Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            inVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new mn2(this, (byte) 25));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        inVar.c(xd6.E(i, ','), inVar.getVisibility() == 0, true);
        if (inVar.getVisibility() != 0) {
            inVar.setVisibility(0);
            inVar.setAlpha(0.0f);
            inVar.setScaleX(0.5f);
            inVar.setScaleY(0.5f);
        }
        inVar.animate().setListener(null).cancel();
        inVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            vsb.U(inVar, xrb.p7, zx4Var.J0);
        } else {
            vsb.U(inVar, xrb.y6, zx4Var.J0);
        }
    }

    @Override // az1
    public final void d1(CharSequence charSequence) {
        b(charSequence);
    }

    @Override // az1
    public final boolean e0() {
        return true;
    }

    @Override // az1
    public final boolean e1() {
        return false;
    }

    @Override // az1
    public final boolean g() {
        return false;
    }

    @Override // az1
    public final int j() {
        return 0;
    }

    @Override // az1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // az1
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override // az1
    public final void B1() {
    }

    @Override // az1
    public final void C() {
    }

    @Override // az1
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void D1() {
    }

    @Override // az1
    public final void E1(boolean z) {
    }

    @Override // az1
    public final void J() {
    }

    @Override // az1
    public final void O1() {
    }

    @Override // az1
    public final void P1() {
    }

    @Override // az1
    public final void S0() {
    }

    @Override // az1
    public final void S1() {
    }

    @Override // az1
    public final void V() {
    }

    @Override // az1
    public final void W0() {
    }

    @Override // az1
    public final void X0() {
    }

    @Override // az1
    public final void Z0() {
    }

    @Override // az1
    public final void a() {
    }

    @Override // az1
    public final void e() {
    }

    @Override // az1
    public final void f0() {
    }

    @Override // az1
    public final void g1() {
    }

    @Override // az1
    public final void i0() {
    }

    @Override // az1
    public final void m0() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void o(float f) {
    }

    @Override // az1
    public final void o1() {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void w() {
    }

    @Override // az1
    public final void z0(int i) {
    }

    @Override // az1
    public final void B(float f, int i) {
    }

    @Override // az1
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // az1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
