// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vtc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtc b;

    public /* synthetic */ vtc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                wtcVar.b.setVisibility(8);
                break;
            default:
                wtcVar.c.setVisibility(8);
                break;
        }
    }
}
