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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public xk4(View view) {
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
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yk4Var.l1 = null;
                    break;
                }
                break;
            case 5:
                ((uj5) obj).h = null;
                break;
            case 7:
                a06 a06Var = (a06) obj;
                AnimatorSet animatorSet2 = a06Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a06Var.N1 = null;
                    break;
                }
                break;
            case 19:
                li8 li8Var = (li8) obj;
                AnimatorSet animatorSet3 = li8Var.N;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    li8Var.N = null;
                    break;
                }
                break;
            case 20:
                rj8 rj8Var = (rj8) obj;
                if (animator.equals(rj8Var.l0)) {
                    rj8Var.l0 = null;
                    break;
                }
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
        lj1 lj1Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yk4 yk4Var = (yk4) obj;
                AnimatorSet animatorSet = yk4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        yk4Var.m1.setVisibility(4);
                    }
                    yk4Var.l1 = null;
                    break;
                }
                break;
            case 1:
                ir4 ir4Var = (ir4) obj;
                ir4Var.n = z ? 1.0f : 0.0f;
                ir4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((hy4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 3:
                jg5 jg5Var = (jg5) obj;
                jg5Var.F4 = null;
                jg5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : bm.M(20.0f));
                break;
            case 4:
                qh5 qh5Var = (qh5) obj;
                oh5 oh5Var = qh5Var.a;
                if (!qh5Var.H) {
                    f = z ? 1.0f : 0.0f;
                    qh5Var.d0 = f;
                    qh5Var.W.setPinnedProgress(f);
                    oh5Var.setScaleX(1.0f - (qh5Var.d0 * 0.6f));
                    oh5Var.setScaleY(1.0f - (qh5Var.d0 * 0.6f));
                    if (qh5Var.Y) {
                        qh5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                uj5 uj5Var = (uj5) obj;
                if (uj5Var.h != null && (lj1Var = uj5Var.f) != null) {
                    if (z) {
                        lj1Var.setVisibility(4);
                    } else {
                        uj5Var.n.setVisibility(4);
                    }
                    uj5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                a06 a06Var = (a06) obj;
                AnimatorSet animatorSet2 = a06Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        a06Var.O1.setVisibility(4);
                    }
                    a06Var.N1 = null;
                    break;
                }
                break;
            case 8:
                k06 k06Var = (k06) obj;
                k06Var.X1 = z ? 1.0f : 0.0f;
                k06Var.b.invalidate();
                if (!z) {
                    k06Var.L1.setVisibility(8);
                    break;
                }
                break;
            case 9:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z) {
                    limitPreviewView.k0 = false;
                }
                Runnable runnable = limitPreviewView.l0;
                if (runnable != null) {
                    bm.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 10:
                kf8 kf8Var = (kf8) obj;
                kf8Var.c.setAlpha(z ? 0.0f : 1.0f);
                kf8Var.a.setAlpha(z ? 0.0f : 0.5f);
                kf8Var.invalidate();
                break;
            case 11:
                cp6 cp6Var = (cp6) obj;
                if (!z) {
                    cp6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = cp6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cp6Var.M = null;
                    break;
                }
                break;
            case 12:
                hd7 hd7Var = (hd7) obj;
                if (hd7Var.getParent() != null) {
                    ((ViewGroup) hd7Var.getParent()).removeView(hd7Var);
                }
                kt1 kt1Var = (kt1) hd7Var;
                jc7 jc7Var = kt1Var.I.y5;
                if (jc7Var != null) {
                    jc7Var.x = null;
                }
                if (z) {
                    bm.h3(new jt1(kt1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                bd7 bd7Var = (bd7) obj;
                bd7Var.Q = null;
                bd7Var.g(z, false);
                break;
            case 14:
                sk7 sk7Var = (sk7) obj;
                sk7Var.e = z ? 1.0f : 0.0f;
                sk7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    sk7Var.c[i].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    sk7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    sk7Var.c[i].setAlpha(bm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, sk7Var.e));
                    sk7Var.d[i].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    sk7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    sk7Var.d[i].setAlpha(bm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, sk7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((dr7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                l78 l78Var = (l78) obj;
                if (!z) {
                    l78Var.C1.setVisibility(8);
                    l78Var.C1.k();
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
                n98 n98Var = (n98) obj;
                TextView textView = n98Var.x;
                b6 b6Var = n98Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(bm.V1(0.8f, 1.0f, f2));
                b6Var.setScaleY(bm.V1(0.8f, 1.0f, f2));
                b6Var.setAlpha(bm.V1(0.0f, 1.0f, f2));
                textView.setScaleX(bm.V1(1.0f, 0.9f, f2));
                textView.setScaleY(bm.V1(1.0f, 0.9f, f2));
                textView.setAlpha(bm.V1(1.0f, 0.0f, f2));
                n98Var.s.setAlpha(bm.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                li8 li8Var = (li8) obj;
                AnimatorSet animatorSet4 = li8Var.N;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    li8Var.N = null;
                    if (!z) {
                        li8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                rj8 rj8Var = (rj8) obj;
                if (animator.equals(rj8Var.l0)) {
                    if (!z) {
                        rj8Var.a0.setVisibility(4);
                        rj8Var.b0.setVisibility(4);
                    }
                    rj8Var.l0 = null;
                    break;
                }
                break;
            case 21:
                bp8 bp8Var = (bp8) obj;
                ((so2) bp8Var).E.n1.e();
                if (z) {
                    bp8Var.x.accept(Integer.valueOf(bp8Var.s));
                }
                if (bp8Var.getParent() != null) {
                    ((ViewGroup) bp8Var.getParent()).removeView(bp8Var);
                    break;
                }
                break;
            case 22:
                ((ws8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 23:
                cv8 cv8Var = (cv8) obj;
                cv8Var.R = z ? 1.0f : 0.0f;
                cv8Var.n.invalidate();
                av8 av8Var = cv8Var.r;
                if (av8Var != null) {
                    av8Var.invalidate();
                    break;
                }
                break;
            case 24:
                q29 q29Var = (q29) obj;
                ProfileActivity profileActivity = q29Var.n;
                if (q29Var.h) {
                    kxa kxaVar = profileActivity.U0;
                    if (kxaVar != null) {
                        kxaVar.setClickable(false);
                    }
                } else {
                    q29Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.g7;
                profileActivity.v4(false);
                break;
            case 25:
                j89 j89Var = (j89) obj;
                if (z) {
                    j89Var.c.setVisibility(8);
                    break;
                } else {
                    j89Var.f.setVisibility(8);
                    break;
                }
            case 26:
                if (!z) {
                    ((ho9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 27:
                k7a k7aVar = (k7a) obj;
                if (animator == k7aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    k7aVar.G = f3;
                    k7aVar.setShown(f3);
                    if (!z) {
                        k7aVar.setVisibility(8);
                    }
                    k7aVar.b(true);
                    break;
                }
                break;
            case 28:
                e9a e9aVar = (e9a) obj;
                e9aVar.w = z ? 1.0f : 0.0f;
                if (e9aVar.T) {
                    e9aVar.O.invalidate();
                    break;
                }
                break;
            default:
                fca fcaVar = (fca) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = fcaVar.w;
                f = z ? 1.0f : 0.0f;
                fcaVar.M = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a73.g.getInterpolation(fcaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = bm.s(fcaVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                fcaVar.O = null;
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
                    ((cp6) obj).W.setVisibility(0);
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
                q29 q29Var = (q29) obj;
                ProfileActivity profileActivity = q29Var.n;
                kxa kxaVar = profileActivity.U0;
                if (kxaVar != null && !z) {
                    kxaVar.setClickable(true);
                }
                profileActivity.k4(true);
                q29Var.setVisibility(0);
                profileActivity.v4(false);
                break;
            case 25:
                j89 j89Var = (j89) obj;
                ImageView imageView = j89Var.c;
                yi2 yi2Var = j89Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    yi2Var.setAlpha(0.0f);
                    yi2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ xk4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public xk4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
