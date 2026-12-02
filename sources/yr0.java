// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
