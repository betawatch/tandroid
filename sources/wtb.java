// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class wtb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytb b;

    public /* synthetic */ wtb(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                kub kubVar = ytbVar.m0;
                kubVar.b0 = 0.0f;
                kubVar.V();
                break;
            default:
                kub kubVar2 = ytbVar.m0;
                kubVar2.a0 = 0.0f;
                kubVar2.d0 = 0.0f;
                kubVar2.V();
                break;
        }
    }
}
