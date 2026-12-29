// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ynf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aof b;

    public /* synthetic */ ynf(aof aofVar, byte b) {
        this.a = b;
        this.b = aofVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aof aofVar = this.b;
        switch (b) {
            case 0:
                aofVar.r = 0;
                aofVar.invalidate();
                break;
            default:
                aofVar.s = 0;
                aofVar.invalidate();
                break;
        }
    }
}
