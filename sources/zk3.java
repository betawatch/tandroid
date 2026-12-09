// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ bm3 c;

    public /* synthetic */ zk3(bm3 bm3Var, boolean z, byte b) {
        this.a = b;
        this.c = bm3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                bm3 bm3Var = this.c;
                bm3Var.r3.e();
                if (bm3Var.y1 == animator) {
                    am3[] am3VarArr = bm3Var.f0;
                    if (this.b) {
                        am3VarArr[0].a.h1();
                    } else {
                        xl3 xl3Var = am3VarArr[0].a;
                        if (xl3Var.h1) {
                            xl3Var.h1 = false;
                            xl3Var.P0(false);
                        }
                    }
                    bm3Var.y1 = null;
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
        bm3 bm3Var = this.c;
        switch (b) {
            case 0:
                bm3Var.r3.e();
                if (bm3Var.y1 == animator) {
                    bm3Var.U4(false, true);
                    if (z) {
                        bm3Var.f0[0].a.h1();
                        qk3 qk3Var = bm3Var.F0;
                        if (qk3Var != null) {
                            qk3Var.setVisibility(8);
                        }
                        bm3Var.t3 = true;
                        Activity parentActivity = bm3Var.getParentActivity();
                        i = ((e) bm3Var).classGuid;
                        bm.Y2(parentActivity, i);
                        bm3Var.k0.setVisibility(8);
                        tk3 tk3Var = bm3Var.H3;
                        if (tk3Var != null) {
                            tk3Var.setVisibility(8);
                        }
                    } else {
                        bm3Var.u3 = false;
                        il3 il3Var = bm3Var.D0;
                        if (il3Var != null) {
                            il3Var.setVisibility(8);
                        }
                        ol3 ol3Var = bm3Var.Y;
                        if (ol3Var != null) {
                            ol3Var.d();
                        }
                        il3 il3Var2 = bm3Var.D0;
                        if (il3Var2 != null) {
                            il3Var2.D0.clear();
                            il3Var2.L();
                        }
                        xl3 xl3Var = bm3Var.f0[0].a;
                        if (xl3Var.h1) {
                            xl3Var.h1 = false;
                            xl3Var.P0(false);
                        }
                        bm3Var.t3 = false;
                        tk3 tk3Var2 = bm3Var.H3;
                        if (tk3Var2 != null) {
                            tk3Var2.setVisibility(0);
                        }
                    }
                    View view = bm3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    bm3Var.X4(z ? 1.0f : 0.0f);
                    bm3Var.f0[0].a.setVerticalScrollBarEnabled(true);
                    il3 il3Var3 = bm3Var.D0;
                    if (il3Var3 != null) {
                        il3Var3.setBackground(null);
                    }
                    bm3Var.y1 = null;
                    break;
                }
                break;
            case 1:
                bm3Var.V3 = null;
                if (!z && (t7Var = bm3Var.n0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                bm3Var.J = null;
                bm3Var.L = z;
                if (!z && !bm3Var.M) {
                    bm3Var.F0.setVisibility(8);
                }
                if (z) {
                    bm3Var.A3 = -bm.M(81.0f);
                    bm3Var.W4(-bm3Var.q3());
                } else {
                    bm3Var.W4(0.0f);
                    bm3Var.A3 = bm.M(81.0f);
                }
                while (true) {
                    am3[] am3VarArr = bm3Var.f0;
                    if (i2 >= am3VarArr.length) {
                        View view2 = bm3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        am3 am3Var = am3VarArr[i2];
                        if (am3Var != null) {
                            am3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
