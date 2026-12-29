// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zue extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ave b;

    public /* synthetic */ zue(ave aveVar, byte b) {
        this.a = b;
        this.b = aveVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ave aveVar = this.b;
        switch (b) {
            case 0:
                aveVar.b.s.setVisibility(8);
                break;
            default:
                aveVar.b.a.setVisibility(8);
                break;
        }
    }
}
