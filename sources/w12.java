// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w12(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                o22 o22Var = (o22) obj2;
                o22Var.v2.setAlpha(0.0f);
                o22Var.v2.setTranslationY(hm.L(78.0f) + i);
                z12 z12Var = o22Var.Y1;
                g22 g22Var = o22Var.v2;
                Float valueOf = Float.valueOf(1.0f);
                z12Var.getClass();
                z12Var.a(g22Var, valueOf);
                o22Var.U2.setAlpha(0.0f);
                qsa qsaVar = new qsa((Object) o22Var.w2, (zl4) qsa.p, 0.0f);
                qsaVar.m.a(0.75f);
                qsaVar.m.b(500.0f);
                qsaVar.b(new h20(this, (byte) 3));
                qsaVar.a(new x21(this, (vr0) obj, (byte) 2));
                o22Var.q3 = qsaVar;
                qsaVar.h();
                break;
            default:
                kq kqVar = (kq) obj2;
                ((u99) kqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                kqVar.c = null;
                break;
        }
    }
}
