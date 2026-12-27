// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z68 implements OnBackAnimationCallback {
    public final /* synthetic */ v05 a;
    public final /* synthetic */ v05 b;
    public final /* synthetic */ t05 c;
    public final /* synthetic */ t05 d;

    public z68(v05 v05Var, v05 v05Var2, t05 t05Var, t05 t05Var2) {
        this.a = v05Var;
        this.b = v05Var2;
        this.c = t05Var;
        this.d = t05Var2;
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
