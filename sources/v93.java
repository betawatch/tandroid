// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v93 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x93 b;

    public /* synthetic */ v93(x93 x93Var, byte b) {
        this.a = b;
        this.b = x93Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x93 x93Var = this.b;
        switch (b) {
            case 0:
                x93Var.f();
                break;
            default:
                x93Var.a(false);
                x93Var.j = 0.0f;
                vl9 vl9Var = x93Var.n;
                vl9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                vl9Var.setSkipDraw(false);
                x93Var.c.setVisibility(8);
                x93Var.f();
                break;
        }
    }
}
