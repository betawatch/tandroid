// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ bcb c;

    public /* synthetic */ zbb(bcb bcbVar, boolean z, byte b) {
        this.a = b;
        this.c = bcbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bcb bcbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    bcbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    bcbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        bcb bcbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    bcbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    bcbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
