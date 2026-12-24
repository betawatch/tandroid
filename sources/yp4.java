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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public yp4(View view) {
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
                zp4 zp4Var = (zp4) obj;
                AnimatorSet animatorSet = zp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    zp4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((jp5) obj).h = null;
                break;
            case 7:
                a66 a66Var = (a66) obj;
                AnimatorSet animatorSet2 = a66Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a66Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                yo8 yo8Var = (yo8) obj;
                AnimatorSet animatorSet3 = yo8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yo8Var.Q = null;
                    break;
                }
                break;
            case 20:
                gq8 gq8Var = (gq8) obj;
                if (animator.equals(gq8Var.o0)) {
                    gq8Var.o0 = null;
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
        hl1 hl1Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                zp4 zp4Var = (zp4) obj;
                AnimatorSet animatorSet = zp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        zp4Var.p1.setVisibility(4);
                    }
                    zp4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                jw4 jw4Var = (jw4) obj;
                jw4Var.n = z ? 1.0f : 0.0f;
                jw4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((i35) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                yl5 yl5Var = (yl5) obj;
                yl5Var.I4 = null;
                yl5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : cn.M(20.0f));
                break;
            case 4:
                fn5 fn5Var = (fn5) obj;
                dn5 dn5Var = fn5Var.a;
                if (!fn5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    fn5Var.g0 = f;
                    fn5Var.Z.setPinnedProgress(f);
                    dn5Var.setScaleX(1.0f - (fn5Var.g0 * 0.6f));
                    dn5Var.setScaleY(1.0f - (fn5Var.g0 * 0.6f));
                    if (fn5Var.b0) {
                        fn5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                jp5 jp5Var = (jp5) obj;
                if (jp5Var.h != null && (hl1Var = jp5Var.f) != null) {
                    if (z) {
                        hl1Var.setVisibility(4);
                    } else {
                        jp5Var.n.setVisibility(4);
                    }
                    jp5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                a66 a66Var = (a66) obj;
                AnimatorSet animatorSet2 = a66Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        a66Var.R1.setVisibility(4);
                    }
                    a66Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                k66 k66Var = (k66) obj;
                k66Var.a2 = z ? 1.0f : 0.0f;
                k66Var.b.invalidate();
                if (!z) {
                    k66Var.O1.setVisibility(8);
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
                    cn.r(runnable);
                    limitPreviewView.o0.run();
                    break;
                }
                break;
            case 10:
                yl8 yl8Var = (yl8) obj;
                yl8Var.c.setAlpha(z ? 0.0f : 1.0f);
                yl8Var.a.setAlpha(z ? 0.0f : 0.5f);
                yl8Var.invalidate();
                break;
            case 11:
                ev6 ev6Var = (ev6) obj;
                if (!z) {
                    ev6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = ev6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ev6Var.P = null;
                    break;
                }
                break;
            case 12:
                gj7 gj7Var = (gj7) obj;
                if (gj7Var.getParent() != null) {
                    ((ViewGroup) gj7Var.getParent()).removeView(gj7Var);
                }
                hv1 hv1Var = (hv1) gj7Var;
                ji7 ji7Var = hv1Var.L.B5;
                if (ji7Var != null) {
                    ji7Var.x = null;
                }
                if (z) {
                    cn.h3(new gv1(hv1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                aj7 aj7Var = (aj7) obj;
                aj7Var.T = null;
                aj7Var.g(z, false);
                break;
            case 14:
                sq7 sq7Var = (sq7) obj;
                sq7Var.e = z ? 1.0f : 0.0f;
                sq7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    sq7Var.c[i].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    sq7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    sq7Var.c[i].setAlpha(cn.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, sq7Var.e));
                    sq7Var.d[i].setTranslationX(cn.Y1(sq7Var.e, 0, -cn.M(62.0f)));
                    sq7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    sq7Var.d[i].setAlpha(cn.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, sq7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((lx7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                xd8 xd8Var = (xd8) obj;
                if (!z) {
                    xd8Var.F1.setVisibility(8);
                    xd8Var.F1.k();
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
                ag8 ag8Var = (ag8) obj;
                TextView textView = ag8Var.x;
                b6 b6Var = ag8Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(cn.V1(0.8f, 1.0f, f2));
                b6Var.setScaleY(cn.V1(0.8f, 1.0f, f2));
                b6Var.setAlpha(cn.V1(0.0f, 1.0f, f2));
                textView.setScaleX(cn.V1(1.0f, 0.9f, f2));
                textView.setScaleY(cn.V1(1.0f, 0.9f, f2));
                textView.setAlpha(cn.V1(1.0f, 0.0f, f2));
                ag8Var.s.setAlpha(cn.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                yo8 yo8Var = (yo8) obj;
                AnimatorSet animatorSet4 = yo8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yo8Var.Q = null;
                    if (!z) {
                        yo8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                gq8 gq8Var = (gq8) obj;
                if (animator.equals(gq8Var.o0)) {
                    if (!z) {
                        gq8Var.d0.setVisibility(4);
                        gq8Var.e0.setVisibility(4);
                    }
                    gq8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                nv8 nv8Var = (nv8) obj;
                ((br2) nv8Var).H.q1.e();
                if (z) {
                    nv8Var.x.accept(Integer.valueOf(nv8Var.s));
                }
                if (nv8Var.getParent() != null) {
                    ((ViewGroup) nv8Var.getParent()).removeView(nv8Var);
                    break;
                }
                break;
            case 22:
                ((kz8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                q19 q19Var = (q19) obj;
                q19Var.U = z ? 1.0f : 0.0f;
                q19Var.n.invalidate();
                o19 o19Var = q19Var.r;
                if (o19Var != null) {
                    o19Var.invalidate();
                    break;
                }
                break;
            case 24:
                i99 i99Var = (i99) obj;
                ProfileActivity profileActivity = i99Var.n;
                if (i99Var.h) {
                    c5b c5bVar = profileActivity.X0;
                    if (c5bVar != null) {
                        c5bVar.setClickable(false);
                    }
                } else {
                    i99Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                ze9 ze9Var = (ze9) obj;
                if (z) {
                    ze9Var.c.setVisibility(8);
                    break;
                } else {
                    ze9Var.f.setVisibility(8);
                    break;
                }
            case 26:
                if (!z) {
                    ((zu9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 27:
                uea ueaVar = (uea) obj;
                if (animator == ueaVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    ueaVar.J = f3;
                    ueaVar.setShown(f3);
                    if (!z) {
                        ueaVar.setVisibility(8);
                    }
                    ueaVar.b(true);
                    break;
                }
                break;
            case 28:
                pga pgaVar = (pga) obj;
                pgaVar.w = z ? 1.0f : 0.0f;
                if (pgaVar.W) {
                    pgaVar.R.invalidate();
                    break;
                }
                break;
            default:
                tja tjaVar = (tja) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tjaVar.w;
                f = z ? 1.0f : 0.0f;
                tjaVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(m93.g.getInterpolation(tjaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = cn.s(tjaVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * cn.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                tjaVar.R = null;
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
                    ((ev6) obj).Z.setVisibility(0);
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
                i99 i99Var = (i99) obj;
                ProfileActivity profileActivity = i99Var.n;
                c5b c5bVar = profileActivity.X0;
                if (c5bVar != null && !z) {
                    c5bVar.setClickable(true);
                }
                profileActivity.u4(true);
                i99Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                ze9 ze9Var = (ze9) obj;
                ImageView imageView = ze9Var.c;
                fl2 fl2Var = ze9Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    fl2Var.setAlpha(0.0f);
                    fl2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ yp4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public yp4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
