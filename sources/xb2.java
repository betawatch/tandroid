// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;

    public /* synthetic */ xb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                ec2Var.Q5.O0 = true;
                ec2Var.invalidate();
                break;
            default:
                ec2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
