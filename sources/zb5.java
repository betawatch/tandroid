// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 15:
                ((di6) this.b).s = null;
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
                ec5 ec5Var = ((ac5) obj).t0;
                if (ec5Var.x0.getParent() != null) {
                    ec5Var.a.removeView(ec5Var.x0);
                    break;
                }
                break;
            case 1:
                tc5 tc5Var = (tc5) obj;
                tc5Var.s = null;
                tc5Var.r = 1.0f;
                tc5Var.a();
                tc5Var.d();
                break;
            case 2:
                ((ue5) obj).H = null;
                break;
            case 3:
                ei5 ei5Var = (ei5) obj;
                ei5Var.A0 = 1.0f;
                ei5Var.invalidate();
                break;
            case 4:
                wr5 wr5Var = (wr5) obj;
                wr5Var.a.getPainting().c(null, wr5Var.a.getCurrentColor(), true, null);
                wr5Var.r = null;
                break;
            case 5:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    break;
                }
                break;
            case 6:
                bu5 bu5Var = (bu5) obj;
                bu5Var.a = null;
                bu5Var.b = false;
                break;
            case 7:
                bw5 bw5Var = (bw5) obj;
                xv5 xv5Var = bw5Var.x;
                if (xv5Var != null) {
                    xv5Var.setProgress(1.0f);
                    bw5Var.x.invalidate();
                }
                bw5Var.s0 = null;
                break;
            case 8:
                tb2 tb2Var = (tb2) obj;
                ((xx5) tb2Var.e).A1 = false;
                TextView[] textViewArr = (TextView[]) tb2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                break;
            case 9:
                jy5 jy5Var = (jy5) obj;
                if (!jy5Var.f) {
                    jy5Var.c.setVisibility(8);
                    break;
                }
                break;
            case 10:
                super.onAnimationEnd(animator);
                r06 r06Var = (r06) obj;
                ImageView imageView = r06Var.c;
                r06Var.c = r06Var.d;
                r06Var.d = imageView;
                imageView.bringToFront();
                r06Var.d.setVisibility(8);
                r06Var.h = null;
                break;
            case 11:
                ((n46) obj).h.setVisibility(8);
                break;
            case 12:
                df4 df4Var = (df4) obj;
                FrameLayout frameLayout = df4Var.b;
                b91 b91Var = (b91) df4Var.c;
                if (b91Var.getParent() != null) {
                    frameLayout.removeView(b91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) df4Var.d);
                break;
            case 13:
                hb6 hb6Var = (hb6) obj;
                mb6 mb6Var = hb6Var.L;
                if (mb6Var != null && hb6Var.J == mb6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hb6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new ah4(this, (byte) 24));
                    hb6Var.K.setStartDelay(3000L);
                    hb6Var.K.setDuration(550L);
                    hb6Var.K.setInterpolator(new LinearInterpolator());
                    hb6Var.K.start();
                    break;
                }
                break;
            case 14:
                te6 te6Var = (te6) obj;
                te6Var.E = false;
                te6Var.y0();
                break;
            case 15:
                di6 di6Var = (di6) obj;
                if (di6Var.s != null && di6Var.n != null) {
                    di6Var.r.setVisibility(4);
                    di6Var.s = null;
                    break;
                }
                break;
            case 16:
                mic micVar = ((MediaController) obj).j0;
                if (micVar != null) {
                    micVar.f0();
                    break;
                }
                break;
            case 17:
                try {
                    ((mic) obj).l0();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 18:
                n77 n77Var = (n77) obj;
                n77Var.d0.h = null;
                n77Var.e(n77Var.T, n77Var.S);
                break;
            case 19:
                ((a97) obj).U.setVisibility(8);
                break;
            case 20:
                wq7 wq7Var = (wq7) obj;
                wq7Var.f = 1.0f;
                wq7Var.invalidate();
                break;
            case 21:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    break;
                }
                break;
            case 22:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                break;
            case 23:
                xx7 xx7Var = (xx7) obj;
                if (animator == xx7Var.r) {
                    xx7Var.f = xx7Var.h;
                    xx7Var.h = -1;
                    xx7Var.r = null;
                    break;
                }
                break;
            case 24:
                super.onAnimationEnd(animator);
                kz7 kz7Var = (kz7) obj;
                ImageView imageView2 = kz7Var.c;
                kz7Var.c = kz7Var.d;
                kz7Var.d = imageView2;
                imageView2.bringToFront();
                kz7Var.d.setVisibility(8);
                kz7Var.h = null;
                break;
            case 25:
                o18 o18Var = (o18) obj;
                o18Var.T = null;
                o18Var.r.setText("");
                j18 j18Var = o18Var.s;
                int i = j18.n;
                j18Var.b(false);
                o18Var.setVisibility(8);
                o18Var.b0 = 0.0f;
                o18Var.h(0.0f);
                o18Var.setAlpha(0.0f);
                o18Var.j();
                break;
            case 26:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 27:
                j18 j18Var2 = (j18) ((gg0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) j18Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j18Var2.e = null;
                    break;
                }
                break;
            case 28:
                p68 p68Var = (p68) obj;
                gi1 gi1Var = p68Var.Y;
                if (gi1Var != null) {
                    if (gi1Var.getParent() != null) {
                        ((ViewGroup) p68Var.Y.getParent()).removeView(p68Var.Y);
                    }
                    p68Var.Y = null;
                }
                p68Var.a0 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                p78 p78Var = (p78) obj;
                x88 x88Var = p78Var.k8;
                x88Var.invalidate();
                p78Var.setAnimatedTop(0);
                x88Var.L2 = true;
                View view = p78Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    p78Var.v2.setTranslationY(((1.0f - p78Var.getTopViewEnterProgress()) * p78Var.v2.getLayoutParams().height) + p78Var.I2);
                }
                x88Var.U1 = null;
                break;
        }
    }
}
