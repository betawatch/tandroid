// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zv7 implements OnBackAnimationCallback {
    public final /* synthetic */ st4 a;
    public final /* synthetic */ st4 b;
    public final /* synthetic */ qt4 c;
    public final /* synthetic */ qt4 d;

    public zv7(st4 st4Var, st4 st4Var2, qt4 qt4Var, qt4 qt4Var2) {
        this.a = st4Var;
        this.b = st4Var2;
        this.c = qt4Var;
        this.d = qt4Var2;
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
