// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xp8 implements e02 {
    public final /* synthetic */ PopupNotificationActivity a;

    public xp8(PopupNotificationActivity popupNotificationActivity) {
        this.a = popupNotificationActivity;
    }

    @Override // e02
    public final vv1 D() {
        return null;
    }

    @Override // e02
    public final int I0() {
        return 0;
    }

    @Override // e02
    public final TL_stories.StoryItem K0() {
        return null;
    }

    @Override // e02
    public final boolean L0(long j) {
        return false;
    }

    @Override // e02
    public final boolean Q0() {
        return false;
    }

    @Override // e02
    public final boolean V0() {
        return false;
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final boolean e0() {
        return true;
    }

    @Override // e02
    public final boolean g1() {
        return false;
    }

    @Override // e02
    public final int i() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // e02
    public final void s1() {
        PopupNotificationActivity popupNotificationActivity = this.a;
        k97 k97Var = popupNotificationActivity.R;
        if (k97Var != null) {
            qh7.s1(k97Var.K1).Q4(0, popupNotificationActivity.L, k97.B0(popupNotificationActivity.R.k), 0L, null);
        }
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = this.a;
        ArrayList arrayList = popupNotificationActivity.b0;
        if (popupNotificationActivity.R == null) {
            return;
        }
        int i3 = popupNotificationActivity.T;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.T);
        }
        qh7.s1(popupNotificationActivity.R.K1).r3(k97.B0(popupNotificationActivity.R.k), popupNotificationActivity.R.f1(), Math.max(0, popupNotificationActivity.R.f1()), popupNotificationActivity.R.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.R = null;
        popupNotificationActivity.f();
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void C0(int i) {
    }

    @Override // e02
    public final void G1() {
    }

    @Override // e02
    public final void N1(int i) {
    }

    @Override // e02
    public final void O1() {
    }

    @Override // e02
    public final void P1(boolean z) {
    }

    @Override // e02
    public final void Q() {
    }

    @Override // e02
    public final void U0() {
    }

    @Override // e02
    public final void W1() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void Y1() {
    }

    @Override // e02
    public final void Z0() {
    }

    @Override // e02
    public final void b1() {
    }

    @Override // e02
    public final void b2() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void f1(CharSequence charSequence) {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // e02
    public final void k1() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void n(float f) {
    }

    @Override // e02
    public final void o(boolean z) {
    }

    @Override // e02
    public final void o0() {
    }

    @Override // e02
    public final void p() {
    }

    @Override // e02
    public final void s() {
    }

    @Override // e02
    public final void y() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // e02
    public final void x(float f, int i) {
    }

    @Override // e02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // e02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // e02
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
