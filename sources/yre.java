// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yre extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ase c;

    public /* synthetic */ yre(ase aseVar, int i, byte b) {
        this.a = b;
        this.c = aseVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        ase aseVar = this.c;
        switch (b) {
            case 0:
                aseVar.r = 0;
                aseVar.setBackgroundColor(i);
                aseVar.invalidate();
                break;
            default:
                aseVar.setBackgroundColor(i);
                aseVar.r = 0;
                aseVar.invalidate();
                break;
        }
    }
}
