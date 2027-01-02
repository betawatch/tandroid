// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ah5 e;

    public zg5(ah5 ah5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ah5Var;
        this.a = fArr;
        this.b = f;
        this.c = f2;
        this.d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float[] fArr = this.a;
        float f = 1.0f - fArr[0];
        fArr[0] = 1.0f;
        this.e.a.b.l = pm.V1(this.b, this.c, 1.0f);
        rt4 rt4Var = this.e.a.b;
        rt4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + rt4Var.f;
        this.e.a.b.b();
        ah5 ah5Var = this.e;
        ah5Var.a(ah5Var.a.b.l);
        this.e.a.j(750L);
    }
}
