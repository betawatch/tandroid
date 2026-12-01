// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zgb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bhb b;

    public /* synthetic */ zgb(bhb bhbVar, byte b) {
        this.a = b;
        this.b = bhbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bhb bhbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar = bhbVar.y0;
                nhbVar.Y = 0.0f;
                nhbVar.V();
                break;
            default:
                nhb nhbVar2 = bhbVar.y0;
                nhbVar2.X = 0.0f;
                nhbVar2.a0 = 0.0f;
                nhbVar2.V();
                break;
        }
    }
}
