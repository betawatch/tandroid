// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xy7 implements OnBackAnimationCallback {
    public final /* synthetic */ dv4 a;
    public final /* synthetic */ dv4 b;
    public final /* synthetic */ bv4 c;
    public final /* synthetic */ bv4 d;

    public xy7(dv4 dv4Var, dv4 dv4Var2, bv4 bv4Var, bv4 bv4Var2) {
        this.a = dv4Var;
        this.b = dv4Var2;
        this.c = bv4Var;
        this.d = bv4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new pe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new pe0(backEvent));
    }
}
