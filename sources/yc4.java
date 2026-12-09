// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yc4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yc4(Object obj, int i, Object obj2, byte b) {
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
                fd4 fd4Var = (fd4) obj2;
                fd4Var.H = i;
                fd4Var.I = 0.0f;
                ((ux3) obj).run();
                for (int i2 = 0; i2 < fd4Var.getChildCount(); i2++) {
                    fd4Var.getChildAt(i2).setAlpha(0.0f);
                    fd4Var.getChildAt(i2).setTranslationY(bm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new gc4((Object) this, (byte) 3));
                ofFloat.addListener(new ni2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(t63.h);
                ofFloat.start();
                break;
            default:
                jq jqVar = (jq) obj2;
                ((hf9) jqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                jqVar.c = null;
                break;
        }
    }
}
