// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
