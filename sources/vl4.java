// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vl4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public vl4(View view) {
        this.a = (byte) 6;
        this.c = view;
        this.b = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wl4 wl4Var = (wl4) obj;
                AnimatorSet animatorSet = wl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wl4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((nj5) obj).h = null;
                break;
            case 7:
                b06 b06Var = (b06) obj;
                AnimatorSet animatorSet2 = b06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b06Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                lg8 lg8Var = (lg8) obj;
                AnimatorSet animatorSet3 = lg8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    lg8Var.Q = null;
                    break;
                }
                break;
            case 20:
                sh8 sh8Var = (sh8) obj;
                if (animator.equals(sh8Var.o0)) {
                    sh8Var.o0 = null;
                    break;
                }
                break;
            case 29:
                ((zja) obj).n = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        qj1 qj1Var;
        oi5 oi5Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                wl4 wl4Var = (wl4) obj;
                AnimatorSet animatorSet = wl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wl4Var.p1.setVisibility(4);
                    }
                    wl4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                es4 es4Var = (es4) obj;
                es4Var.n = z ? 1.0f : 0.0f;
                es4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((cz4) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                mg5 mg5Var = (mg5) obj;
                mg5Var.I4 = null;
                mg5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : nm.M(20.0f));
                break;
            case 4:
                rh5 rh5Var = (rh5) obj;
                ph5 ph5Var = rh5Var.a;
                if (!rh5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    rh5Var.g0 = f;
                    rh5Var.Z.setPinnedProgress(f);
                    ph5Var.setScaleX(1.0f - (rh5Var.g0 * 0.6f));
                    ph5Var.setScaleY(1.0f - (rh5Var.g0 * 0.6f));
                    if (rh5Var.b0) {
                        rh5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                nj5 nj5Var = (nj5) obj;
                if (nj5Var.h != null && (qj1Var = nj5Var.f) != null) {
                    if (z) {
                        qj1Var.setVisibility(4);
                    } else {
                        nj5Var.n.setVisibility(4);
                    }
                    nj5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                b06 b06Var = (b06) obj;
                AnimatorSet animatorSet2 = b06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        b06Var.R1.setVisibility(4);
                    }
                    b06Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                k06 k06Var = (k06) obj;
                k06Var.a2 = z ? 1.0f : 0.0f;
                k06Var.b.invalidate();
                if (!z) {
                    k06Var.O1.setVisibility(8);
                    break;
                }
                break;
            case 9:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z) {
                    limitPreviewView.n0 = false;
                }
                Runnable runnable = limitPreviewView.o0;
                if (runnable != null) {
                    nm.r(runnable);
                    limitPreviewView.o0.run();
                    break;
                }
                break;
            case 10:
                qd8 qd8Var = (qd8) obj;
                qd8Var.c.setAlpha(z ? 0.0f : 1.0f);
                qd8Var.a.setAlpha(z ? 0.0f : 0.5f);
                qd8Var.invalidate();
                break;
            case 11:
                po6 po6Var = (po6) obj;
                if (!z) {
                    po6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = po6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    po6Var.P = null;
                    break;
                }
                break;
            case 12:
                wb7 wb7Var = (wb7) obj;
                if (wb7Var.getParent() != null) {
                    ((ViewGroup) wb7Var.getParent()).removeView(wb7Var);
                }
                mt1 mt1Var = (mt1) wb7Var;
                bb7 bb7Var = mt1Var.L.C5;
                if (bb7Var != null) {
                    bb7Var.x = null;
                }
                if (z) {
                    nm.i3(new lt1(mt1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                qb7 qb7Var = (qb7) obj;
                qb7Var.T = null;
                qb7Var.g(z, false);
                break;
            case 14:
                jj7 jj7Var = (jj7) obj;
                jj7Var.e = z ? 1.0f : 0.0f;
                jj7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    jj7Var.c[i].setTranslationX(nm.Y1(jj7Var.e, 0, -nm.M(62.0f)));
                    jj7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    jj7Var.c[i].setAlpha(nm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jj7Var.e));
                    jj7Var.d[i].setTranslationX(nm.Y1(jj7Var.e, 0, -nm.M(62.0f)));
                    jj7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    jj7Var.d[i].setAlpha(nm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, jj7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((dq7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                y58 y58Var = (y58) obj;
                if (!z) {
                    y58Var.F1.setVisibility(8);
                    y58Var.F1.k();
                    break;
                }
                break;
            case 17:
                if (!z) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 18:
                a88 a88Var = (a88) obj;
                TextView textView = a88Var.x;
                a6 a6Var = a88Var.e;
                float f2 = z ? 1.0f : 0.0f;
                a6Var.setScaleX(nm.V1(0.8f, 1.0f, f2));
                a6Var.setScaleY(nm.V1(0.8f, 1.0f, f2));
                a6Var.setAlpha(nm.V1(0.0f, 1.0f, f2));
                textView.setScaleX(nm.V1(1.0f, 0.9f, f2));
                textView.setScaleY(nm.V1(1.0f, 0.9f, f2));
                textView.setAlpha(nm.V1(1.0f, 0.0f, f2));
                a88Var.s.setAlpha(nm.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                lg8 lg8Var = (lg8) obj;
                AnimatorSet animatorSet4 = lg8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    lg8Var.Q = null;
                    if (!z) {
                        lg8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                sh8 sh8Var = (sh8) obj;
                if (animator.equals(sh8Var.o0)) {
                    if (!z) {
                        sh8Var.d0.setVisibility(4);
                        sh8Var.e0.setVisibility(4);
                    }
                    sh8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                zm8 zm8Var = (zm8) obj;
                ((eo2) zm8Var).H.q1.e();
                if (z) {
                    zm8Var.x.accept(Integer.valueOf(zm8Var.s));
                }
                if (zm8Var.getParent() != null) {
                    ((ViewGroup) zm8Var.getParent()).removeView(zm8Var);
                    break;
                }
                break;
            case 22:
                ((vq8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                ct8 ct8Var = (ct8) obj;
                ct8Var.U = z ? 1.0f : 0.0f;
                ct8Var.n.invalidate();
                at8 at8Var = ct8Var.r;
                if (at8Var != null) {
                    at8Var.invalidate();
                    break;
                }
                break;
            case 24:
                k09 k09Var = (k09) obj;
                ProfileActivity profileActivity = k09Var.n;
                if (k09Var.h) {
                    tta ttaVar = profileActivity.X0;
                    if (ttaVar != null) {
                        ttaVar.setClickable(false);
                    }
                } else {
                    k09Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                w59 w59Var = (w59) obj;
                if (z) {
                    w59Var.c.setVisibility(8);
                    break;
                } else {
                    w59Var.f.setVisibility(8);
                    break;
                }
            case 26:
                r4a r4aVar = (r4a) obj;
                if (animator == r4aVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    r4aVar.J = f3;
                    r4aVar.setShown(f3);
                    if (!z) {
                        r4aVar.setVisibility(8);
                    }
                    r4aVar.b(true);
                    break;
                }
                break;
            case 27:
                n6a n6aVar = (n6a) obj;
                n6aVar.w = z ? 1.0f : 0.0f;
                if (n6aVar.W) {
                    n6aVar.R.invalidate();
                    break;
                }
                break;
            case 28:
                r9a r9aVar = (r9a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r9aVar.w;
                f = z ? 1.0f : 0.0f;
                r9aVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(h63.g.getInterpolation(r9aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = nm.s(r9aVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * nm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                r9aVar.R = null;
                break;
            default:
                zja zjaVar = (zja) obj;
                if (zjaVar.n != null && (oi5Var = zjaVar.r) != null) {
                    if (!z) {
                        oi5Var.setVisibility(4);
                    }
                    zjaVar.n = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = this.b;
        switch (b) {
            case 11:
                if (z) {
                    ((po6) obj).Z.setVisibility(0);
                    break;
                }
                break;
            case 17:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    break;
                }
                break;
            case 24:
                k09 k09Var = (k09) obj;
                ProfileActivity profileActivity = k09Var.n;
                tta ttaVar = profileActivity.X0;
                if (ttaVar != null && !z) {
                    ttaVar.setClickable(true);
                }
                profileActivity.u4(true);
                k09Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                w59 w59Var = (w59) obj;
                ImageView imageView = w59Var.c;
                ji2 ji2Var = w59Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    ji2Var.setAlpha(0.0f);
                    ji2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ vl4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public vl4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
