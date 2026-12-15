// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ yg5 a;
    public final /* synthetic */ kd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ m91 e;
    public final /* synthetic */ ah5 f;

    public zg5(ah5 ah5Var, yg5 yg5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = ah5Var;
        this.a = yg5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ov7.f(this.f.h).d(new j25((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
