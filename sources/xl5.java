// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ wl5 a;
    public final /* synthetic */ ld b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ da1 e;
    public final /* synthetic */ yl5 f;

    public xl5(yl5 yl5Var, wl5 wl5Var, ld ldVar, WindowManager windowManager, FrameLayout frameLayout, da1 da1Var) {
        this.f = yl5Var;
        this.a = wl5Var;
        this.b = ldVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = da1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v18.f(this.f.h).d(new q65((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
