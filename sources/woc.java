// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class woc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoc b;

    public /* synthetic */ woc(xoc xocVar, byte b) {
        this.a = b;
        this.b = xocVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xoc xocVar = this.b;
        switch (b) {
            case 0:
                xocVar.b.setVisibility(8);
                break;
            default:
                xocVar.c.setVisibility(8);
                break;
        }
    }
}
