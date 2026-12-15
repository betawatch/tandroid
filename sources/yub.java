// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ avb c;

    public /* synthetic */ yub(avb avbVar, int i, byte b) {
        this.a = b;
        this.c = avbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        avb avbVar = this.c;
        switch (b) {
            case 0:
                avbVar.r = 0;
                avbVar.setBackgroundColor(i);
                avbVar.invalidate();
                break;
            default:
                avbVar.setBackgroundColor(i);
                avbVar.r = 0;
                avbVar.invalidate();
                break;
        }
    }
}
