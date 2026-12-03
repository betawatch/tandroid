// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z81 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public z81(z42 z42Var, ad9 ad9Var) {
        this.a = (byte) 28;
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((w62) this.b).a.d0 = null;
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
            case 1:
                ((lb1) obj).x = null;
                break;
            case 2:
                pc1 pc1Var = ((jc1) obj).h0;
                if (pc1Var.g0 == animator) {
                    pc1Var.g0 = null;
                    pc1Var.f.getEditText().setScrollY(pc1Var.c0);
                    break;
                }
                break;
            case 3:
                xg1 xg1Var = (xg1) ((y) obj).b;
                if (animator.equals(xg1Var.S)) {
                    xg1Var.S = null;
                    break;
                }
                break;
            case 4:
                xg1 xg1Var2 = (xg1) obj;
                if (animator.equals(xg1Var2.S)) {
                    xg1Var2.S = null;
                    break;
                }
                break;
            case 5:
                ((uh1) obj).I.setVisibility(8);
                break;
            case 6:
                xi1 xi1Var = (xi1) obj;
                hi1 hi1Var = xi1Var.n0;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) xi1Var.n0.getParent()).removeView(xi1Var.n0);
                    }
                    xi1Var.n0 = null;
                }
                xi1Var.p0 = null;
                super.onAnimationEnd(animator);
                break;
            case 7:
                eq1 eq1Var = (eq1) obj;
                if (eq1Var.a) {
                    eq1Var.d.setTranslationY(0.0f);
                }
                if (eq1Var.b) {
                    eq1Var.e.setTranslationY(0.0f);
                }
                if (eq1Var.f) {
                    eq1Var.h.setTranslationY(0.0f);
                }
                af0 af0Var = eq1Var.c;
                if (af0Var != null) {
                    af0Var.setTranslationY(0.0f);
                }
                eq1Var.n.W2[1] = null;
                break;
            case 8:
                ns1 ns1Var = (ns1) obj;
                ns1Var.setAnimatedTop(0);
                View view = ns1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + ns1Var.I2);
                }
                ns1Var.c8.O9 = null;
                break;
            case 9:
                iu1 iu1Var = (iu1) ((v5) obj).c;
                r rVar = iu1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    iu1Var.c.R.q3.m();
                    iu1Var.c.R.q3.setVisibility(4);
                    break;
                }
                break;
            case 10:
                iu1 iu1Var2 = (iu1) obj;
                ku1 ku1Var = iu1Var2.c;
                ArrayList arrayList = ku1Var.R.F6;
                ld2 ld2Var = iu1Var2.b;
                arrayList.remove(ld2Var);
                View view2 = ku1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    ku1Var.R.A0.invalidate();
                }
                ld2Var.setAlpha(1.0f);
                ld2Var.getTransitionParams().y0 = false;
                break;
            case 11:
                ((zy1) obj).f.c0.setVisibility(8);
                break;
            case 12:
                ((c02) obj).g0 = 1.0f;
                break;
            case 13:
                ((w22) ((u12) obj).d).A0.setVisibility(8);
                break;
            case 14:
                ((x12) obj).d.B0.setVisibility(8);
                break;
            case 15:
                ((r32) obj).T.setVisibility(8);
                break;
            case 16:
                super.onAnimationEnd(animator);
                c52 c52Var = (c52) obj;
                c52Var.L.setVisibility(8);
                c52Var.d.e.g();
                c52Var.J = (byte) 0;
                q42 q42Var = c52Var.K;
                q42Var.setAlpha(1.0f);
                q42Var.setScaleX(1.0f);
                q42Var.setScaleY(1.0f);
                q42Var.setTranslationX(0.0f);
                q42Var.invalidate();
                break;
            case 17:
                c52 c52Var2 = ((b52) obj).Y;
                if (c52Var2.T.getTag() == null) {
                    c52Var2.T.setVisibility(4);
                }
                c52Var2.U = null;
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    break;
                }
                break;
            case 19:
                o72 o72Var = (o72) obj;
                p72 p72Var = o72Var.Q;
                p72Var.V = null;
                p72Var.W = false;
                o72Var.invalidate();
                break;
            case 20:
                m72 m72Var = (m72) obj;
                m72Var.b.R = true;
                m72Var.O.z.invalidate();
                break;
            case 21:
                j92 j92Var = (j92) obj;
                if (j92Var.c0 == animator) {
                    j92Var.c0 = null;
                    j92Var.a0 = false;
                    j92Var.setListTopProgress(1.0f);
                    break;
                }
                break;
            case 22:
                ((ha2) obj).w.setVisibility(4);
                break;
            case 23:
                n87 n87Var = (n87) obj;
                n87Var.j = false;
                n87Var.i = false;
                break;
            case 24:
                qe2 qe2Var = (qe2) obj;
                qe2Var.M = 0.0f;
                qe2Var.L = 1.0f;
                wr1 wr1Var = qe2Var.b0;
                if (wr1Var != null) {
                    wr1Var.invalidate();
                }
                qe2Var.U.invalidate();
                ap1 ap1Var = qe2Var.Z;
                if (ap1Var != null) {
                    ap1Var.run();
                    qe2Var.Z = null;
                    break;
                }
                break;
            case 25:
                mf2 mf2Var = (mf2) obj;
                mf2Var.setVisibility(8);
                lf2 lf2Var = mf2Var.b;
                if (lf2Var != null) {
                    mf2Var.removeView(lf2Var);
                    mf2Var.b = null;
                }
                mf2Var.e = null;
                break;
            case 26:
                eg2 eg2Var = (eg2) obj;
                rwb rwbVar = eg2Var.G1;
                if (rwbVar != null) {
                    if (rwbVar.getParent() != null) {
                        ((ViewGroup) eg2Var.G1.getParent()).removeView(eg2Var.G1);
                    }
                    eg2Var.G1 = null;
                }
                eg2Var.I1 = null;
                super.onAnimationEnd(animator);
                break;
            case 27:
                rwb rwbVar2 = (rwb) obj;
                rwbVar2.c = null;
                rwbVar2.a.setShader(null);
                rwbVar2.n = null;
                rwbVar2.r = null;
                rwbVar2.setImageDrawable(null);
                ol.C2(rwbVar2);
                break;
            case 28:
                z42 z42Var = (z42) obj;
                ln4 ln4Var = z42Var.b;
                ln4Var.setAlpha(1.0f);
                ad9.w0(ln4Var);
                ((rh2) z42Var.d).c.removeView(ln4Var);
                break;
            case 29:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.H = null;
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                j91 j91Var = (j91) this.b;
                for (int i = 0; i < j91Var.b.getChildCount(); i++) {
                    g91 g91Var = (g91) j91Var.b.getChildAt(i);
                    int i2 = j91Var.Q;
                    int i3 = j91Var.R;
                    int i4 = g91.E;
                    g91Var.c(i2, i3);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ z81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
