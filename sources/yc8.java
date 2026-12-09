// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class yc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ie8 c;

    public /* synthetic */ yc8(ie8 ie8Var, boolean z, byte b) {
        this.a = b;
        this.c = ie8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ie8 ie8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ie8Var.R2.setVisibility(8);
                    ie8Var.R2.k();
                    break;
                }
                break;
            default:
                lib libVar = ie8Var.c0;
                b6 b6Var = ie8Var.V;
                ImageView imageView = ie8Var.U;
                ImageView imageView2 = ie8Var.T;
                fe8 fe8Var = ie8Var.O0;
                ie8Var.D3 = z ? 1.0f : 0.0f;
                fe8Var.setTranslationY((-bm.M(8.0f)) * ie8Var.D3);
                fe8Var.setAlpha(1.0f - ie8Var.D3);
                imageView2.setTranslationY((-bm.M(8.0f)) * ie8Var.D3);
                imageView2.setAlpha(1.0f - ie8Var.D3);
                imageView.setTranslationY((-bm.M(8.0f)) * ie8Var.D3);
                imageView.setAlpha(1.0f - ie8Var.D3);
                b6Var.setTranslationY((-bm.M(8.0f)) * ie8Var.D3);
                b6Var.setAlpha((1.0f - ie8Var.D3) * ie8Var.E2);
                jd8 jd8Var = ie8Var.w1;
                if (jd8Var != null) {
                    jd8Var.setTranslationY(bm.M(8.0f) * ie8Var.D3);
                    ie8Var.w1.setAlpha(1.0f - ie8Var.D3);
                }
                if (libVar != null) {
                    libVar.setTranslationY((-bm.M(8.0f)) * ie8Var.D3);
                    libVar.setAlpha(1.0f - ie8Var.D3);
                }
                ie8Var.k0.setAlpha(1.0f - ie8Var.D3);
                ee8 ee8Var = ie8Var.q1;
                float f = ee8Var != null ? ((qkb) ee8Var).d.W : 0.0f;
                hideInterfaceAlpha = ie8Var.getHideInterfaceAlpha();
                jd8 jd8Var2 = ie8Var.d0;
                if (jd8Var2 != null) {
                    jd8Var2.setAlpha((1.0f - ie8Var.D3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ie8Var.n0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ie8Var.D3) * (1.0f - f) * hideInterfaceAlpha);
                }
                jd8 jd8Var3 = ie8Var.p0;
                if (jd8Var3 != null) {
                    jd8Var3.setAlpha((1.0f - ie8Var.D3) * (1.0f - f) * hideInterfaceAlpha);
                }
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null) {
                    bd8Var.setAlpha(1.0f - ie8Var.D3);
                    ie8Var.invalidate();
                }
                ie8Var.C0.invalidate();
                break;
        }
    }
}
