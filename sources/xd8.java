// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class xd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hf8 c;

    public /* synthetic */ xd8(hf8 hf8Var, boolean z, byte b) {
        this.a = b;
        this.c = hf8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        hf8 hf8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    hf8Var.S2.setVisibility(8);
                    hf8Var.S2.k();
                    break;
                }
                break;
            default:
                ekb ekbVar = hf8Var.d0;
                b6 b6Var = hf8Var.W;
                ImageView imageView = hf8Var.V;
                ImageView imageView2 = hf8Var.U;
                ef8 ef8Var = hf8Var.P0;
                hf8Var.E3 = z ? 1.0f : 0.0f;
                ef8Var.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                ef8Var.setAlpha(1.0f - hf8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                imageView2.setAlpha(1.0f - hf8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                imageView.setAlpha(1.0f - hf8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                b6Var.setAlpha((1.0f - hf8Var.E3) * hf8Var.F2);
                ie8 ie8Var = hf8Var.x1;
                if (ie8Var != null) {
                    ie8Var.setTranslationY(bm.M(8.0f) * hf8Var.E3);
                    hf8Var.x1.setAlpha(1.0f - hf8Var.E3);
                }
                if (ekbVar != null) {
                    ekbVar.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                    ekbVar.setAlpha(1.0f - hf8Var.E3);
                }
                hf8Var.l0.setAlpha(1.0f - hf8Var.E3);
                df8 df8Var = hf8Var.r1;
                float f = df8Var != null ? ((jmb) df8Var).d.W : 0.0f;
                hideInterfaceAlpha = hf8Var.getHideInterfaceAlpha();
                ie8 ie8Var2 = hf8Var.e0;
                if (ie8Var2 != null) {
                    ie8Var2.setAlpha((1.0f - hf8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = hf8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - hf8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ie8 ie8Var3 = hf8Var.q0;
                if (ie8Var3 != null) {
                    ie8Var3.setAlpha((1.0f - hf8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.setAlpha(1.0f - hf8Var.E3);
                    hf8Var.invalidate();
                }
                hf8Var.D0.invalidate();
                break;
        }
    }
}
