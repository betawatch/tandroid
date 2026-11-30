// default package

import android.animation.AnimatorSet;
import java.util.LinkedList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y11 implements zs3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zs3
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fv0 fv0Var = (fv0) obj;
                ((a21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    fv0Var.run();
                    break;
                }
                break;
            case 1:
                qn1 qn1Var = (qn1) obj;
                AnimatorSet animatorSet = ((s12) obj2).A0;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    qn1Var.run();
                    break;
                }
                break;
            case 2:
                s12 s12Var = (s12) ((a12) obj2).d;
                s12Var.w2.setTranslationY(0.0f);
                s12Var.w2.m(s12Var.i4);
                s12Var.X0.g();
                s12Var.b.invalidate();
                ((vq0) obj).run();
                s12Var.L1(0);
                break;
            case 3:
                n22 n22Var = (n22) obj2;
                Runnable runnable = (Runnable) obj;
                if (hsaVar == n22Var.H) {
                    n22Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = n22Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = n22Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = n22Var.s;
                        n22Var.s = true;
                        n22Var.setOffsetY(f3);
                        n22Var.h = -1.0f;
                        n22Var.s = z2;
                    }
                    n22Var.n = -2.1474836E9f;
                    break;
                }
                break;
            case 4:
                ((ww4) obj2).b(0.0f);
                ((lm4) obj).run();
                break;
            case 5:
                e18 e18Var = (e18) obj2;
                pi7 pi7Var = (pi7) obj;
                LinkedList linkedList = e18Var.V;
                e18Var.U = null;
                pi7Var.C = null;
                pi7Var.x();
                if (!z) {
                    pi7Var.h = 1.0f;
                    pi7Var.x();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        e18Var.W.poll();
                        break;
                    }
                }
                break;
            case 6:
                oaa oaaVar = (oaa) obj2;
                hsa hsaVar2 = (hsa) obj;
                if (!z) {
                    oaaVar.z.remove(hsaVar2);
                    hsaVar.d();
                    break;
                }
                break;
            default:
                lx1 lx1Var = (lx1) obj2;
                hsa hsaVar3 = (hsa) obj;
                if (!z) {
                    lx1Var.z.remove(hsaVar3);
                    hsaVar.d();
                    break;
                } else {
                    lx1Var.getClass();
                    break;
                }
        }
    }
}
