// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wi5 e;

    public vi5(wi5 wi5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = wi5Var;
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
        lv4 lv4Var = this.e.a.b;
        lv4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + lv4Var.f;
        this.e.a.b.b();
        wi5 wi5Var = this.e;
        wi5Var.a(wi5Var.a.b.l);
        this.e.a.j(750L);
    }
}
