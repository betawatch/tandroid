// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z3f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4f b;

    public /* synthetic */ z3f(a4f a4fVar, byte b) {
        this.a = b;
        this.b = a4fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a4f a4fVar = this.b;
        switch (b) {
            case 0:
                a4fVar.b.s.setVisibility(8);
                break;
            default:
                a4fVar.b.a.setVisibility(8);
                break;
        }
    }
}
