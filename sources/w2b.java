// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f18 b;
    public final /* synthetic */ v4b c;

    /* JADX WARN: Multi-variable type inference failed */
    public w2b(v4b v4bVar, int i, f18 f18Var) {
        this.c = v4bVar;
        this.a = i;
        this.b = f18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v4b v4bVar = this.c;
        v4bVar.O1();
        e3b e3bVar = v4bVar.a2;
        byte b = this.a;
        e3bVar.setVisibility(b == 0 ? 0 : 8);
        v4bVar.p2.setVisibility(b == 1 ? 0 : 8);
        v4bVar.y2.setVisibility(b == 2 ? 0 : 8);
        v4bVar.A2.setVisibility(b == 3 ? 0 : 8);
        v4bVar.F2();
        v4bVar.d3 = null;
        f18 f18Var = this.b;
        if (f18Var != null) {
            f18Var.run();
        }
    }
}
