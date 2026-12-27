// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wcb(Object obj, byte b) {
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
                zcb zcbVar = (zcb) obj;
                zcbVar.I = 1.0f;
                zcbVar.J = -1;
                ycb ycbVar = zcbVar.L;
                if (ycbVar != null && (z = ycbVar.l) && z) {
                    ycbVar.l = false;
                    ycbVar.b();
                }
                zcbVar.K = null;
                break;
            case 1:
                yk2 yk2Var = ((kib) obj).c;
                yk2Var.setScaleX(1.0f);
                yk2Var.setScaleY(1.0f);
                break;
            case 2:
                ((elb) obj).e0.setVisibility(8);
                break;
            case 3:
                bmb bmbVar = (bmb) obj;
                bmbVar.setCategoriesShownT(((Float) bmbVar.A3.getAnimatedValue()).floatValue());
                bmbVar.A3 = null;
                break;
            case 4:
                bob bobVar = (bob) obj;
                bobVar.v1.setVisibility(8);
                bobVar.y1.setImageDrawable(null);
                break;
            case 5:
                int i = 0;
                while (true) {
                    gf5[] gf5VarArr = (gf5[]) obj;
                    if (i >= gf5VarArr.length) {
                        break;
                    } else {
                        gf5 gf5Var = gf5VarArr[i];
                        if (gf5Var != null) {
                            gf5Var.c = false;
                        }
                        i++;
                    }
                }
            case 6:
                super.onAnimationEnd(animator);
                ((lob) obj).L = null;
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                pqb pqbVar = (pqb) obj;
                pqbVar.M = false;
                pqbVar.L = 0.0f;
                pqbVar.invalidate();
                pqbVar.requestLayout();
                pqbVar.O.requestLayout();
                break;
            case 9:
                ((ktb) obj).R = false;
                break;
            case 10:
                itb itbVar = (itb) obj;
                itbVar.setTranslationY(0.0f);
                itbVar.d = null;
                break;
            case 11:
                ((iyb) obj).e = false;
                break;
            case 12:
                ((eqd) obj).setVisibility(4);
                break;
            case 13:
                fsd fsdVar = (fsd) obj;
                if (fsdVar.J == animator) {
                    fsdVar.J = null;
                    fsdVar.x = null;
                    fsdVar.H = -1;
                    fsdVar.I = 1.0f;
                    fsdVar.getTextView().setAlpha(1.0f);
                    fsdVar.requestLayout();
                    fsdVar.invalidate();
                    break;
                }
                break;
            case 14:
                jud judVar = ((ytd) obj).a;
                if (!judVar.u1.a()) {
                    judVar.W1.setVisibility(8);
                    break;
                }
                break;
            case 15:
                super.onAnimationEnd(animator);
                ds3 ds3Var = (ds3) ((jb) obj).b;
                ((lud) ds3Var.b).getTransitionParams().e();
                ((lud) ds3Var.b).getTransitionParams().h = false;
                ((lud) ds3Var.b).getTransitionParams().N1 = 1.0f;
                break;
            case 16:
                ((n1e) obj).setVisibility(8);
                break;
            case 17:
                super.onAnimationEnd(animator);
                ((y1e) obj).d = null;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((s3e) obj).setScrollEnabled(true);
                break;
            case 19:
                dd ddVar = ((h5e) obj).f;
                ddVar.setScaleX(1.0f);
                ddVar.setScaleY(1.0f);
                ddVar.invalidate();
                break;
            case 20:
                l5e l5eVar = (l5e) obj;
                l5eVar.P = 1.0f;
                l5eVar.h.invalidate();
                break;
            case 21:
                ((m6e) obj).S = null;
                break;
            case 22:
                ((nae) obj).P = null;
                break;
            case 23:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 24:
                zee zeeVar = (zee) obj;
                if (zeeVar.a.getTag() == null) {
                    zeeVar.a.setVisibility(4);
                    break;
                }
                break;
            case 25:
                super.onAnimationEnd(animator);
                vge vgeVar = (vge) obj;
                vgeVar.b = 0.0f;
                vgeVar.setTranslationY(0.0f);
                vgeVar.a = null;
                break;
            case 26:
                che cheVar = (che) obj;
                cheVar.d = null;
                cheVar.a = null;
                cheVar.b = false;
                cheVar.f.c.setAllowDrawCursor(true);
                break;
            case 27:
                ime imeVar = (ime) ((rp2) obj).b;
                imeVar.N = true;
                imeVar.invalidate();
                break;
            case 28:
                epe epeVar = (epe) obj;
                epeVar.N = false;
                epeVar.setEnabled(true);
                dpe dpeVar = epeVar.H;
                if (dpeVar != null) {
                    dpeVar.a(1.0f);
                }
                epeVar.invalidate();
                break;
            case 29:
                upe upeVar = (upe) obj;
                upeVar.i = false;
                upeVar.l.setAlpha(35);
                upeVar.k.setAlpha(e38.m1);
                upeVar.j.setAlpha(35);
                upeVar.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 7:
                super.onAnimationStart(animator);
                zv9 zv9Var = (zv9) this.b;
                qj9 qj9Var = ((qpb) ((ArrayList) zv9Var.d).get(zv9Var.c)).c;
                qj9Var.P = 2;
                qj9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
