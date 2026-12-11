// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ vs0(zs0 zs0Var, AnimatorSet animatorSet, byte b) {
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
                zs0Var.c.postOnAnimation(new vs0(zs0Var, animatorSet, (byte) 1));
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
