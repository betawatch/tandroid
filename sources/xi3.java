// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ xi3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.fragmentView.dispatchTouchEvent(pm.S());
                break;
            case 1:
                jl3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                jl3Var.getMessagesController().b5(jl3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    jl3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                il3[] il3VarArr = jl3Var.i0;
                if (il3VarArr != null) {
                    for (il3 il3Var : il3VarArr) {
                        il3Var.a.requestLayout();
                    }
                }
                jl3Var.y5();
                View view = jl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                sk3 sk3Var = jl3Var.G0;
                if (sk3Var == null || !sk3Var.E0) {
                    jl3Var.b0.r.getText().clear();
                    pm.x1(jl3Var.b0.r);
                    jl3Var.b0.r.clearFocus();
                    jl3Var.c0.b(false);
                    break;
                } else {
                    sk3Var.Q(false);
                    break;
                }
            case 6:
                if (jl3Var.W0 != 10) {
                    jl3Var.I3(false);
                }
                if (!jl3Var.P || !jl3Var.C3().H()) {
                    jl3Var.Z4(true, true);
                    break;
                } else {
                    jl3Var.I0.h();
                    break;
                }
                break;
            case 7:
                ma2 ma2Var = jl3Var.D1;
                if (ma2Var != null) {
                    ma2Var.d();
                }
                jl3Var.V2();
                jl3Var.W2();
                wj3 wj3Var = jl3Var.H1;
                if (wj3Var != null) {
                    wj3Var.setTranslationY(-jl3Var.w.d());
                    break;
                }
                break;
            case 8:
                jl3Var.E4();
                break;
            case 9:
                jl3Var.c4();
                break;
            case 10:
                jl3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                jl3Var.p3();
                break;
            case 12:
                jl3Var.A5();
                break;
            case 13:
                jl3Var.Y3();
                break;
            case 14:
                jl3Var.T3();
                break;
            case 15:
                jl3Var.getMessagesController().A4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                wj5 wj5Var = jl3Var.u0;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                jl3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                jl3Var.i0[0].a.requestLayout();
                ek3 ek3Var = jl3Var.K3;
                l6f l6fVar = (ek3Var == null || !(ek3Var.getFragment() instanceof l6f)) ? null : (l6f) jl3Var.K3.getFragment();
                if (l6fVar != null) {
                    l6fVar.K0();
                }
                jl3Var.j3(false);
                jl3Var.y5();
                sk3 sk3Var2 = jl3Var.G0;
                if (sk3Var2 != null) {
                    sk3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                jl3Var.I5();
                break;
            default:
                c41.e();
                jl3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
