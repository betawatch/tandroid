// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd3 b;

    public /* synthetic */ xc3(fd3 fd3Var, zc9 zc9Var, byte b) {
        this.a = b;
        this.b = fd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fd3 fd3Var = this.b;
        switch (b) {
            case 0:
                fd3Var.Q();
                break;
            default:
                fd3Var.M();
                break;
        }
    }
}
