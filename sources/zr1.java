// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zr1 implements ge2, lu1 {
    public final /* synthetic */ yv1 a;

    public /* synthetic */ zr1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // ge2
    public final void dismiss() {
        this.a.n0.U(null, null);
    }

    @Override // ge2
    public final void p() {
        yv1 yv1Var = this.a;
        yv1Var.Xc(true);
        u41.A(yv1Var, yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null), yv1Var.Na).j();
    }

    @Override // ge2
    public final void r() {
        yv1 yv1Var = this.a;
        if (yv1Var.q6 == 0 || yv1Var.k4 == 3) {
            return;
        }
        if (yv1Var.f != null) {
            yv1Var.getMessagesController().p4(yv1Var.f, true, false);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yv1Var.q6);
        if (yv1Var.b() != 0) {
            bundle.putLong("topic_id", yv1Var.b());
        }
        yv1Var.presentFragment(new r39(bundle, yv1Var.Na));
    }

    @Override // lu1
    public final void u(String str) {
        this.a.Da(str, false);
    }

    @Override // lu1
    public final void v(int i) {
        this.a.l(i, 0, true, 0, true, 0);
    }

    @Override // ge2
    public final void w() {
        int i;
        yv1 yv1Var = this.a;
        i = ((e) yv1Var).currentAccount;
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + xx7.p(yv1Var.q6, yv1Var.b(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + xx7.p(yv1Var.q6, yv1Var.b(), false), z2).apply();
        if (u41.a(yv1Var)) {
            u41.S(z ? 1 : 0, yv1Var.getResourceProvider(), yv1Var).j();
        }
        yv1Var.Rd(false);
    }

    @Override // ge2
    public final void z(int i) {
        yv1 yv1Var = this.a;
        if (i != 0) {
            yv1Var.getNotificationsController().H(yv1Var.q6, i, yv1Var.b());
            if (u41.a(yv1Var)) {
                u41.z(yv1Var, 5, i, yv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null)) {
            yv1Var.Xc(true);
        }
        if (u41.a(yv1Var)) {
            u41.z(yv1Var, 4, i, yv1Var.getResourceProvider()).j();
        }
    }

    @Override // ge2
    public final void n() {
    }

    @Override // lu1
    public final void f(boolean z, boolean z2) {
    }
}
