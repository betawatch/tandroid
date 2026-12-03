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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ zg8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        x22 x22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                kd8 kd8Var = photoViewer.D1;
                if (kd8Var != null) {
                    boolean j = kd8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        uub.s(imageView, wtb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.f6 = 0.0f;
                    photoViewer.f0.invalidate();
                    break;
                }
                break;
            case 1:
                photoViewer.t3 = null;
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q2();
                break;
            case 3:
                photoViewer.M1.q0(false);
                kh8 kh8Var = photoViewer.M1;
                kh8Var.o1.setTypeface(ac8.e(kh8Var.J1).j);
                kh8Var.T0.setVisibility(0);
                kh8Var.Q0.setVisibility(0);
                kh8Var.R0.setVisibility(0);
                p28 p28Var = photoViewer.x4;
                p28Var.f = true;
                int childCount = p28Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    p28Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                photoViewer.d0().M.b(photoViewer.t4 != 0);
                o16 o16Var = photoViewer.L1;
                if (o16Var != null) {
                    o16Var.b(photoViewer.t4 != 3);
                }
                photoViewer.n6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.Z5 = z1;
                photoViewer.d6 = z1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                hi8 hi8Var = photoViewer.d;
                if (hi8Var == null || !hi8Var.P()) {
                    photoViewer.W0();
                    break;
                }
                break;
            case 4:
                AnimatorSet animatorSet = photoViewer.C1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.p1.setVisibility(8);
                    photoViewer.C1 = null;
                    break;
                }
                break;
            case 5:
                pl.e3(new v58(this, (byte) 21));
                break;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    cw1 cw1Var = photoViewer.k4;
                    if (cw1Var == null && (x22Var = photoViewer.b2) != null) {
                        e eVar = x22Var.k1;
                        if (eVar instanceof cw1) {
                            cw1Var = (cw1) eVar;
                        }
                    }
                    if (cw1Var != null) {
                        d78 d78Var = new d78(this, runnable, (byte) 18);
                        cw1Var.z6(d78Var);
                        pl.f3(d78Var, 1000L);
                        break;
                    } else {
                        runnable.run();
                        photoViewer.o4 = null;
                        break;
                    }
                }
                break;
            case 7:
                photoViewer.o6 = null;
                photoViewer.f0.invalidate();
                break;
            case 8:
                photoViewer.y3[0].setTag(null);
                break;
            default:
                photoViewer.y3[0].setTag(null);
                break;
        }
    }
}
