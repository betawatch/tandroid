// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x9b extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ y9b e;

    public x9b(y9b y9bVar, int i, int i2, int i3, int i4) {
        this.e = y9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        y9b y9bVar = this.e;
        y9bVar.r = f;
        y9bVar.s = hp2.f(1.0f, this.c, this.d);
        y9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{y9bVar.r, y9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        y9bVar.invalidate();
    }
}
