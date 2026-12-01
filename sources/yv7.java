// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yv7 implements OnBackAnimationCallback {
    public final /* synthetic */ tt4 a;
    public final /* synthetic */ tt4 b;
    public final /* synthetic */ rt4 c;
    public final /* synthetic */ rt4 d;

    public yv7(tt4 tt4Var, tt4 tt4Var2, rt4 rt4Var, rt4 rt4Var2) {
        this.a = tt4Var;
        this.b = tt4Var2;
        this.c = rt4Var;
        this.d = rt4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new rd0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new rd0(backEvent));
    }
}
