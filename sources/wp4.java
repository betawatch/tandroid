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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public wp4(View view) {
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
                xp4 xp4Var = (xp4) obj;
                AnimatorSet animatorSet = xp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xp4Var.o1 = null;
                    break;
                }
                break;
            case 5:
                ((fp5) obj).h = null;
                break;
            case 7:
                x56 x56Var = (x56) obj;
                AnimatorSet animatorSet2 = x56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    x56Var.Q1 = null;
                    break;
                }
                break;
            case 19:
                yn8 yn8Var = (yn8) obj;
                AnimatorSet animatorSet3 = yn8Var.Q;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yn8Var.Q = null;
                    break;
                }
                break;
            case 20:
                gp8 gp8Var = (gp8) obj;
                if (animator.equals(gp8Var.o0)) {
                    gp8Var.o0 = null;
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
        fl1 fl1Var;
        byte b = this.a;
        Object[] objArr = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                xp4 xp4Var = (xp4) obj;
                AnimatorSet animatorSet = xp4Var.o1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        xp4Var.p1.setVisibility(4);
                    }
                    xp4Var.o1 = null;
                    break;
                }
                break;
            case 1:
                hw4 hw4Var = (hw4) obj;
                hw4Var.n = z ? 1.0f : 0.0f;
                hw4Var.invalidate();
                break;
            case 2:
                if (!z) {
                    ((g35) obj).M.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ul5 ul5Var = (ul5) obj;
                ul5Var.I4 = null;
                ul5Var.G1.getSubtitleTextView().setTranslationY(z ? 0.0f : cn.M(20.0f));
                break;
            case 4:
                bn5 bn5Var = (bn5) obj;
                zm5 zm5Var = bn5Var.a;
                if (!bn5Var.K) {
                    f = z ? 1.0f : 0.0f;
                    bn5Var.g0 = f;
                    bn5Var.Z.setPinnedProgress(f);
                    zm5Var.setScaleX(1.0f - (bn5Var.g0 * 0.6f));
                    zm5Var.setScaleY(1.0f - (bn5Var.g0 * 0.6f));
                    if (bn5Var.b0) {
                        bn5Var.j();
                        break;
                    }
                }
                break;
            case 5:
                fp5 fp5Var = (fp5) obj;
                if (fp5Var.h != null && (fl1Var = fp5Var.f) != null) {
                    if (z) {
                        fl1Var.setVisibility(4);
                    } else {
                        fp5Var.n.setVisibility(4);
                    }
                    fp5Var.h = null;
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 7:
                x56 x56Var = (x56) obj;
                AnimatorSet animatorSet2 = x56Var.Q1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        x56Var.R1.setVisibility(4);
                    }
                    x56Var.Q1 = null;
                    break;
                }
                break;
            case 8:
                h66 h66Var = (h66) obj;
                h66Var.a2 = z ? 1.0f : 0.0f;
                h66Var.b.invalidate();
                if (!z) {
                    h66Var.O1.setVisibility(8);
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
                yk8 yk8Var = (yk8) obj;
                yk8Var.c.setAlpha(z ? 0.0f : 1.0f);
                yk8Var.a.setAlpha(z ? 0.0f : 0.5f);
                yk8Var.invalidate();
                break;
            case 11:
                bv6 bv6Var = (bv6) obj;
                if (!z) {
                    bv6Var.Z.setVisibility(4);
                }
                AnimatorSet animatorSet3 = bv6Var.P;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bv6Var.P = null;
                    break;
                }
                break;
            case 12:
                si7 si7Var = (si7) obj;
                if (si7Var.getParent() != null) {
                    ((ViewGroup) si7Var.getParent()).removeView(si7Var);
                }
                fv1 fv1Var = (fv1) si7Var;
                uh7 uh7Var = fv1Var.L.B5;
                if (uh7Var != null) {
                    uh7Var.x = null;
                }
                if (z) {
                    cn.h3(new ev1(fv1Var, objArr == true ? 1 : 0), 15L);
                    break;
                }
                break;
            case 13:
                mi7 mi7Var = (mi7) obj;
                mi7Var.T = null;
                mi7Var.g(z, false);
                break;
            case 14:
                fq7 fq7Var = (fq7) obj;
                fq7Var.e = z ? 1.0f : 0.0f;
                fq7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    fq7Var.c[i].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    fq7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    fq7Var.c[i].setAlpha(cn.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, fq7Var.e));
                    fq7Var.d[i].setTranslationX(cn.Y1(fq7Var.e, 0, -cn.M(62.0f)));
                    fq7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    fq7Var.d[i].setAlpha(cn.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, fq7Var.e));
                    i++;
                }
                break;
            case 15:
                if (!z) {
                    ((xw7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 16:
                xc8 xc8Var = (xc8) obj;
                if (!z) {
                    xc8Var.F1.setVisibility(8);
                    xc8Var.F1.k();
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
                af8 af8Var = (af8) obj;
                TextView textView = af8Var.x;
                b6 b6Var = af8Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(cn.V1(0.8f, 1.0f, f2));
                b6Var.setScaleY(cn.V1(0.8f, 1.0f, f2));
                b6Var.setAlpha(cn.V1(0.0f, 1.0f, f2));
                textView.setScaleX(cn.V1(1.0f, 0.9f, f2));
                textView.setScaleY(cn.V1(1.0f, 0.9f, f2));
                textView.setAlpha(cn.V1(1.0f, 0.0f, f2));
                af8Var.s.setAlpha(cn.V1(0.0f, 1.0f, f2));
                break;
            case 19:
                yn8 yn8Var = (yn8) obj;
                AnimatorSet animatorSet4 = yn8Var.Q;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yn8Var.Q = null;
                    if (!z) {
                        yn8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 20:
                gp8 gp8Var = (gp8) obj;
                if (animator.equals(gp8Var.o0)) {
                    if (!z) {
                        gp8Var.d0.setVisibility(4);
                        gp8Var.e0.setVisibility(4);
                    }
                    gp8Var.o0 = null;
                    break;
                }
                break;
            case 21:
                nu8 nu8Var = (nu8) obj;
                ((zq2) nu8Var).H.q1.e();
                if (z) {
                    nu8Var.x.accept(Integer.valueOf(nu8Var.s));
                }
                if (nu8Var.getParent() != null) {
                    ((ViewGroup) nu8Var.getParent()).removeView(nu8Var);
                    break;
                }
                break;
            case 22:
                ((ky8) obj).I = z ? 1.0f : 0.0f;
                break;
            case 23:
                r09 r09Var = (r09) obj;
                r09Var.U = z ? 1.0f : 0.0f;
                r09Var.n.invalidate();
                p09 p09Var = r09Var.r;
                if (p09Var != null) {
                    p09Var.invalidate();
                    break;
                }
                break;
            case 24:
                j89 j89Var = (j89) obj;
                ProfileActivity profileActivity = j89Var.n;
                if (j89Var.h) {
                    c4b c4bVar = profileActivity.X0;
                    if (c4bVar != null) {
                        c4bVar.setClickable(false);
                    }
                } else {
                    j89Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            case 25:
                ae9 ae9Var = (ae9) obj;
                if (z) {
                    ae9Var.c.setVisibility(8);
                    break;
                } else {
                    ae9Var.f.setVisibility(8);
                    break;
                }
            case 26:
                if (!z) {
                    ((zt9) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 27:
                uda udaVar = (uda) obj;
                if (animator == udaVar.K) {
                    float f3 = z ? 1.0f : 0.0f;
                    udaVar.J = f3;
                    udaVar.setShown(f3);
                    if (!z) {
                        udaVar.setVisibility(8);
                    }
                    udaVar.b(true);
                    break;
                }
                break;
            case 28:
                qfa qfaVar = (qfa) obj;
                qfaVar.w = z ? 1.0f : 0.0f;
                if (qfaVar.W) {
                    qfaVar.R.invalidate();
                    break;
                }
                break;
            default:
                tia tiaVar = (tia) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tiaVar.w;
                f = z ? 1.0f : 0.0f;
                tiaVar.P = f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(k93.g.getInterpolation(tiaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = cn.s(tiaVar.P, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setTranslationY((1.0f - s) * cn.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2).setAlpha(s);
                }
                tiaVar.R = null;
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
                    ((bv6) obj).Z.setVisibility(0);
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
                j89 j89Var = (j89) obj;
                ProfileActivity profileActivity = j89Var.n;
                c4b c4bVar = profileActivity.X0;
                if (c4bVar != null && !z) {
                    c4bVar.setClickable(true);
                }
                profileActivity.u4(true);
                j89Var.setVisibility(0);
                profileActivity.F4(false);
                break;
            case 25:
                ae9 ae9Var = (ae9) obj;
                ImageView imageView = ae9Var.c;
                dl2 dl2Var = ae9Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    dl2Var.setAlpha(0.0f);
                    dl2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ wp4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public wp4(View view, boolean z) {
        this.a = (byte) 6;
        this.c = view;
        this.b = z;
    }
}
