// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vk8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fm8 c;

    public /* synthetic */ vk8(fm8 fm8Var, boolean z, byte b) {
        this.a = b;
        this.c = fm8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        fm8 fm8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    fm8Var.V2.setVisibility(8);
                    fm8Var.V2.k();
                    break;
                }
                break;
            default:
                rsb rsbVar = fm8Var.g0;
                b6 b6Var = fm8Var.c0;
                ImageView imageView = fm8Var.b0;
                ImageView imageView2 = fm8Var.a0;
                cm8 cm8Var = fm8Var.S0;
                fm8Var.H3 = z ? 1.0f : 0.0f;
                cm8Var.setTranslationY((-an.M(8.0f)) * fm8Var.H3);
                cm8Var.setAlpha(1.0f - fm8Var.H3);
                imageView2.setTranslationY((-an.M(8.0f)) * fm8Var.H3);
                imageView2.setAlpha(1.0f - fm8Var.H3);
                imageView.setTranslationY((-an.M(8.0f)) * fm8Var.H3);
                imageView.setAlpha(1.0f - fm8Var.H3);
                b6Var.setTranslationY((-an.M(8.0f)) * fm8Var.H3);
                b6Var.setAlpha((1.0f - fm8Var.H3) * fm8Var.I2);
                hl8 hl8Var = fm8Var.A1;
                if (hl8Var != null) {
                    hl8Var.setTranslationY(an.M(8.0f) * fm8Var.H3);
                    fm8Var.A1.setAlpha(1.0f - fm8Var.H3);
                }
                if (rsbVar != null) {
                    rsbVar.setTranslationY((-an.M(8.0f)) * fm8Var.H3);
                    rsbVar.setAlpha(1.0f - fm8Var.H3);
                }
                fm8Var.o0.setAlpha(1.0f - fm8Var.H3);
                bm8 bm8Var = fm8Var.u1;
                float f = bm8Var != null ? ((xub) bm8Var).d.Z : 0.0f;
                hideInterfaceAlpha = fm8Var.getHideInterfaceAlpha();
                hl8 hl8Var2 = fm8Var.h0;
                if (hl8Var2 != null) {
                    hl8Var2.setAlpha((1.0f - fm8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = fm8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - fm8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                hl8 hl8Var3 = fm8Var.t0;
                if (hl8Var3 != null) {
                    hl8Var3.setAlpha((1.0f - fm8Var.H3) * (1.0f - f) * hideInterfaceAlpha);
                }
                yk8 yk8Var = fm8Var.F1;
                if (yk8Var != null) {
                    yk8Var.setAlpha(1.0f - fm8Var.H3);
                    fm8Var.invalidate();
                }
                fm8Var.G0.invalidate();
                break;
        }
    }
}
