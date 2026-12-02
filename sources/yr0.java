// default package

import android.animation.AnimatorSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
