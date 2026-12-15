// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ xj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.fragmentView.dispatchTouchEvent(bm.S());
                break;
            case 1:
                nm3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                nm3Var.getMessagesController().X4(nm3Var.x3(), false);
                break;
            case 3:
                if (LaunchActivity.Q() != null) {
                    nm3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                mm3[] mm3VarArr = nm3Var.f0;
                if (mm3VarArr != null) {
                    for (mm3 mm3Var : mm3VarArr) {
                        mm3Var.a.requestLayout();
                    }
                }
                nm3Var.p5();
                View view = nm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                ul3 ul3Var = nm3Var.D0;
                if (ul3Var == null || !ul3Var.B0) {
                    nm3Var.Y.r.getText().clear();
                    bm.w1(nm3Var.Y.r);
                    nm3Var.Y.r.clearFocus();
                    nm3Var.Z.b(false);
                    break;
                } else {
                    ul3Var.R(false);
                    break;
                }
            case 6:
                if (nm3Var.T0 != 10) {
                    nm3Var.B3(false);
                }
                if (!nm3Var.M || !nm3Var.v3().H()) {
                    nm3Var.S4(true, true);
                    break;
                } else {
                    nm3Var.F0.h();
                    break;
                }
                break;
            case 7:
                ac2 ac2Var = nm3Var.A1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                nm3Var.O2();
                nm3Var.P2();
                xk3 xk3Var = nm3Var.E1;
                if (xk3Var != null) {
                    xk3Var.setTranslationY(-nm3Var.w.d());
                    break;
                }
                break;
            case 8:
                nm3Var.x4();
                break;
            case 9:
                nm3Var.V3();
                break;
            case 10:
                nm3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                nm3Var.i3();
                break;
            case 12:
                nm3Var.r5();
                break;
            case 13:
                nm3Var.R3();
                break;
            case 14:
                nm3Var.M3();
                break;
            case 15:
                nm3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                sm5 sm5Var = nm3Var.r0;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                nm3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                nm3Var.f0[0].a.requestLayout();
                fl3 fl3Var = nm3Var.H3;
                s9c s9cVar = (fl3Var == null || !(fl3Var.getFragment() instanceof s9c)) ? null : (s9c) nm3Var.H3.getFragment();
                if (s9cVar != null) {
                    s9cVar.D0();
                }
                nm3Var.c3(false);
                nm3Var.p5();
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null) {
                    ul3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                nm3Var.z5();
                break;
            default:
                e41.e();
                nm3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
