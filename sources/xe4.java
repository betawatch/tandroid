// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xe4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public xe4(uv5 uv5Var, RectF rectF) {
        this.a = (byte) 17;
        this.b = uv5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 25:
                ((bi6) this.b).s = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ye4 ye4Var = (ye4) obj;
                FrameLayout frameLayout = ye4Var.b;
                c91 c91Var = (c91) ye4Var.c;
                if (c91Var.getParent() != null) {
                    frameLayout.removeView(c91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) ye4Var.d);
                break;
            case 1:
                ((wg4) obj).a();
                break;
            case 2:
                xn4 xn4Var = (xn4) obj;
                xn4Var.w = 1.0f;
                xn4Var.invalidate();
                break;
            case 3:
                super.onAnimationEnd(animator);
                bu4 bu4Var = ((wt4) obj).b;
                bu4Var.b.d = 0.0f;
                bu4Var.h0 = null;
                bu4Var.j(bu4Var.P);
                break;
            case 4:
                tu4 tu4Var = (tu4) ((tn0) obj).c;
                tu4Var.J.setVisibility(8);
                tu4Var.d.setVisibility(8);
                break;
            case 5:
                lx4 lx4Var = (lx4) obj;
                if (lx4Var.w == animator) {
                    lx4Var.w = null;
                    break;
                }
                break;
            case 6:
                cy4 cy4Var = (cy4) obj;
                if (cy4Var.F == animator) {
                    cy4Var.F = null;
                    if (!cy4Var.E) {
                        cy4Var.w.setVisibility(8);
                        break;
                    }
                }
                break;
            case 7:
                ((uy4) ((nf3) obj).c).v1.setVisibility(8);
                break;
            case 8:
                f95 f95Var = (f95) obj;
                if (f95Var.k == animator) {
                    f95Var.k = null;
                    if (f95Var.e == 2) {
                        f95Var.e();
                        break;
                    }
                }
                break;
            case 9:
                vb5 vb5Var = ((cb5) obj).p;
                vb5 vb5Var2 = vb5.r5;
                vb5Var.N0();
                vb5Var.b.invalidate();
                vb5Var.I1.invalidate();
                if (vb5Var.k2) {
                    vb5Var.k2 = false;
                    vb5Var.z0(true);
                    break;
                }
                break;
            case 10:
                super.onAnimationEnd(animator);
                lb5 lb5Var = (lb5) obj;
                lb5Var.G = null;
                vb5 vb5Var3 = lb5Var.L;
                vb5Var3.I1.invalidate();
                vb5Var3.S3.invalidate();
                vb5Var3.b.invalidate();
                vb5Var3.B1();
                lb5Var.H.clear();
                lb5Var.I.clear();
                break;
            case 11:
                uc5 uc5Var = ((qc5) obj).w0;
                if (uc5Var.A0.getParent() != null) {
                    uc5Var.a.removeView(uc5Var.A0);
                    break;
                }
                break;
            case 12:
                gd5 gd5Var = (gd5) obj;
                gd5Var.s = null;
                gd5Var.r = 1.0f;
                gd5Var.a();
                gd5Var.d();
                break;
            case 13:
                ((xe5) obj).K = null;
                break;
            case 14:
                yh5 yh5Var = (yh5) obj;
                yh5Var.D0 = 1.0f;
                yh5Var.invalidate();
                break;
            case 15:
                lr5 lr5Var = (lr5) obj;
                lr5Var.a.getPainting().c(null, lr5Var.a.getCurrentColor(), true, null);
                lr5Var.r = null;
                break;
            case 16:
                yt5 yt5Var = (yt5) obj;
                yt5Var.a = null;
                yt5Var.b = false;
                break;
            case 17:
                uv5 uv5Var = (uv5) obj;
                qv5 qv5Var = uv5Var.E;
                if (qv5Var != null) {
                    qv5Var.setProgress(1.0f);
                    uv5Var.E.invalidate();
                }
                uv5Var.y(1.0f);
                uv5Var.F0 = null;
                break;
            case 18:
                da2 da2Var = (da2) obj;
                ((mx5) da2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) da2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                break;
            case 19:
                yx5 yx5Var = (yx5) obj;
                if (!yx5Var.f) {
                    yx5Var.c.setVisibility(8);
                    break;
                }
                break;
            case 20:
                super.onAnimationEnd(animator);
                e06 e06Var = (e06) obj;
                ImageView imageView = e06Var.c;
                e06Var.c = e06Var.d;
                e06Var.d = imageView;
                imageView.bringToFront();
                e06Var.d.setVisibility(8);
                e06Var.h = null;
                break;
            case 21:
                ((z36) obj).h.setVisibility(8);
                break;
            case 22:
                ye4 ye4Var2 = (ye4) obj;
                FrameLayout frameLayout2 = ye4Var2.b;
                c91 c91Var2 = (c91) ye4Var2.c;
                if (c91Var2.getParent() != null) {
                    frameLayout2.removeView(c91Var2);
                }
                frameLayout2.getViewTreeObserver().removeOnPreDrawListener((jb) ye4Var2.d);
                break;
            case 23:
                ra6 ra6Var = (ra6) obj;
                wa6 wa6Var = ra6Var.O;
                if (wa6Var != null && ra6Var.M == wa6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ra6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new x46(this, (byte) 5));
                    ra6Var.N.setStartDelay(3000L);
                    ra6Var.N.setDuration(550L);
                    ra6Var.N.setInterpolator(new LinearInterpolator());
                    ra6Var.N.start();
                    break;
                }
                break;
            case 24:
                qe6 qe6Var = (qe6) obj;
                qe6Var.H = false;
                qe6Var.G0();
                break;
            case 25:
                bi6 bi6Var = (bi6) obj;
                if (bi6Var.s != null && bi6Var.n != null) {
                    bi6Var.r.setVisibility(4);
                    bi6Var.s = null;
                    break;
                }
                break;
            case 26:
                aof aofVar = ((MediaController) obj).m0;
                if (aofVar != null) {
                    aofVar.f0();
                    break;
                }
                break;
            case 27:
                try {
                    ((aof) obj).l0();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 28:
                f67 f67Var = (f67) obj;
                f67Var.g0.h = null;
                f67Var.e(f67Var.W, f67Var.V);
                break;
            default:
                ((o77) obj).X.setVisibility(8);
                break;
        }
    }

    public /* synthetic */ xe4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
