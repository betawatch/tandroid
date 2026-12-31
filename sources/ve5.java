// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ve5 extends AnimatorListenerAdapter {
    public final /* synthetic */ ue5 a;
    public final /* synthetic */ ke b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ h91 e;
    public final /* synthetic */ we5 f;

    public ve5(we5 we5Var, ue5 ue5Var, ke keVar, WindowManager windowManager, FrameLayout frameLayout, h91 h91Var) {
        this.f = we5Var;
        this.a = ue5Var;
        this.b = keVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = h91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ws7.f(this.f.h).d(new t05((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
