// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zvf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwf b;

    public /* synthetic */ zvf(bwf bwfVar, byte b) {
        this.a = b;
        this.b = bwfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bwf bwfVar = this.b;
        switch (b) {
            case 0:
                bwfVar.r = 0;
                bwfVar.invalidate();
                break;
            default:
                bwfVar.s = 0;
                bwfVar.invalidate();
                break;
        }
    }
}
