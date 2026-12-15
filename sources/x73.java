// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z73 b;

    public /* synthetic */ x73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.f();
                break;
            default:
                z73Var.a(false);
                z73Var.j = 0.0f;
                md9 md9Var = z73Var.n;
                md9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                md9Var.setSkipDraw(false);
                z73Var.c.setVisibility(8);
                z73Var.f();
                break;
        }
    }
}
