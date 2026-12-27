// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yy8 implements s12 {
    public final /* synthetic */ PopupNotificationActivity a;

    public yy8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // s12
    public final fx1 D() {
        return null;
    }

    @Override // s12
    public final boolean D0() {
        return false;
    }

    @Override // s12
    public final boolean N() {
        return true;
    }

    @Override // s12
    public final boolean U0() {
        return false;
    }

    @Override // s12
    public final void Z0() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        hh7 hh7Var = popupNotificationActivity.U;
        if (hh7Var != null) {
            wp7.w1(hh7Var.K1).W4(0, popupNotificationActivity.O, hh7.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override // s12
    public final boolean d() {
        return false;
    }

    @Override // s12
    public final int e() {
        return 0;
    }

    @Override // s12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // s12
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
        wp7.w1(popupNotificationActivity.U.K1).w3(hh7.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.i1(), Math.max(0, popupNotificationActivity.U.i1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override // s12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // s12
    public final int r0() {
        return 0;
    }

    @Override // s12
    public final TL_stories.StoryItem v0() {
        return null;
    }

    @Override // s12
    public final boolean w0(long j) {
        return false;
    }

    @Override // s12
    public final boolean y0() {
        return false;
    }

    @Override // s12
    public final void B0() {
    }

    @Override // s12
    public final void E0() {
    }

    @Override // s12
    public final void F0() {
    }

    @Override // s12
    public final void G0() {
    }

    @Override // s12
    public final void I() {
    }

    @Override // s12
    public final void S() {
    }

    @Override // s12
    public final void W0() {
    }

    @Override // s12
    public final void X() {
    }

    @Override // s12
    public final void a() {
    }

    @Override // s12
    public final void b0() {
    }

    @Override // s12
    public final void c() {
    }

    @Override // s12
    public final void c1() {
    }

    @Override // s12
    public final void g() {
    }

    @Override // s12
    public final void l() {
    }

    @Override // s12
    public final void m() {
    }

    @Override // s12
    public final void m1() {
    }

    @Override // s12
    public final void p1() {
    }

    @Override // s12
    public final void s1() {
    }

    @Override // s12
    public final void v() {
    }

    @Override // s12
    public final void y1() {
    }

    @Override // s12
    public final void z() {
    }

    @Override // s12
    public final void J0(CharSequence charSequence) {
    }

    @Override // s12
    public final void d1(int i) {
    }

    @Override // s12
    public final void h(float f) {
    }

    @Override // s12
    public final void k(boolean z) {
    }

    @Override // s12
    public final void l0(int i) {
    }

    @Override // s12
    public final void n1(boolean z) {
    }

    @Override // s12
    public final void x(boolean z) {
    }

    @Override // s12
    public final void s(float f, int i) {
    }

    @Override // s12
    public final void I0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // s12
    public final void z0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // s12
    public final void o1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
