// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w6f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7f b;

    public /* synthetic */ w6f(d7f d7fVar, byte b) {
        this.a = b;
        this.b = d7fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d7f d7fVar = this.b;
        switch (b) {
            case 0:
                if (d7fVar.e0 == animator) {
                    d7fVar.e0 = null;
                    break;
                }
                break;
            case 1:
                if (d7fVar.n0 == animator) {
                    d7fVar.n0 = null;
                }
                d7fVar.b(1.0f);
                break;
            default:
                if (d7fVar.N == animator) {
                    d7fVar.N = null;
                    break;
                }
                break;
        }
    }
}
