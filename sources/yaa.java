// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aba b;

    public /* synthetic */ yaa(aba abaVar, byte b) {
        this.a = b;
        this.b = abaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aba abaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                abaVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                abaVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                abaVar.P = 0.0f;
                abaVar.K = null;
                abaVar.O = false;
                abaVar.d(true, false);
                break;
        }
    }
}
