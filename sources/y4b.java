// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y4b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ z4b e;

    public y4b(z4b z4bVar, int i, int i2, int i3, int i4) {
        this.e = z4bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = yn2.f(1.0f, this.a, this.b);
        z4b z4bVar = this.e;
        z4bVar.r = f;
        z4bVar.s = yn2.f(1.0f, this.c, this.d);
        z4bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{z4bVar.r, z4bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        z4bVar.invalidate();
    }
}
