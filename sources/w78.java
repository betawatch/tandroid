// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w78 implements OnBackAnimationCallback {
    public final /* synthetic */ w05 a;
    public final /* synthetic */ w05 b;
    public final /* synthetic */ u05 c;
    public final /* synthetic */ u05 d;

    public w78(w05 w05Var, w05 w05Var2, u05 u05Var, u05 u05Var2) {
        this.a = w05Var;
        this.b = w05Var2;
        this.c = u05Var;
        this.d = u05Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new zf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new zf0(backEvent));
    }
}
