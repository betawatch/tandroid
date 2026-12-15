// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vr8 implements e02 {
    public final /* synthetic */ PopupNotificationActivity a;

    public vr8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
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

    @Override // e02
    public final void Y0() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ab7 ab7Var = popupNotificationActivity.R;
        if (ab7Var != null) {
            lj7.s1(ab7Var.K1).Q4(0, popupNotificationActivity.L, ab7.B0(popupNotificationActivity.R.k), 0L, null);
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
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        lj7.s1(popupNotificationActivity.R.K1).r3(ab7.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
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
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // e02
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
