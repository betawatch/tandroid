// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zz7 implements OnBackAnimationCallback {
    public final /* synthetic */ sv4 a;
    public final /* synthetic */ sv4 b;
    public final /* synthetic */ qv4 c;
    public final /* synthetic */ qv4 d;

    public zz7(sv4 sv4Var, sv4 sv4Var2, qv4 qv4Var, qv4 qv4Var2) {
        this.a = sv4Var;
        this.b = sv4Var2;
        this.c = qv4Var;
        this.d = qv4Var2;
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
