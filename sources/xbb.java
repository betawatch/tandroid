// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                acb acbVar = (acb) obj;
                acbVar.I = 1.0f;
                acbVar.J = -1;
                zbb zbbVar = acbVar.L;
                if (zbbVar != null && (z = zbbVar.l) && z) {
                    zbbVar.l = false;
                    zbbVar.b();
                }
                acbVar.K = null;
                break;
            case 1:
                xk2 xk2Var = ((lhb) obj).c;
                xk2Var.setScaleX(1.0f);
                xk2Var.setScaleY(1.0f);
                break;
            case 2:
                ((fkb) obj).e0.setVisibility(8);
                break;
            case 3:
                clb clbVar = (clb) obj;
                clbVar.setCategoriesShownT(((Float) clbVar.A3.getAnimatedValue()).floatValue());
                clbVar.A3 = null;
                break;
            case 4:
                cnb cnbVar = (cnb) obj;
                cnbVar.v1.setVisibility(8);
                cnbVar.y1.setImageDrawable(null);
                break;
            case 5:
                int i = 0;
                while (true) {
                    ef5[] ef5VarArr = (ef5[]) obj;
                    if (i >= ef5VarArr.length) {
                        break;
                    } else {
                        ef5 ef5Var = ef5VarArr[i];
                        if (ef5Var != null) {
                            ef5Var.c = false;
                        }
                        i++;
                    }
                }
            case 6:
                super.onAnimationEnd(animator);
                ((mnb) obj).L = null;
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                qpb qpbVar = (qpb) obj;
                qpbVar.M = false;
                qpbVar.L = 0.0f;
                qpbVar.invalidate();
                qpbVar.requestLayout();
                qpbVar.O.requestLayout();
                break;
            case 9:
                ((lsb) obj).R = false;
                break;
            case 10:
                jsb jsbVar = (jsb) obj;
                jsbVar.setTranslationY(0.0f);
                jsbVar.d = null;
                break;
            case 11:
                ((cxb) obj).e = false;
                break;
            case 12:
                ((vod) obj).setVisibility(4);
                break;
            case 13:
                wqd wqdVar = (wqd) obj;
                if (wqdVar.J == animator) {
                    wqdVar.J = null;
                    wqdVar.x = null;
                    wqdVar.H = -1;
                    wqdVar.I = 1.0f;
                    wqdVar.getTextView().setAlpha(1.0f);
                    wqdVar.requestLayout();
                    wqdVar.invalidate();
                    break;
                }
                break;
            case 14:
                atd atdVar = ((psd) obj).a;
                if (!atdVar.u1.a()) {
                    atdVar.W1.setVisibility(8);
                    break;
                }
                break;
            case 15:
                super.onAnimationEnd(animator);
                cs3 cs3Var = (cs3) ((jb) obj).b;
                ((ctd) cs3Var.b).getTransitionParams().e();
                ((ctd) cs3Var.b).getTransitionParams().h = false;
                ((ctd) cs3Var.b).getTransitionParams().N1 = 1.0f;
                break;
            case 16:
                ((b0e) obj).setVisibility(8);
                break;
            case 17:
                super.onAnimationEnd(animator);
                ((l0e) obj).d = null;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((f2e) obj).setScrollEnabled(true);
                break;
            case 19:
                dd ddVar = ((u3e) obj).f;
                ddVar.setScaleX(1.0f);
                ddVar.setScaleY(1.0f);
                ddVar.invalidate();
                break;
            case 20:
                y3e y3eVar = (y3e) obj;
                y3eVar.P = 1.0f;
                y3eVar.h.invalidate();
                break;
            case 21:
                ((a5e) obj).S = null;
                break;
            case 22:
                ((b9e) obj).P = null;
                break;
            case 23:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 24:
                nde ndeVar = (nde) obj;
                if (ndeVar.a.getTag() == null) {
                    ndeVar.a.setVisibility(4);
                    break;
                }
                break;
            case 25:
                super.onAnimationEnd(animator);
                jfe jfeVar = (jfe) obj;
                jfeVar.b = 0.0f;
                jfeVar.setTranslationY(0.0f);
                jfeVar.a = null;
                break;
            case 26:
                qfe qfeVar = (qfe) obj;
                qfeVar.d = null;
                qfeVar.a = null;
                qfeVar.b = false;
                qfeVar.f.c.setAllowDrawCursor(true);
                break;
            case 27:
                tke tkeVar = (tke) ((qp2) obj).b;
                tkeVar.N = true;
                tkeVar.invalidate();
                break;
            case 28:
                pne pneVar = (pne) obj;
                pneVar.N = false;
                pneVar.setEnabled(true);
                one oneVar = pneVar.H;
                if (oneVar != null) {
                    oneVar.a(1.0f);
                }
                pneVar.invalidate();
                break;
            case 29:
                foe foeVar = (foe) obj;
                foeVar.i = false;
                foeVar.l.setAlpha(35);
                foeVar.k.setAlpha(q28.m1);
                foeVar.j.setAlpha(35);
                foeVar.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 7:
                super.onAnimationStart(animator);
                av9 av9Var = (av9) this.b;
                qi9 qi9Var = ((qob) ((ArrayList) av9Var.d).get(av9Var.c)).c;
                qi9Var.P = 2;
                qi9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
