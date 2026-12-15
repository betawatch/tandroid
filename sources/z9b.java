// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z9b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ aab e;

    public z9b(aab aabVar, int i, int i2, int i3, int i4) {
        this.e = aabVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        aab aabVar = this.e;
        aabVar.r = f;
        aabVar.s = hp2.f(1.0f, this.c, this.d);
        aabVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{aabVar.r, aabVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        aabVar.invalidate();
    }
}
