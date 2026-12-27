// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fn8 c;

    public /* synthetic */ vl8(fn8 fn8Var, boolean z, byte b) {
        this.a = b;
        this.c = fn8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        fn8 fn8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    fn8Var.V2.setVisibility(8);
                    fn8Var.V2.k();
                    break;
                }
                break;
            default:
                qtb qtbVar = fn8Var.g0;
                b6 b6Var = fn8Var.c0;
                ImageView imageView = fn8Var.b0;
                ImageView imageView2 = fn8Var.a0;
                cn8 cn8Var = fn8Var.S0;
                fn8Var.H3 = z ? 1.0f : 0.0f;
                cn8Var.setTranslationY((-an.M(8.0f)) * fn8Var.H3);
                cn8Var.setAlpha(1.0f - fn8Var.H3);
                imageView2.setTranslationY((-an.M(8.0f)) * fn8Var.H3);
                imageView2.setAlpha(1.0f - fn8Var.H3);
                imageView.setTranslationY((-an.M(8.0f)) * fn8Var.H3);
                imageView.setAlpha(1.0f - fn8Var.H3);
                b6Var.setTranslationY((-an.M(8.0f)) * fn8Var.H3);
                b6Var.setAlpha((1.0f - fn8Var.H3) * fn8Var.I2);
                hm8 hm8Var = fn8Var.A1;
                if (hm8Var != null) {
                    hm8Var.setTranslationY(an.M(8.0f) * fn8Var.H3);
                    fn8Var.A1.setAlpha(1.0f - fn8Var.H3);
                }
                if (qtbVar != null) {
                    qtbVar.setTranslationY((-an.M(8.0f)) * fn8Var.H3);
                    qtbVar.setAlpha(1.0f - fn8Var.H3);
                }
                fn8Var.o0.setAlpha(1.0f - fn8Var.H3);
                bn8 bn8Var = fn8Var.u1;
                float f = bn8Var != null ? ((vvb) bn8Var).d.Z : 0.0f;
                hideInterfaceAlpha = fn8Var.getHideInterfaceAlpha();
                hm8 hm8Var2 = fn8Var.h0;
                if (hm8Var2 != null) {
                    hm8Var2.setAlpha((1.0f - fn8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = fn8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - fn8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                hm8 hm8Var3 = fn8Var.t0;
                if (hm8Var3 != null) {
                    hm8Var3.setAlpha((1.0f - fn8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                yl8 yl8Var = fn8Var.F1;
                if (yl8Var != null) {
                    yl8Var.setAlpha(1.0f - fn8Var.H3);
                    fn8Var.invalidate();
                }
                fn8Var.G0.invalidate();
                break;
        }
    }
}
