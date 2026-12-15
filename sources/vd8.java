// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ff8 c;

    public /* synthetic */ vd8(ff8 ff8Var, boolean z, byte b) {
        this.a = b;
        this.c = ff8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ff8 ff8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ff8Var.S2.setVisibility(8);
                    ff8Var.S2.k();
                    break;
                }
                break;
            default:
                ckb ckbVar = ff8Var.d0;
                b6 b6Var = ff8Var.W;
                ImageView imageView = ff8Var.V;
                ImageView imageView2 = ff8Var.U;
                cf8 cf8Var = ff8Var.P0;
                ff8Var.E3 = z ? 1.0f : 0.0f;
                cf8Var.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                cf8Var.setAlpha(1.0f - ff8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                imageView2.setAlpha(1.0f - ff8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                imageView.setAlpha(1.0f - ff8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                b6Var.setAlpha((1.0f - ff8Var.E3) * ff8Var.F2);
                ge8 ge8Var = ff8Var.x1;
                if (ge8Var != null) {
                    ge8Var.setTranslationY(bm.M(8.0f) * ff8Var.E3);
                    ff8Var.x1.setAlpha(1.0f - ff8Var.E3);
                }
                if (ckbVar != null) {
                    ckbVar.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                    ckbVar.setAlpha(1.0f - ff8Var.E3);
                }
                ff8Var.l0.setAlpha(1.0f - ff8Var.E3);
                bf8 bf8Var = ff8Var.r1;
                float f = bf8Var != null ? ((hmb) bf8Var).d.W : 0.0f;
                hideInterfaceAlpha = ff8Var.getHideInterfaceAlpha();
                ge8 ge8Var2 = ff8Var.e0;
                if (ge8Var2 != null) {
                    ge8Var2.setAlpha((1.0f - ff8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ff8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ff8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                ge8 ge8Var3 = ff8Var.q0;
                if (ge8Var3 != null) {
                    ge8Var3.setAlpha((1.0f - ff8Var.E3) * (1.0f - f) * hideInterfaceAlpha);
                }
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null) {
                    yd8Var.setAlpha(1.0f - ff8Var.E3);
                    ff8Var.invalidate();
                }
                ff8Var.D0.invalidate();
                break;
        }
    }
}
