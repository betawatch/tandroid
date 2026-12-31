// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ws0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ ws0(zs0 zs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = zs0Var;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        zs0 zs0Var = this.b;
        switch (b) {
            case 0:
                zs0Var.c.postOnAnimation(new ws0(zs0Var, animatorSet, (byte) 1));
                break;
            default:
                if (zs0Var.y == animatorSet) {
                    animatorSet.start();
                    break;
                }
                break;
        }
    }
}
