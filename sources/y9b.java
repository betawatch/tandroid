// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y9b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ z9b e;

    public y9b(z9b z9bVar, int i, int i2, int i3, int i4) {
        this.e = z9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = so2.f(1.0f, this.a, this.b);
        z9b z9bVar = this.e;
        z9bVar.r = f;
        z9bVar.s = so2.f(1.0f, this.c, this.d);
        z9bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{z9bVar.r, z9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        z9bVar.invalidate();
    }
}
