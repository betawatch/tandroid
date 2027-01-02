// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ wh3(dk3 dk3Var, float f, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.n4(f, valueAnimator);
                break;
            default:
                dk3Var.b4(f, valueAnimator);
                break;
        }
    }
}
