// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wh2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        ru1 ru1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.C = null;
                    break;
                }
                break;
            case 1:
                qm2 qm2Var = (qm2) obj;
                qm2Var.l = 1.0f;
                rm2 rm2Var = qm2Var.p;
                if (rm2Var.n.contains(qm2Var)) {
                    qm2Var.c.K();
                    pm2 pm2Var = qm2Var.d;
                    if (pm2Var != null) {
                        pm2Var.pause();
                        qm2Var.d.release(null);
                        qm2Var.d = null;
                    }
                    TextureView textureView = qm2Var.e;
                    if (textureView != null) {
                        hm.B2(textureView);
                        qm2Var.e = null;
                    }
                    qm2Var.f = false;
                    rm2Var.n.remove(qm2Var);
                }
                rm2Var.invalidate();
                break;
            case 2:
                jo2 jo2Var = (jo2) obj;
                jo2Var.h = 1.0f;
                jo2Var.invalidate();
                break;
            case 3:
                jz2 jz2Var = (jz2) obj;
                jz2Var.l = 1.0f;
                jz2Var.o = null;
                jz2Var.p = null;
                jz2Var.q = null;
                View view = jz2Var.G;
                if (view != null) {
                    if (jz2Var.h == 0 && jz2Var.F) {
                        view.setVisibility(8);
                    }
                    jz2Var.G.invalidate();
                }
                jz2Var.c = -1;
                break;
            case 4:
                ((CropAreaView) obj).d0 = null;
                break;
            case 5:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 6:
                AnimatorSet[] animatorSetArr2 = ((v73) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 7:
                ih3 ih3Var = (ih3) obj;
                kh3 kh3Var = ih3Var.n;
                kh3Var.h = null;
                boolean z = kh3Var.s;
                jh3[] jh3VarArr = kh3Var.f;
                if (z) {
                    jh3VarArr[1].setVisibility(8);
                } else {
                    jh3 jh3Var = jh3VarArr[0];
                    jh3VarArr[0] = jh3VarArr[1];
                    jh3VarArr[1] = jh3Var;
                    jh3Var.setVisibility(8);
                    kh3Var.x = kh3Var.f[0].f == kh3Var.e.getFirstTabId();
                    kh3Var.e.i(1.0f, kh3Var.f[0].f);
                }
                kh3Var.n = false;
                ih3Var.c = false;
                ih3Var.b = false;
                aVar = ((e) kh3Var).actionBar;
                aVar.setEnabled(true);
                kh3Var.e.setEnabled(true);
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((xh3) obj).P.p = false;
                break;
            case 9:
                bj3 bj3Var = (bj3) obj;
                bj3Var.M.a5(bj3Var.L, 0.0f);
                break;
            case 10:
                bl3 bl3Var = (bl3) obj;
                boolean z2 = bl3Var.H0;
                bl3Var.I0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    bl3Var.F0.setVisibility(8);
                }
                View view2 = bl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 11:
                bl3 bl3Var2 = ((uk3) obj).u0;
                bl3Var2.i3 = null;
                if (!bl3Var2.m3) {
                    al3[] al3VarArr = bl3Var2.f0;
                    al3 al3Var = al3VarArr[0];
                    al3 al3Var2 = al3VarArr[1];
                    al3VarArr[0] = al3Var2;
                    al3VarArr[1] = al3Var;
                    bl3Var2.A0.j(1.0f, al3Var2.h);
                    bl3Var2.p5(false);
                    bl3Var2.F5(-1, true);
                    bl3Var2.f0[0].d.getClass();
                    bl3Var2.f0[1].d.getClass();
                }
                bl3Var2.f0[1].setVisibility(8);
                bl3Var2.j5(true);
                bl3Var2.j3 = false;
                bl3Var2.p3 = false;
                aVar2 = ((e) bl3Var2).actionBar;
                aVar2.setEnabled(true);
                bl3Var2.A0.setEnabled(true);
                bl3Var2.M2(bl3Var2.f0[0]);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((xk3) obj).setScrollEnabled(true);
                break;
            case 13:
                gn3 gn3Var = (gn3) ((fn3) obj).b;
                int i = gn3.L;
                gn3Var.c();
                break;
            case 14:
                gn3 gn3Var2 = (gn3) obj;
                gn3Var2.d = null;
                gn3Var2.e();
                break;
            case 15:
                io3 io3Var = (io3) obj;
                if (io3Var.G0 <= 0.0f && (ru1Var = io3Var.F0) != null && io3Var.H0 == animator) {
                    ru1Var.s0(io3Var.I0);
                    io3Var.F0 = null;
                    break;
                }
                break;
            case 16:
                qv3 qv3Var = (qv3) obj;
                qv3Var.P = false;
                qv3Var.d.setTranslationY(0.0f);
                qv3Var.d.setAlpha(0.0f);
                qv3Var.c(0.0f);
                qv3Var.S = 0.0f;
                qv3Var.j();
                break;
            case 17:
                ((kw3) obj).a.I1 = false;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((jz3) obj).d = null;
                break;
            case 19:
                ((t34) obj).a0 = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((c34) obj).n = null;
                break;
            case 21:
                l44 l44Var = (l44) obj;
                if (l44Var.w == animator) {
                    l44Var.w = null;
                    break;
                }
                break;
            case 22:
                df4 df4Var = (df4) obj;
                FrameLayout frameLayout = df4Var.b;
                b91 b91Var = (b91) df4Var.c;
                if (b91Var.getParent() != null) {
                    frameLayout.removeView(b91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) df4Var.d);
                break;
            case 23:
                ((ih4) obj).a();
                break;
            case 24:
                oo4 oo4Var = (oo4) obj;
                oo4Var.w = 1.0f;
                oo4Var.invalidate();
                break;
            case 25:
                super.onAnimationEnd(animator);
                ku4 ku4Var = ((fu4) obj).b;
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                break;
            case 26:
                cv4 cv4Var = (cv4) ((cn0) obj).c;
                cv4Var.G.setVisibility(8);
                cv4Var.d.setVisibility(8);
                break;
            case 27:
                ((xx4) obj).b.v1.setVisibility(8);
                break;
            case 28:
                db5 db5Var = ((ga5) obj).o;
                db5 db5Var2 = db5.s5;
                db5Var.S0();
                db5Var.b.invalidate();
                db5Var.J1.invalidate();
                if (db5Var.l2) {
                    db5Var.l2 = false;
                    db5Var.E0(true);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                ta5 ta5Var = (ta5) obj;
                ta5Var.G = null;
                db5 db5Var3 = ta5Var.L;
                db5Var3.J1.invalidate();
                db5Var3.T3.invalidate();
                db5Var3.b.invalidate();
                db5Var3.G1();
                ta5Var.H.clear();
                ta5Var.I.clear();
                break;
        }
    }
}
