// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wz7 implements OnBackAnimationCallback {
    public final /* synthetic */ qv4 a;
    public final /* synthetic */ qv4 b;
    public final /* synthetic */ ov4 c;
    public final /* synthetic */ ov4 d;

    public wz7(qv4 qv4Var, qv4 qv4Var2, ov4 ov4Var, ov4 ov4Var2) {
        this.a = qv4Var;
        this.b = qv4Var2;
        this.c = ov4Var;
        this.d = ov4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new qe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new qe0(backEvent));
    }
}
