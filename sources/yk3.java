// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ am3 c;

    public /* synthetic */ yk3(am3 am3Var, boolean z, byte b) {
        this.a = b;
        this.c = am3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                am3 am3Var = this.c;
                am3Var.r3.e();
                if (am3Var.y1 == animator) {
                    zl3[] zl3VarArr = am3Var.f0;
                    if (this.b) {
                        zl3VarArr[0].a.h1();
                    } else {
                        wl3 wl3Var = zl3VarArr[0].a;
                        if (wl3Var.h1) {
                            wl3Var.h1 = false;
                            wl3Var.P0(false);
                        }
                    }
                    am3Var.y1 = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        t7 t7Var;
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                am3Var.r3.e();
                if (am3Var.y1 == animator) {
                    am3Var.V4(false, true);
                    if (z) {
                        am3Var.f0[0].a.h1();
                        pk3 pk3Var = am3Var.F0;
                        if (pk3Var != null) {
                            pk3Var.setVisibility(8);
                        }
                        am3Var.t3 = true;
                        Activity parentActivity = am3Var.getParentActivity();
                        i = ((e) am3Var).classGuid;
                        am.Y2(parentActivity, i);
                        am3Var.k0.setVisibility(8);
                        sk3 sk3Var = am3Var.H3;
                        if (sk3Var != null) {
                            sk3Var.setVisibility(8);
                        }
                    } else {
                        am3Var.u3 = false;
                        hl3 hl3Var = am3Var.D0;
                        if (hl3Var != null) {
                            hl3Var.setVisibility(8);
                        }
                        nl3 nl3Var = am3Var.Y;
                        if (nl3Var != null) {
                            nl3Var.d();
                        }
                        hl3 hl3Var2 = am3Var.D0;
                        if (hl3Var2 != null) {
                            hl3Var2.D0.clear();
                            hl3Var2.K();
                        }
                        wl3 wl3Var = am3Var.f0[0].a;
                        if (wl3Var.h1) {
                            wl3Var.h1 = false;
                            wl3Var.P0(false);
                        }
                        am3Var.t3 = false;
                        sk3 sk3Var2 = am3Var.H3;
                        if (sk3Var2 != null) {
                            sk3Var2.setVisibility(0);
                        }
                    }
                    View view = am3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    am3Var.Y4(z ? 1.0f : 0.0f);
                    am3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    hl3 hl3Var3 = am3Var.D0;
                    if (hl3Var3 != null) {
                        hl3Var3.setBackground(null);
                    }
                    am3Var.y1 = null;
                    break;
                }
                break;
            case 1:
                am3Var.V3 = null;
                if (!z && (t7Var = am3Var.n0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                am3Var.J = null;
                am3Var.L = z;
                if (!z && !am3Var.M) {
                    am3Var.F0.setVisibility(8);
                }
                if (z) {
                    am3Var.A3 = -am.M(81.0f);
                    am3Var.X4(-am3Var.r3());
                } else {
                    am3Var.X4(0.0f);
                    am3Var.A3 = am.M(81.0f);
                }
                while (true) {
                    zl3[] zl3VarArr = am3Var.f0;
                    if (i2 >= zl3VarArr.length) {
                        View view2 = am3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        zl3 zl3Var = zl3VarArr[i2];
                        if (zl3Var != null) {
                            zl3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
