// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yh4(Object obj, int i, Object obj2, byte b) {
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
                fi4 fi4Var = (fi4) obj2;
                fi4Var.K = i;
                fi4Var.L = 0.0f;
                ((g24) obj).run();
                for (int i2 = 0; i2 < fi4Var.getChildCount(); i2++) {
                    fi4Var.getChildAt(i2).setAlpha(0.0f);
                    fi4Var.getChildAt(i2).setTranslationY(an.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fi4Var.N = ofFloat;
                ofFloat.addUpdateListener(new gh4((Object) this, (byte) 3));
                ofFloat.addListener(new qi2((Object) this, (byte) 27));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(d93.h);
                ofFloat.start();
                break;
            default:
                jr jrVar = (jr) obj2;
                ((oo9) jrVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                jrVar.c = null;
                break;
        }
    }
}
