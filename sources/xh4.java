// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xh4(Object obj, int i, Object obj2, byte b) {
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
                ei4 ei4Var = (ei4) obj2;
                ei4Var.K = i;
                ei4Var.L = 0.0f;
                ((f24) obj).run();
                for (int i2 = 0; i2 < ei4Var.getChildCount(); i2++) {
                    ei4Var.getChildAt(i2).setAlpha(0.0f);
                    ei4Var.getChildAt(i2).setTranslationY(an.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ei4Var.N = ofFloat;
                ofFloat.addUpdateListener(new fh4((Object) this, (byte) 3));
                ofFloat.addListener(new pi2((Object) this, (byte) 27));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(c93.h);
                ofFloat.start();
                break;
            default:
                jr jrVar = (jr) obj2;
                ((pn9) jrVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                jrVar.c = null;
                break;
        }
    }
}
