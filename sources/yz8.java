// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yz8 implements t12 {
    public final /* synthetic */ PopupNotificationActivity a;

    public yz8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // t12
    public final gx1 D() {
        return null;
    }

    @Override // t12
    public final boolean E0() {
        return false;
    }

    @Override // t12
    public final boolean N() {
        return true;
    }

    @Override // t12
    public final boolean V0() {
        return false;
    }

    @Override // t12
    public final void a1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        vh7 vh7Var = popupNotificationActivity.U;
        if (vh7Var != null) {
            kq7.w1(vh7Var.K1).W4(0, popupNotificationActivity.O, vh7.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override // t12
    public final boolean d() {
        return false;
    }

    @Override // t12
    public final int e() {
        return 0;
    }

    @Override // t12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // t12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.e0;
        if (popupNotificationActivity.U == null) {
            return;
        }
        int i3 = popupNotificationActivity.W;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.W);
        }
        kq7.w1(popupNotificationActivity.U.K1).w3(vh7.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.i1(), Math.max(0, popupNotificationActivity.U.i1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override // t12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // t12
    public final int s0() {
        return 0;
    }

    @Override // t12
    public final TL_stories.StoryItem w0() {
        return null;
    }

    @Override // t12
    public final boolean x0(long j) {
        return false;
    }

    @Override // t12
    public final boolean z0() {
        return false;
    }

    @Override // t12
    public final void C0() {
    }

    @Override // t12
    public final void F0() {
    }

    @Override // t12
    public final void G0() {
    }

    @Override // t12
    public final void H0() {
    }

    @Override // t12
    public final void I() {
    }

    @Override // t12
    public final void S() {
    }

    @Override // t12
    public final void X0() {
    }

    @Override // t12
    public final void Y() {
    }

    @Override // t12
    public final void a() {
    }

    @Override // t12
    public final void c() {
    }

    @Override // t12
    public final void c0() {
    }

    @Override // t12
    public final void d1() {
    }

    @Override // t12
    public final void g() {
    }

    @Override // t12
    public final void l() {
    }

    @Override // t12
    public final void m() {
    }

    @Override // t12
    public final void n1() {
    }

    @Override // t12
    public final void q1() {
    }

    @Override // t12
    public final void t1() {
    }

    @Override // t12
    public final void v() {
    }

    @Override // t12
    public final void z() {
    }

    @Override // t12
    public final void z1() {
    }

    @Override // t12
    public final void K0(CharSequence charSequence) {
    }

    @Override // t12
    public final void e1(int i) {
    }

    @Override // t12
    public final void h(float f) {
    }

    @Override // t12
    public final void k(boolean z) {
    }

    @Override // t12
    public final void m0(int i) {
    }

    @Override // t12
    public final void o1(boolean z) {
    }

    @Override // t12
    public final void x(boolean z) {
    }

    @Override // t12
    public final void s(float f, int i) {
    }

    @Override // t12
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // t12
    public final void J0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // t12
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
