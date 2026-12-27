// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xo3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zp3 c;

    public /* synthetic */ xo3(zp3 zp3Var, boolean z, byte b) {
        this.a = b;
        this.c = zp3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                zp3 zp3Var = this.c;
                zp3Var.u3.e();
                if (zp3Var.B1 == animator) {
                    yp3[] yp3VarArr = zp3Var.i0;
                    if (this.b) {
                        yp3VarArr[0].a.i1();
                    } else {
                        vp3 vp3Var = yp3VarArr[0].a;
                        if (vp3Var.k1) {
                            vp3Var.k1 = false;
                            vp3Var.R0(false);
                        }
                    }
                    zp3Var.B1 = null;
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
        zp3 zp3Var = this.c;
        switch (b) {
            case 0:
                zp3Var.u3.e();
                if (zp3Var.B1 == animator) {
                    zp3Var.c5(false, true);
                    if (z) {
                        zp3Var.i0[0].a.i1();
                        oo3 oo3Var = zp3Var.I0;
                        if (oo3Var != null) {
                            oo3Var.setVisibility(8);
                        }
                        zp3Var.w3 = true;
                        Activity parentActivity = zp3Var.getParentActivity();
                        i = ((e) zp3Var).classGuid;
                        an.a3(parentActivity, i);
                        zp3Var.n0.setVisibility(8);
                        ro3 ro3Var = zp3Var.K3;
                        if (ro3Var != null) {
                            ro3Var.setVisibility(8);
                        }
                    } else {
                        zp3Var.x3 = false;
                        gp3 gp3Var = zp3Var.G0;
                        if (gp3Var != null) {
                            gp3Var.setVisibility(8);
                        }
                        mp3 mp3Var = zp3Var.b0;
                        if (mp3Var != null) {
                            mp3Var.d();
                        }
                        gp3 gp3Var2 = zp3Var.G0;
                        if (gp3Var2 != null) {
                            gp3Var2.G0.clear();
                            gp3Var2.L();
                        }
                        vp3 vp3Var = zp3Var.i0[0].a;
                        if (vp3Var.k1) {
                            vp3Var.k1 = false;
                            vp3Var.R0(false);
                        }
                        zp3Var.w3 = false;
                        ro3 ro3Var2 = zp3Var.K3;
                        if (ro3Var2 != null) {
                            ro3Var2.setVisibility(0);
                        }
                    }
                    View view = zp3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    zp3Var.f5(z ? 1.0f : 0.0f);
                    zp3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    gp3 gp3Var3 = zp3Var.G0;
                    if (gp3Var3 != null) {
                        gp3Var3.setBackground(null);
                    }
                    zp3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                zp3Var.Y3 = null;
                if (!z && (t7Var = zp3Var.q0) != null) {
                    t7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                zp3Var.M = null;
                zp3Var.O = z;
                if (!z && !zp3Var.P) {
                    zp3Var.I0.setVisibility(8);
                }
                if (z) {
                    zp3Var.D3 = -an.M(81.0f);
                    zp3Var.e5(-zp3Var.y3());
                } else {
                    zp3Var.e5(0.0f);
                    zp3Var.D3 = an.M(81.0f);
                }
                while (true) {
                    yp3[] yp3VarArr = zp3Var.i0;
                    if (i2 >= yp3VarArr.length) {
                        View view2 = zp3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        yp3 yp3Var = yp3VarArr[i2];
                        if (yp3Var != null) {
                            yp3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
