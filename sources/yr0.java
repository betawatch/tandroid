// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ yr0(cs0 cs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = cs0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        cs0 cs0Var = this.b;
        switch (b) {
            case 0:
                cs0Var.c.postOnAnimation(new yr0(cs0Var, animatorSet, (byte) 1));
                break;
            default:
                if (cs0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
