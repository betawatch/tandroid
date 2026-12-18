// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z7d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8d b;

    public /* synthetic */ z7d(b8d b8dVar, byte b) {
        this.a = b;
        this.b = b8dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b8d b8dVar = this.b;
        switch (b) {
            case 0:
                b8dVar.r = 0;
                b8dVar.invalidate();
                break;
            default:
                b8dVar.s = 0;
                b8dVar.invalidate();
                break;
        }
    }
}
