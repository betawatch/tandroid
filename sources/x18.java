// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x18 implements OnBackAnimationCallback {
    public final /* synthetic */ xw4 a;
    public final /* synthetic */ xw4 b;
    public final /* synthetic */ vw4 c;
    public final /* synthetic */ vw4 d;

    public x18(xw4 xw4Var, xw4 xw4Var2, vw4 vw4Var, vw4 vw4Var2) {
        this.a = xw4Var;
        this.b = xw4Var2;
        this.c = vw4Var;
        this.d = vw4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new gf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new gf0(backEvent));
    }
}
