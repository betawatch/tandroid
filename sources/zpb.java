// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zpb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bqb c;

    public /* synthetic */ zpb(bqb bqbVar, int i, byte b) {
        this.a = b;
        this.c = bqbVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        bqb bqbVar = this.c;
        switch (b) {
            case 0:
                bqbVar.r = 0;
                bqbVar.setBackgroundColor(i);
                bqbVar.invalidate();
                break;
            default:
                bqbVar.setBackgroundColor(i);
                bqbVar.r = 0;
                bqbVar.invalidate();
                break;
        }
    }
}
