// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y7b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7b b;

    public /* synthetic */ y7b(z7b z7bVar, byte b) {
        this.a = b;
        this.b = z7bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z7b z7bVar = this.b;
        switch (b) {
            case 0:
                z7bVar.s.setVisibility(8);
                break;
            case 1:
                z7bVar.s.setVisibility(8);
                break;
            default:
                z7bVar.s.setVisibility(8);
                break;
        }
    }
}
