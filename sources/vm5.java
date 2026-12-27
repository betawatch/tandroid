// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ um5 a;
    public final /* synthetic */ me b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ xa1 e;
    public final /* synthetic */ wm5 f;

    public vm5(wm5 wm5Var, um5 um5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, xa1 xa1Var) {
        this.f = wm5Var;
        this.a = um5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = xa1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e38.f(this.f.h).d(new j75((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
