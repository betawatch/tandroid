// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
