// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ yl8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        w22 w22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                li8 li8Var = photoViewer.G1;
                if (li8Var != null) {
                    boolean j = li8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        ane.s(imageView, yle.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.i6 = 0.0f;
                    photoViewer.i0.invalidate();
                    break;
                }
                break;
            case 1:
                photoViewer.w3 = null;
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.r2();
                break;
            case 3:
                photoViewer.P1.i0(false);
                jm8 jm8Var = photoViewer.P1;
                jm8Var.Y0.setTypeface(fh8.e(jm8Var.u1).j);
                jm8Var.D0.setVisibility(0);
                jm8Var.A0.setVisibility(0);
                jm8Var.B0.setVisibility(0);
                d88 d88Var = photoViewer.A4;
                d88Var.f = true;
                int childCount = d88Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    d88Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                photoViewer.d0().P.b(photoViewer.w4 != 0);
                o46 o46Var = photoViewer.O1;
                if (o46Var != null) {
                    o46Var.b(photoViewer.w4 != 3);
                }
                photoViewer.q6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.c6 = A1;
                photoViewer.g6 = A1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.K2(A1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                fn8 fn8Var = photoViewer.d;
                if (fn8Var == null || !fn8Var.P()) {
                    photoViewer.X0();
                    break;
                }
                break;
            case 4:
                AnimatorSet animatorSet = photoViewer.F1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.s1.setVisibility(8);
                    photoViewer.F1 = null;
                    break;
                }
                break;
            case 5:
                nm.h3(new zh8(this, (byte) 12));
                break;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    yv1 yv1Var = photoViewer.n4;
                    if (yv1Var == null && (w22Var = photoViewer.e2) != null) {
                        e eVar = w22Var.n1;
                        if (eVar instanceof yv1) {
                            yv1Var = (yv1) eVar;
                        }
                    }
                    if (yv1Var != null) {
                        oc8 oc8Var = new oc8(this, runnable, (byte) 19);
                        yv1Var.G6(oc8Var);
                        nm.i3(oc8Var, 1000L);
                        break;
                    } else {
                        runnable.run();
                        photoViewer.r4 = null;
                        break;
                    }
                }
                break;
            case 7:
                photoViewer.r6 = null;
                photoViewer.i0.invalidate();
                break;
            case 8:
                photoViewer.B3[0].setTag(null);
                break;
            default:
                photoViewer.B3[0].setTag(null);
                break;
        }
    }
}
