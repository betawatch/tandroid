// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y3c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ a4c c;

    public /* synthetic */ y3c(a4c a4cVar, int i, byte b) {
        this.a = b;
        this.c = a4cVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        a4c a4cVar = this.c;
        switch (b) {
            case 0:
                a4cVar.r = 0;
                a4cVar.setBackgroundColor(i);
                a4cVar.invalidate();
                break;
            default:
                a4cVar.setBackgroundColor(i);
                a4cVar.r = 0;
                a4cVar.invalidate();
                break;
        }
    }
}
