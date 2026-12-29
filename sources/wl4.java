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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wl4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public wl4(View view) {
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
                xl4 xl4Var = (xl4) obj;
                AnimatorSet animatorSet = xl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xl4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((pj5) obj).h = null;
                break;
            case 7:
                c06 c06Var = (c06) obj;
                AnimatorSet animatorSet2 = c06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c06Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                ei8 ei8Var = (ei8) obj;
                AnimatorSet animatorSet3 = ei8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ei8Var.Q = null;
                    break;
                }
                break;
            case 20:
                kj8 kj8Var = (kj8) obj;
                if (animator.equals(kj8Var.o0)) {
                    kj8Var.o0 = null;
                    break;
                }
                break;
            case 29:
                ((ula) obj).n = null;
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
        rj1 rj1Var;
        qi5 qi5Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                xl4 xl4Var = (xl4) obj;
                AnimatorSet animatorSet = xl4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        xl4Var.p1.setVisibility(4);
                    }
                    xl4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                fs4 fs4Var = (fs4) obj;
                fs4Var.n = z ? 1.0f : 0.0f;
                fs4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((dz4) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                og5 og5Var = (og5) obj;
                og5Var.I4 = null;
                og5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : nm.M(20.0f));
                break;
            case 4:
                th5 th5Var = (th5) obj;
                rh5 rh5Var = th5Var.a;
                if (!th5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    th5Var.g0 = f;
                    th5Var.Z.setPinnedProgress(f);
                    rh5Var.setScaleX(1.0f - (th5Var.g0 * 0.6f));
                    rh5Var.setScaleY(1.0f - (th5Var.g0 * 0.6f));
                    if (th5Var.b0) {
                        th5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                pj5 pj5Var = (pj5) obj;
                if (pj5Var.h != null && (rj1Var = pj5Var.f) != null) {
                    if (z) {
                        rj1Var.setVisibility(4);
                    } else {
                        pj5Var.n.setVisibility(4);
                    }
                    pj5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                c06 c06Var = (c06) obj;
                AnimatorSet animatorSet2 = c06Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        c06Var.R1.setVisibility(4);
                    }
                    c06Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                l06 l06Var = (l06) obj;
                l06Var.a2 = z ? 1.0f : 0.0f;
                l06Var.b.invalidate();
                if (!z) {
                    l06Var.O1.setVisibility(8);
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
                if8 if8Var = (if8) obj;
                if8Var.c.setAlpha(z ? 0.0f : 1.0f);
                if8Var.a.setAlpha(z ? 0.0f : 0.5f);
                if8Var.invalidate();
                break;
            case 11:
                kp6 kp6Var = (kp6) obj;
                if (!z) {
                    kp6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = kp6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    kp6Var.P = null;
                    break;
                }
                break;
            case 12:
                cd7 cd7Var = (cd7) obj;
                if (cd7Var.getParent() != null) {
                    ((ViewGroup) cd7Var.getParent()).removeView(cd7Var);
                }
                ot1 ot1Var = (ot1) cd7Var;
                hc7 hc7Var = ot1Var.L.C5;
                if (hc7Var != null) {
                    hc7Var.x = null;
                }
                if (z) {
                    nm.i3(new nt1(ot1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                wc7 wc7Var = (wc7) obj;
                wc7Var.T = null;
                wc7Var.g(z, false);
                break;
            case 14:
                pk7 pk7Var = (pk7) obj;
                pk7Var.e = z ? 1.0f : 0.0f;
                pk7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    pk7Var.c[i].setTranslationX(nm.Y1(pk7Var.e, 0, -nm.M(62.0f)));
                    pk7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    pk7Var.c[i].setAlpha(nm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, pk7Var.e));
                    pk7Var.d[i].setTranslationX(nm.Y1(pk7Var.e, 0, -nm.M(62.0f)));
                    pk7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    pk7Var.d[i].setAlpha(nm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, pk7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((ir7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                q78 q78Var = (q78) obj;
                if (!z) {
                    q78Var.F1.setVisibility(8);
                    q78Var.F1.k();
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
                r98 r98Var = (r98) obj;
                TextView textView = r98Var.x;
                a6 a6Var = r98Var.e;
                float f2 = z ? 1.0f : 0.0f;
                a6Var.setScaleX(nm.V1(0.8f, 1.0f, f2));
                a6Var.setScaleY(nm.V1(0.8f, 1.0f, f2));
                a6Var.setAlpha(nm.V1(0.0f, 1.0f, f2));
                textView.setScaleX(nm.V1(1.0f, 0.9f, f2));
                textView.setScaleY(nm.V1(1.0f, 0.9f, f2));
                textView.setAlpha(nm.V1(1.0f, 0.0f, f2));
                r98Var.s.setAlpha(nm.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                ei8 ei8Var = (ei8) obj;
                AnimatorSet animatorSet4 = ei8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ei8Var.Q = null;
                    if (!z) {
                        ei8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                kj8 kj8Var = (kj8) obj;
                if (animator.equals(kj8Var.o0)) {
                    if (!z) {
                        kj8Var.d0.setVisibility(4);
                        kj8Var.e0.setVisibility(4);
                    }
                    kj8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                ro8 ro8Var = (ro8) obj;
                ((fo2) ro8Var).H.q1.e();
                if (z) {
                    ro8Var.x.accept(Integer.valueOf(ro8Var.s));
                }
                if (ro8Var.getParent() != null) {
                    ((ViewGroup) ro8Var.getParent()).removeView(ro8Var);
                    break;
                }
                break;
            case 22:
                ((ns8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                uu8 uu8Var = (uu8) obj;
                uu8Var.U = z ? 1.0f : 0.0f;
                uu8Var.n.invalidate();
                su8 su8Var = uu8Var.r;
                if (su8Var != null) {
                    su8Var.invalidate();
                    break;
                }
                break;
            case 24:
                b29 b29Var = (b29) obj;
                ProfileActivity profileActivity = b29Var.n;
                if (b29Var.h) {
                    nva nvaVar = profileActivity.X0;
                    if (nvaVar != null) {
                        nvaVar.setClickable(false);
                    }
                } else {
                    b29Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                p79 p79Var = (p79) obj;
                if (z) {
                    p79Var.c.setVisibility(8);
                    break;
                } else {
                    p79Var.f.setVisibility(8);
                    break;
                }
            case 26:
                m6a m6aVar = (m6a) obj;
                if (animator == m6aVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    m6aVar.J = f3;
                    m6aVar.setShown(f3);
                    if (!z) {
                        m6aVar.setVisibility(8);
                    }
                    m6aVar.b(true);
                    break;
                }
                break;
            case 27:
                i8a i8aVar = (i8a) obj;
                i8aVar.w = z ? 1.0f : 0.0f;
                if (i8aVar.W) {
                    i8aVar.R.invalidate();
                    break;
                }
                break;
            case 28:
                mba mbaVar = (mba) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mbaVar.w;
                f = z ? 1.0f : 0.0f;
                mbaVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(i63.g.getInterpolation(mbaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = nm.s(mbaVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * nm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                mbaVar.R = null;
                break;
            default:
                ula ulaVar = (ula) obj;
                if (ulaVar.n != null && (qi5Var = ulaVar.r) != null) {
                    if (!z) {
                        qi5Var.setVisibility(4);
                    }
                    ulaVar.n = null;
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
                    ((kp6) obj).Z.setVisibility(0);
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
                b29 b29Var = (b29) obj;
                ProfileActivity profileActivity = b29Var.n;
                nva nvaVar = profileActivity.X0;
                if (nvaVar != null && !z) {
                    nvaVar.setClickable(true);
                }
                profileActivity.u4(true);
                b29Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                p79 p79Var = (p79) obj;
                ImageView imageView = p79Var.c;
                ki2 ki2Var = p79Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    ki2Var.setAlpha(0.0f);
                    ki2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ wl4(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public wl4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
