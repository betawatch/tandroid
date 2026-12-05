// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vab extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xab c;

    public /* synthetic */ vab(xab xabVar, boolean z, byte b) {
        this.a = b;
        this.c = xabVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xab xabVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    xabVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    xabVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xab xabVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    xabVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    xabVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
