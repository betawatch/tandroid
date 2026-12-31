// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ zi3(jl3 jl3Var, float f, byte b) {
        this.a = b;
        this.b = jl3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.n4(f, valueAnimator);
                break;
            default:
                jl3Var.b4(f, valueAnimator);
                break;
        }
    }
}
