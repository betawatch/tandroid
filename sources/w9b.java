// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w9b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ x9b e;

    public w9b(x9b x9bVar, int i, int i2, int i3, int i4) {
        this.e = x9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        x9b x9bVar = this.e;
        x9bVar.r = f;
        x9bVar.s = hp2.f(1.0f, this.c, this.d);
        x9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{x9bVar.r, x9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        x9bVar.invalidate();
    }
}
