// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y0a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x0a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ x0a e;
    public final /* synthetic */ z0a f;

    public y0a(z0a z0aVar, boolean z, x0a x0aVar, boolean[] zArr, boolean z2, x0a x0aVar2) {
        this.f = z0aVar;
        this.a = z;
        this.b = x0aVar;
        this.c = zArr;
        this.d = z2;
        this.e = x0aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        x0a x0aVar;
        z0a z0aVar = this.f;
        ks5 ks5Var = z0aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        z0aVar.M = f;
        pm.a2(z0aVar.c, z0aVar.d, f, z0aVar.e);
        ks5Var.invalidate();
        if (!z) {
            z0aVar.w.setAlpha(z0aVar.M);
        }
        if (z0aVar.M < 0.5f && !z && (x0aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                x0aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                z0aVar.a.b = false;
                z0aVar.T.l0.invalidate();
            }
            jq7.e().k(jq7.m1, 4);
        }
        z0aVar.O = null;
        ks5Var.invalidate();
        x0a x0aVar2 = this.e;
        if (x0aVar2 != null) {
            x0aVar2.run();
        }
    }
}
