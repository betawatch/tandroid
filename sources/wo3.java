// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wo3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ yp3 c;

    public /* synthetic */ wo3(yp3 yp3Var, boolean z, byte b) {
        this.a = b;
        this.c = yp3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                yp3 yp3Var = this.c;
                yp3Var.u3.e();
                if (yp3Var.B1 == animator) {
                    xp3[] xp3VarArr = yp3Var.i0;
                    if (this.b) {
                        xp3VarArr[0].a.i1();
                    } else {
                        up3 up3Var = xp3VarArr[0].a;
                        if (up3Var.k1) {
                            up3Var.k1 = false;
                            up3Var.R0(false);
                        }
                    }
                    yp3Var.B1 = null;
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
        yp3 yp3Var = this.c;
        switch (b) {
            case 0:
                yp3Var.u3.e();
                if (yp3Var.B1 == animator) {
                    yp3Var.c5(false, true);
                    if (z) {
                        yp3Var.i0[0].a.i1();
                        no3 no3Var = yp3Var.I0;
                        if (no3Var != null) {
                            no3Var.setVisibility(8);
                        }
                        yp3Var.w3 = true;
                        Activity parentActivity = yp3Var.getParentActivity();
                        i = ((e) yp3Var).classGuid;
                        an.a3(parentActivity, i);
                        yp3Var.n0.setVisibility(8);
                        qo3 qo3Var = yp3Var.K3;
                        if (qo3Var != null) {
                            qo3Var.setVisibility(8);
                        }
                    } else {
                        yp3Var.x3 = false;
                        fp3 fp3Var = yp3Var.G0;
                        if (fp3Var != null) {
                            fp3Var.setVisibility(8);
                        }
                        lp3 lp3Var = yp3Var.b0;
                        if (lp3Var != null) {
                            lp3Var.d();
                        }
                        fp3 fp3Var2 = yp3Var.G0;
                        if (fp3Var2 != null) {
                            fp3Var2.G0.clear();
                            fp3Var2.L();
                        }
                        up3 up3Var = yp3Var.i0[0].a;
                        if (up3Var.k1) {
                            up3Var.k1 = false;
                            up3Var.R0(false);
                        }
                        yp3Var.w3 = false;
                        qo3 qo3Var2 = yp3Var.K3;
                        if (qo3Var2 != null) {
                            qo3Var2.setVisibility(0);
                        }
                    }
                    View view = yp3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    yp3Var.f5(z ? 1.0f : 0.0f);
                    yp3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    fp3 fp3Var3 = yp3Var.G0;
                    if (fp3Var3 != null) {
                        fp3Var3.setBackground(null);
                    }
                    yp3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                yp3Var.Y3 = null;
                if (!z && (t7Var = yp3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                yp3Var.M = null;
                yp3Var.O = z;
                if (!z && !yp3Var.P) {
                    yp3Var.I0.setVisibility(8);
                }
                if (z) {
                    yp3Var.D3 = -an.M(81.0f);
                    yp3Var.e5(-yp3Var.y3());
                } else {
                    yp3Var.e5(0.0f);
                    yp3Var.D3 = an.M(81.0f);
                }
                while (true) {
                    xp3[] xp3VarArr = yp3Var.i0;
                    if (i2 >= xp3VarArr.length) {
                        View view2 = yp3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        xp3 xp3Var = xp3VarArr[i2];
                        if (xp3Var != null) {
                            xp3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
