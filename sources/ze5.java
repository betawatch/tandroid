// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ze5 extends AnimatorListenerAdapter {
    public final /* synthetic */ ye5 a;
    public final /* synthetic */ ld b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ d91 e;
    public final /* synthetic */ af5 f;

    public ze5(af5 af5Var, ye5 ye5Var, ld ldVar, WindowManager windowManager, FrameLayout frameLayout, d91 d91Var) {
        this.f = af5Var;
        this.a = ye5Var;
        this.b = ldVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = d91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yt7.f(this.f.h).d(new r05((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
