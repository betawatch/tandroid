// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ yj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.fragmentView.dispatchTouchEvent(bm.S());
                break;
            case 1:
                om3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                om3Var.getMessagesController().X4(om3Var.x3(), false);
                break;
            case 3:
                if (LaunchActivity.Q() != null) {
                    om3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                nm3[] nm3VarArr = om3Var.f0;
                if (nm3VarArr != null) {
                    for (nm3 nm3Var : nm3VarArr) {
                        nm3Var.a.requestLayout();
                    }
                }
                om3Var.p5();
                View view = om3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                vl3 vl3Var = om3Var.D0;
                if (vl3Var == null || !vl3Var.B0) {
                    om3Var.Y.r.getText().clear();
                    bm.w1(om3Var.Y.r);
                    om3Var.Y.r.clearFocus();
                    om3Var.Z.b(false);
                    break;
                } else {
                    vl3Var.R(false);
                    break;
                }
            case 6:
                if (om3Var.T0 != 10) {
                    om3Var.B3(false);
                }
                if (!om3Var.M || !om3Var.v3().H()) {
                    om3Var.S4(true, true);
                    break;
                } else {
                    om3Var.F0.h();
                    break;
                }
                break;
            case 7:
                ac2 ac2Var = om3Var.A1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                om3Var.O2();
                om3Var.P2();
                yk3 yk3Var = om3Var.E1;
                if (yk3Var != null) {
                    yk3Var.setTranslationY(-om3Var.w.d());
                    break;
                }
                break;
            case 8:
                om3Var.x4();
                break;
            case 9:
                om3Var.V3();
                break;
            case 10:
                om3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                om3Var.i3();
                break;
            case 12:
                om3Var.r5();
                break;
            case 13:
                om3Var.R3();
                break;
            case 14:
                om3Var.M3();
                break;
            case 15:
                om3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                um5 um5Var = om3Var.r0;
                if (um5Var != null) {
                    um5Var.f(true);
                }
                om3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                om3Var.f0[0].a.requestLayout();
                gl3 gl3Var = om3Var.H3;
                z9c z9cVar = (gl3Var == null || !(gl3Var.getFragment() instanceof z9c)) ? null : (z9c) om3Var.H3.getFragment();
                if (z9cVar != null) {
                    z9cVar.D0();
                }
                om3Var.c3(false);
                om3Var.p5();
                vl3 vl3Var2 = om3Var.D0;
                if (vl3Var2 != null) {
                    vl3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                om3Var.z5();
                break;
            default:
                e41.e();
                om3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
