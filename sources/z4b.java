// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class z4b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ a5b e;

    public z4b(a5b a5bVar, int i, int i2, int i3, int i4) {
        this.e = a5bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = yn2.f(1.0f, this.a, this.b);
        a5b a5bVar = this.e;
        a5bVar.r = f;
        a5bVar.s = yn2.f(1.0f, this.c, this.d);
        a5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{a5bVar.r, a5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        a5bVar.invalidate();
    }
}
