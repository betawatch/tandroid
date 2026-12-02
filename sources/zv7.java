// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
