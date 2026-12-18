// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xic extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fjc b;

    public /* synthetic */ xic(fjc fjcVar, byte b) {
        this.a = b;
        this.b = fjcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fjc fjcVar = this.b;
        switch (b) {
            case 0:
                if (fjcVar.e0 == animator) {
                    fjcVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (fjcVar.n0 == animator) {
                    fjcVar.n0 = null;
                }
                fjcVar.b(1.0f);
                break;
            default:
                if (fjcVar.N == animator) {
                    fjcVar.N = null;
                    break;
                }
                break;
        }
    }
}
