// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final Object c;

    public zh4(View view) {
        this.a = (byte) 7;
        this.c = view;
        this.b = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                vj4 vj4Var = (vj4) obj;
                AnimatorSet animatorSet = vj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vj4Var.l1 = null;
                    break;
                }
                break;
            case 6:
                ((rg5) obj).h = null;
                break;
            case 8:
                ww5 ww5Var = (ww5) obj;
                AnimatorSet animatorSet2 = ww5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ww5Var.N1 = null;
                    break;
                }
                break;
            case 20:
                cd8 cd8Var = (cd8) obj;
                AnimatorSet animatorSet3 = cd8Var.L;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cd8Var.L = null;
                    break;
                }
                break;
            case 21:
                je8 je8Var = (je8) obj;
                if (animator.equals(je8Var.l0)) {
                    je8Var.l0 = null;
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
        ej1 ej1Var;
        byte b = this.a;
        byte b2 = 1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ai4 ai4Var = (ai4) obj;
                ai4Var.s = z ? 1.0f : 0.0f;
                ai4Var.invalidate();
                break;
            case 1:
                vj4 vj4Var = (vj4) obj;
                AnimatorSet animatorSet = vj4Var.l1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        vj4Var.m1.setVisibility(4);
                    }
                    vj4Var.l1 = null;
                    break;
                }
                break;
            case 2:
                dq4 dq4Var = (dq4) obj;
                dq4Var.n = z ? 1.0f : 0.0f;
                dq4Var.invalidate();
                break;
            case 3:
                if (!z) {
                    ((rw4) obj).J.setVisibility(8);
                    break;
                }
                break;
            case 4:
                dd5 dd5Var = (dd5) obj;
                dd5Var.F4 = null;
                dd5Var.D1.getSubtitleTextView().setTranslationY(z ? 0.0f : ol.M(20.0f));
                break;
            case 5:
                le5 le5Var = (le5) obj;
                je5 je5Var = le5Var.a;
                if (!le5Var.H) {
                    float f = z ? 1.0f : 0.0f;
                    le5Var.d0 = f;
                    le5Var.W.setPinnedProgress(f);
                    je5Var.setScaleX(1.0f - (le5Var.d0 * 0.6f));
                    je5Var.setScaleY(1.0f - (le5Var.d0 * 0.6f));
                    if (le5Var.Y) {
                        le5Var.j();
                        break;
                    }
                }
                break;
            case 6:
                rg5 rg5Var = (rg5) obj;
                if (rg5Var.h != null && (ej1Var = rg5Var.f) != null) {
                    if (z) {
                        ej1Var.setVisibility(4);
                    } else {
                        rg5Var.n.setVisibility(4);
                    }
                    rg5Var.h = null;
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((View) obj).setVisibility(z ? 8 : 4);
                break;
            case 8:
                ww5 ww5Var = (ww5) obj;
                AnimatorSet animatorSet2 = ww5Var.N1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ww5Var.O1.setVisibility(4);
                    }
                    ww5Var.N1 = null;
                    break;
                }
                break;
            case 9:
                gx5 gx5Var = (gx5) obj;
                gx5Var.X1 = z ? 1.0f : 0.0f;
                gx5Var.b.invalidate();
                if (!z) {
                    gx5Var.L1.setVisibility(8);
                    break;
                }
                break;
            case 10:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                if (z) {
                    limitPreviewView.k0 = false;
                }
                Runnable runnable = limitPreviewView.l0;
                if (runnable != null) {
                    ol.r(runnable);
                    limitPreviewView.l0.run();
                    break;
                }
                break;
            case 11:
                aa8 aa8Var = (aa8) obj;
                aa8Var.c.setAlpha(z ? 0.0f : 1.0f);
                aa8Var.a.setAlpha(z ? 0.0f : 0.5f);
                aa8Var.invalidate();
                break;
            case 12:
                rl6 rl6Var = (rl6) obj;
                if (!z) {
                    rl6Var.W.setVisibility(4);
                }
                AnimatorSet animatorSet3 = rl6Var.M;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rl6Var.M = null;
                    break;
                }
                break;
            case 13:
                u97 u97Var = (u97) obj;
                if (u97Var.getParent() != null) {
                    ((ViewGroup) u97Var.getParent()).removeView(u97Var);
                }
                lt1 lt1Var = (lt1) u97Var;
                w87 w87Var = lt1Var.I.x5;
                if (w87Var != null) {
                    w87Var.x = null;
                }
                if (z) {
                    ol.e3(new kt1(lt1Var, b2), 15L);
                    break;
                }
                break;
            case 14:
                o97 o97Var = (o97) obj;
                o97Var.Q = null;
                o97Var.g(z, false);
                break;
            case 15:
                bh7 bh7Var = (bh7) obj;
                bh7Var.e = z ? 1.0f : 0.0f;
                bh7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    bh7Var.c[i].setTranslationX(ol.V1(bh7Var.e, 0, -ol.M(62.0f)));
                    bh7Var.c[i].setVisibility((i == 1) == z ? 0 : 8);
                    bh7Var.c[i].setAlpha(ol.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, bh7Var.e));
                    bh7Var.d[i].setTranslationX(ol.V1(bh7Var.e, 0, -ol.M(62.0f)));
                    bh7Var.d[i].setVisibility((i == 1) == z ? 0 : 8);
                    bh7Var.d[i].setAlpha(ol.S1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, bh7Var.e));
                    i++;
                }
                break;
            case 16:
                if (!z) {
                    ((nn7) obj).b.setVisibility(8);
                    break;
                }
                break;
            case 17:
                b28 b28Var = (b28) obj;
                if (!z) {
                    b28Var.T1.setVisibility(8);
                    b28Var.T1.k();
                    break;
                }
                break;
            case 18:
                if (!z) {
                    ((PasscodeActivity) obj).w.setVisibility(8);
                    break;
                }
                break;
            case 19:
                d48 d48Var = (d48) obj;
                TextView textView = d48Var.x;
                b6 b6Var = d48Var.e;
                float f2 = z ? 1.0f : 0.0f;
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, f2));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, f2));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, f2));
                textView.setScaleX(ol.S1(1.0f, 0.9f, f2));
                textView.setScaleY(ol.S1(1.0f, 0.9f, f2));
                textView.setAlpha(ol.S1(1.0f, 0.0f, f2));
                d48Var.s.setAlpha(ol.S1(0.0f, 1.0f, f2));
                break;
            case 20:
                cd8 cd8Var = (cd8) obj;
                AnimatorSet animatorSet4 = cd8Var.L;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    cd8Var.L = null;
                    if (!z) {
                        cd8Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 21:
                je8 je8Var = (je8) obj;
                if (animator.equals(je8Var.l0)) {
                    if (!z) {
                        je8Var.a0.setVisibility(4);
                        je8Var.b0.setVisibility(4);
                    }
                    je8Var.l0 = null;
                    break;
                }
                break;
            case 22:
                tj8 tj8Var = (tj8) obj;
                ((zn2) tj8Var).E.n1.e();
                if (z) {
                    tj8Var.x.accept(Integer.valueOf(tj8Var.s));
                }
                if (tj8Var.getParent() != null) {
                    ((ViewGroup) tj8Var.getParent()).removeView(tj8Var);
                    break;
                }
                break;
            case 23:
                ((on8) obj).F = z ? 1.0f : 0.0f;
                break;
            case 24:
                tp8 tp8Var = (tp8) obj;
                tp8Var.P = z ? 1.0f : 0.0f;
                tp8Var.f.invalidate();
                rp8 rp8Var = tp8Var.h;
                if (rp8Var != null) {
                    rp8Var.invalidate();
                    break;
                }
                break;
            case 25:
                hx8 hx8Var = (hx8) obj;
                ProfileActivity profileActivity = hx8Var.n;
                if (hx8Var.h) {
                    hra hraVar = profileActivity.U0;
                    if (hraVar != null) {
                        hraVar.setClickable(false);
                    }
                } else {
                    hx8Var.setVisibility(8);
                }
                RectF rectF = ProfileActivity.Z6;
                profileActivity.i4(false);
                break;
            case 26:
                q29 q29Var = (q29) obj;
                if (!z) {
                    q29Var.f.setVisibility(8);
                    break;
                } else {
                    q29Var.c.setVisibility(8);
                    break;
                }
            case 27:
                if (!z) {
                    ((xi9) obj).x.setVisibility(8);
                    break;
                }
                break;
            case 28:
                z1a z1aVar = (z1a) obj;
                if (animator == z1aVar.H) {
                    float f3 = z ? 1.0f : 0.0f;
                    z1aVar.G = f3;
                    z1aVar.setShown(f3);
                    if (!z) {
                        z1aVar.setVisibility(8);
                    }
                    z1aVar.b(true);
                    break;
                }
                break;
            default:
                u3a u3aVar = (u3a) obj;
                u3aVar.w = z ? 1.0f : 0.0f;
                if (u3aVar.T) {
                    u3aVar.O.invalidate();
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
            case 12:
                if (z) {
                    ((rl6) obj).W.setVisibility(0);
                    break;
                }
                break;
            case 18:
                if (z) {
                    ((PasscodeActivity) obj).w.setVisibility(0);
                    break;
                }
                break;
            case 25:
                hx8 hx8Var = (hx8) obj;
                ProfileActivity profileActivity = hx8Var.n;
                hra hraVar = profileActivity.U0;
                if (hraVar != null && !z) {
                    hraVar.setClickable(true);
                }
                profileActivity.X3(true);
                hx8Var.setVisibility(0);
                profileActivity.i4(false);
                break;
            case 26:
                q29 q29Var = (q29) obj;
                ImageView imageView = q29Var.c;
                di2 di2Var = q29Var.f;
                if (!z) {
                    imageView.setAlpha(0.0f);
                    imageView.setVisibility(0);
                    break;
                } else {
                    di2Var.setAlpha(0.0f);
                    di2Var.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ zh4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public zh4(View view, boolean z) {
        this.a = (byte) 7;
        this.c = view;
        this.b = z;
    }
}
