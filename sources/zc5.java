// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ yc5 a;
    public final /* synthetic */ ke b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ b91 e;
    public final /* synthetic */ ad5 f;

    public zc5(ad5 ad5Var, yc5 yc5Var, ke keVar, WindowManager windowManager, FrameLayout frameLayout, b91 b91Var) {
        this.f = ad5Var;
        this.a = yc5Var;
        this.b = keVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = b91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jq7.f(this.f.h).d(new xy4((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
