// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z63 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b73 b;

    public /* synthetic */ z63(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                b73Var.f();
                break;
            default:
                b73Var.a(false);
                b73Var.j = 0.0f;
                vc9 vc9Var = b73Var.n;
                vc9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                vc9Var.setSkipDraw(false);
                b73Var.c.setVisibility(8);
                b73Var.f();
                break;
        }
    }
}
