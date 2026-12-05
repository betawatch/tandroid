// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yx7 implements OnBackAnimationCallback {
    public final /* synthetic */ vu4 a;
    public final /* synthetic */ vu4 b;
    public final /* synthetic */ tu4 c;
    public final /* synthetic */ tu4 d;

    public yx7(vu4 vu4Var, vu4 vu4Var2, tu4 tu4Var, tu4 tu4Var2) {
        this.a = vu4Var;
        this.b = vu4Var2;
        this.c = tu4Var;
        this.d = tu4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new fe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new fe0(backEvent));
    }
}
