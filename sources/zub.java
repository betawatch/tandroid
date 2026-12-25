// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class zub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bvb b;

    public /* synthetic */ zub(bvb bvbVar, byte b) {
        this.a = b;
        this.b = bvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bvb bvbVar = this.b;
        switch (b) {
            case 0:
                nvb nvbVar = bvbVar.m0;
                nvbVar.b0 = 0.0f;
                nvbVar.V();
                break;
            default:
                nvb nvbVar2 = bvbVar.m0;
                nvbVar2.a0 = 0.0f;
                nvbVar2.d0 = 0.0f;
                nvbVar2.V();
                break;
        }
    }
}
